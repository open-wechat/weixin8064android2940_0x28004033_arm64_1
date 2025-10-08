package com.tencent.tmassistantsdk.logreport;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import com.tencent.tmassistantsdk.downloadservice.NetworkMonitorReceiver;
import com.tencent.tmassistantsdk.util.TMLog;

/* loaded from: classes11.dex */
public class LogReportManager {
    private static final Class<?>[] REPORT_MANAGERS = {DownloadReportManager.class, TipsInfoReportManager.class, UpdateInfoReportManager.class};
    private static final String TAG = "LogReportManager";
    private static LogReportManager mInstance;
    private final NetworkMonitorReceiver.INetworkChangedObserver mNetworkChangedObserver;

    private LogReportManager() {
        NetworkMonitorReceiver.INetworkChangedObserver iNetworkChangedObserver = new NetworkMonitorReceiver.INetworkChangedObserver() { // from class: com.tencent.tmassistantsdk.logreport.LogReportManager.1
            @Override // com.tencent.tmassistantsdk.downloadservice.NetworkMonitorReceiver.INetworkChangedObserver
            public void onNetworkChanged() {
                TMLog.i(LogReportManager.TAG, "onNetworkChanged,netState:" + DownloadHelper.getNetStatus());
                for (Class cls : LogReportManager.REPORT_MANAGERS) {
                    try {
                        if (cls.equals(DownloadReportManager.class)) {
                            DownloadReportManager.getInstance().resetMaxReportCount();
                        } else if (cls.equals(TipsInfoReportManager.class)) {
                            TipsInfoReportManager.getInstance().resetMaxReportCount();
                        }
                    } catch (Exception e16) {
                        m2.n(LogReportManager.TAG, e16, "", new Object[0]);
                    }
                }
                if (DownloadHelper.isNetworkConncted()) {
                    DownloadHelper.getNetStatus().equalsIgnoreCase("wifi");
                }
            }
        };
        this.mNetworkChangedObserver = iNetworkChangedObserver;
        NetworkMonitorReceiver.getInstance().addNetworkChangedObserver(iNetworkChangedObserver);
    }

    public static synchronized LogReportManager getInstance() {
        if (mInstance == null) {
            mInstance = new LogReportManager();
        }
        return mInstance;
    }

    public void cancleReport() {
        for (Class<?> cls : REPORT_MANAGERS) {
            try {
                if (cls.equals(DownloadReportManager.class)) {
                    DownloadReportManager.getInstance().cancleRequest();
                } else if (cls.equals(TipsInfoReportManager.class)) {
                    TipsInfoReportManager.getInstance().cancleRequest();
                }
            } catch (Exception e16) {
                m2.n(TAG, e16, "", new Object[0]);
            }
        }
    }

    public void destory() {
        for (Class<?> cls : REPORT_MANAGERS) {
            try {
                if (cls.equals(DownloadReportManager.class)) {
                    DownloadReportManager.getInstance().destroy();
                } else if (cls.equals(TipsInfoReportManager.class)) {
                    TipsInfoReportManager.getInstance().destroy();
                }
            } catch (Exception e16) {
                m2.n(TAG, e16, "", new Object[0]);
            }
        }
        NetworkMonitorReceiver.getInstance().removeNetworkChangedObserver(this.mNetworkChangedObserver);
    }

    public void reportLog() {
        for (Class<?> cls : REPORT_MANAGERS) {
            try {
                if (cls.equals(DownloadReportManager.class)) {
                    DownloadReportManager.getInstance().reportLogData();
                } else if (cls.equals(TipsInfoReportManager.class)) {
                    TipsInfoReportManager.getInstance().reportLogData();
                } else if (cls.equals(UpdateInfoReportManager.class)) {
                    UpdateInfoReportManager.getInstance().reportLogData();
                }
            } catch (Exception e16) {
                m2.n(TAG, e16, "", new Object[0]);
            }
        }
    }
}
