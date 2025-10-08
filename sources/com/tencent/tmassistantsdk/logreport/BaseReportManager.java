package com.tencent.tmassistantsdk.logreport;

import com.qq.taf.jce.JceStruct;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.tmassistantsdk.storage.table.BaseLogTable;
import com.tencent.tmassistantsdk.util.GlobalUtil;
import com.tencent.tmassistantsdk.util.TMLog;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class BaseReportManager implements ILogReportHttpListener {
    public static final int MAX_READ_COUNT = 1000;
    protected static final String TAG = "BaseReportManager";
    protected LogReportHttpRequest reportRequest = null;
    protected int maxReportCount = 0;
    protected final List<Long> idLists = new ArrayList();

    public synchronized void addLogData(JceStruct jceStruct) {
        TMLog.i(TAG, "addLogData,loginfo");
        if (jceStruct != null) {
            getLogTable().save(ProtocolPackage.jceStructToUTF8Byte(jceStruct));
        }
    }

    public void cancleRequest() {
        LogReportHttpRequest logReportHttpRequest = this.reportRequest;
        if (logReportHttpRequest != null) {
            logReportHttpRequest.cancleRequest();
            this.reportRequest = null;
        }
    }

    public void destroy() {
        this.reportRequest = null;
        this.idLists.clear();
    }

    public abstract BaseLogTable getLogTable();

    public abstract byte getReportType();

    @Override // com.tencent.tmassistantsdk.logreport.ILogReportHttpListener
    public void onLogReprotHttpRequestFinish(LogReportHttpRequest logReportHttpRequest, boolean z16) {
        List<Long> list;
        TMLog.i(TAG, "onLogReprotHttpRequestFinish,result:" + z16);
        if (z16 && (list = this.idLists) != null && list.size() > 0) {
            getLogTable().delete(this.idLists);
        }
        this.reportRequest = null;
        this.idLists.clear();
        if (!z16 || this.maxReportCount >= 5) {
            return;
        }
        TMLog.i(TAG, "onLogReprotHttpRequestFinish wifi is true reportlog go on,result:" + z16 + " count:" + this.maxReportCount);
        reportLogData();
        this.maxReportCount = this.maxReportCount + 1;
    }

    public synchronized void reportLogData() {
        boolean zSendLogDataToServer;
        if (GlobalUtil.getInstance().canReportValue()) {
            TMLog.i(TAG, "reportLogData,request:" + this.reportRequest);
            if (this.reportRequest != null) {
                return;
            }
            LogReportHttpRequest logReportHttpRequest = new LogReportHttpRequest();
            this.reportRequest = logReportHttpRequest;
            logReportHttpRequest.setmListener(this);
            BaseLogTable.DataWrapper datas = getLogTable().getDatas(1000);
            TMLog.i(TAG, "readLogDataAndSendToServer,wrappterCount:" + datas.dataList.size());
            if (datas.dataList.size() <= 0) {
                zSendLogDataToServer = false;
            } else {
                this.idLists.addAll(datas.idList);
                zSendLogDataToServer = this.reportRequest.sendLogDataToServer(getReportType(), datas);
            }
            if (!zSendLogDataToServer) {
                this.maxReportCount = 0;
                this.reportRequest = null;
            }
        }
    }

    public void resetMaxReportCount() {
        this.maxReportCount = 0;
    }
}
