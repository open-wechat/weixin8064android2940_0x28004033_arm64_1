package com.tencent.midas.data;

import android.text.TextUtils;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.midas.api.request.APMidasBaseRequest;
import com.tencent.midas.api.request.APMidasDirectRequest;
import com.tencent.midas.comm.APLog;
import ib.a;
import ib.f;
import ib.g;
import ib.j;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.UUID;
import kb.b;

/* loaded from: classes15.dex */
public class APPluginReportManager {
    public static final String MIDASPLUGIN_ENTER_ABILITY = "sdk.plugin.enter.ability";
    public static final String MIDASPLUGIN_FORMAT_APKLOAD_ERROR = "sdk.loadapk_error";
    public static final String MIDASPLUGIN_FORMAT_APKLOAD_FAIL = "sdk.loadapk_fail";
    public static final String MIDASPLUGIN_FORMAT_TIME = "sdk.plugin.time";
    public static final String MIDASPLUGIN_H5_INIT = "sdk.plugin.h5.init";
    public static final String MIDASPLUGIN_H5_LOAD_JS = "sdk.plugin.h5.load.js";
    public static final String MIDASPLUGIN_H5_PAY_HOOK = "sdk.plugin.h5.pay.hook";
    public static final String MIDASPLUGIN_LAUNCH_PURE_H5_ERROR_REASON = "sdk.plugin.pureH5.error.reason";
    public static final String MIDASPLUGIN_NAME_LAUNCH_ERROR = "sdk.plugin.launch.error";
    public static final String MIDASPLUGIN_OAT_ERROR = "sdk.plugin.oat.error";
    public static final String MIDASPLUGIN_TIMENAME_GET_FILELIST_FROM_ASSETS = "sdk.plugin.init.getFileListFromAssets.time";
    public static final String MIDASPLUGIN_TIMENAME_INIT = "timename.init";
    public static final String MIDASPLUGIN_TIMENAME_INIT_KERNEL = "sdk.plugin.init.kernel.totaltime";
    public static final String MIDASPLUGIN_TIMENAME_INIT_TOTALTIME = "sdk.plugin.init.totaltime";
    public static final String MIDASPLUGIN_TIMENAME_INSTALL_FROM_ASSETS = "sdk.plugin.init.installFromAssets.time";
    public static final String MIDASPLUGIN_TIMENAME_INSTALL_FROM_LOCAL = "sdk.plugin.init.installFromLocal.time";
    public static final String MIDASPLUGIN_TIMENAME_IS_NEED_ASSETS_UPDATE = "sdk.plugin.init.isNeedAssetsUpdate.time";
    public static final String MIDASPLUGIN_TIMENAME_IS_NEED_LOCAL_UPDATE = "sdk.plugin.init.isNeedLocalUpdate.time";
    public static final String MIDASPLUGIN_TIMENAME_LAUNCHABILITY = "timename.launchability";
    public static final String MIDASPLUGIN_TIMENAME_LAUNCHINFO = "timename.launchinfo";
    public static final String MIDASPLUGIN_TIMENAME_LAUNCHNET = "timename.launchnet";
    public static final String MIDASPLUGIN_TIMENAME_LAUNCHPAY = "timename.launchpay";
    public static final String MIDASPLUGIN_TIMENAME_LAUNCHPAY_WAIT_INIT = "sdk.plugin.launchPay.wait.init.time";
    public static final String MIDASPLUGIN_TIMENAME_LAUNCHWEB = "timename.launchweb";
    public static final String MIDASPLUGIN_TIMENAME_LOAD_DEX = "sdk.plugin.init.loadDex.time";
    public static final String MIDASPLUGIN_TIMENAME_PLUGIN_VALID = "sdk.plugin.init.pluginvalid.time";
    public static final String MIDASPLUGIN_TIMENAME_READ_FILE_FROM_ASSETS = "sdk.plugin.init.readFileFromAssets.time";
    public static final String MIDASPLUGIN_TIMENAME_UNZIP_SO = "sdk.plugin.init.unzip.so.time";
    public static final String MIDASPLUGIN_TIMENAME_WRITE_FILE_TO_DATA = "sdk.plugin.init.writeFileToData.time";
    public static final String MIDASPLUGIN_WEBPAGE_BACK = "sdk.plugin.webpage.back";
    public static final String MIDASPLUGIN_WEBPAGE_CLOSE = "sdk.plugin.webpage.close";
    public static final String MIDASPLUGIN_WEBPAGE_HEAD_INIT = "sdk.plugin.webpage.head.init";
    public static final String MIDASPLUGIN_WEBPAGE_INIT = "sdk.plugin.webpage.init";
    public static final String MIDASPLUGIN_WEBPAGE_KEYBACK = "sdk.plugin.webpage.keyback";
    public static final String MIDASPLUGIN_WEBPAGE_REFRESH = "sdk.plugin.webpage.refresh";
    public static final String MIDASPLUGIN_WEBPAGE_SYSTEM = "sdk.plugin.webpage.system";
    public static final String MIDASPLUGIN_WEBPAGE_WEBCLOSE = "sdk.plugin.webpage.webclose";
    public static final String MIDASPLUGIN_WEBPAGE_X5 = "sdk.plugin.webpage.x5";
    public static final String MIDASPLUGIN_WEBPAGE_X5_BACK = "sdk.plugin.webpage.x5.back";
    public static final String MIDASPLUGIN_WEBPAGE_X5_CLOSE = "sdk.plugin.webpage.x5.close";
    public static final String MIDASPLUGIN_WEBPAGE_X5_HEAD_INIT = "sdk.plugin.webpage.x5.head.init";
    public static final String MIDASPLUGIN_WEBPAGE_X5_KEYBACK = "sdk.plugin.webpage.x5.keyback";
    public static final String MIDASPLUGIN_WEBPAGE_X5_REFRESH = "sdk.plugin.webpage.x5.refresh";
    public static final String MIDASPLUGIN_X5_INIT = "sdk.plugin.x5.init";
    public static final String MIDASPLUGIN_X5_INIT_FAIL = "sdk.plugin.x5.init.fail";
    public static final String MIDASPLUGIN_X5_INIT_SUCCESS = "sdk.plugin.x5.init.success";
    private static APPluginReportManager gInstance;
    ArrayList<APClickStreamParams> initDataReport;
    ArrayList<APClickStreamParams> payDataReport;

    /* renamed from: com.tencent.midas.data.APPluginReportManager$1 */
    public class AnonymousClass1 implements j {
        public AnonymousClass1() {
        }

        @Override // ib.j
        public void onError(a aVar) {
        }

        @Override // ib.j
        public void onFinish(a aVar) {
        }

        @Override // ib.j
        public void onStop(a aVar) {
        }
    }

    /* renamed from: com.tencent.midas.data.APPluginReportManager$2 */
    public class AnonymousClass2 implements j {
        public AnonymousClass2() {
        }

        @Override // ib.j
        public void onError(a aVar) {
        }

        @Override // ib.j
        public void onFinish(a aVar) {
        }

        @Override // ib.j
        public void onStop(a aVar) {
        }
    }

    /* renamed from: com.tencent.midas.data.APPluginReportManager$3 */
    public class AnonymousClass3 implements j {
        public AnonymousClass3() {
        }

        @Override // ib.j
        public void onError(a aVar) {
        }

        @Override // ib.j
        public void onFinish(a aVar) {
        }

        @Override // ib.j
        public void onStop(a aVar) {
        }
    }

    public static class SingletonHolder {
        private static APPluginReportManager instance = new APPluginReportManager();

        private SingletonHolder() {
        }
    }

    public /* synthetic */ APPluginReportManager(AnonymousClass1 anonymousClass1) {
        this();
    }

    private String constructTimeReport(String str, long j16) {
        StringBuffer stringBuffer = new StringBuffer("name=");
        stringBuffer.append(str);
        stringBuffer.append("&times=");
        stringBuffer.append(j16);
        stringBuffer.append("&");
        return stringBuffer.toString();
    }

    private String getAllReportRecord(ArrayList<APClickStreamParams> arrayList) {
        int size = arrayList.size();
        if (size <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            i16++;
            stringBuffer.append("record" + i17 + "=");
            stringBuffer.append(reportParams2Str(arrayList.get(i17)));
            stringBuffer.append("&");
        }
        if (stringBuffer.length() > 0) {
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        StringBuffer stringBuffer2 = new StringBuffer("num=");
        stringBuffer2.append(i16);
        stringBuffer2.append("&");
        stringBuffer2.append(stringBuffer.toString());
        stringBuffer.setLength(0);
        return stringBuffer2.toString();
    }

    public static APPluginReportManager getInstance() {
        return SingletonHolder.instance;
    }

    public static void initDataRelease() {
        try {
            if (getInstance() != null) {
                getInstance().initDataReport.clear();
            }
        } catch (Exception unused) {
        }
    }

    private void insertOneRecord(String str, String str2, String str3, String str4) {
        APClickStreamParams aPClickStreamParams = new APClickStreamParams();
        aPClickStreamParams.device = "android_v" + APMidasPayAPI.getMidasPluginVersion();
        aPClickStreamParams.openid = APPluginDataInterface.singleton().getOpenId();
        aPClickStreamParams.format = str2;
        aPClickStreamParams.from = str3;
        aPClickStreamParams.offerid = APPluginDataInterface.singleton().getOfferId();
        aPClickStreamParams.f34554pf = APPluginDataInterface.singleton().getPf();
        aPClickStreamParams.SessionId = APPluginDataInterface.singleton().getSessionId();
        aPClickStreamParams.SessionType = APPluginDataInterface.singleton().getSessionType();
        if (!TextUtils.isEmpty(str4)) {
            aPClickStreamParams.extend = b.f(str4, 3);
        }
        int saveType = APPluginDataInterface.singleton().getSaveType();
        if (saveType == 0) {
            aPClickStreamParams.savetype = "game";
        } else if (saveType == 1) {
            aPClickStreamParams.savetype = "goods";
        } else if (saveType == 2 || saveType == 3) {
            aPClickStreamParams.savetype = "acct";
        } else if (saveType == 4) {
            aPClickStreamParams.savetype = "month";
        } else if (saveType != 5) {
            aPClickStreamParams.savetype = "game";
        } else {
            aPClickStreamParams.savetype = "subscribe";
        }
        aPClickStreamParams.currentTimeMillis = String.valueOf(System.currentTimeMillis());
        if (str.equals(APMidasPluginInfo.LAUNCH_INTERFACE_INIT)) {
            APInitData.singleton();
            aPClickStreamParams.dataId = APInitData.getInitdataCount();
            aPClickStreamParams.VipFlags = APInitData.singleton().getInitGUID();
            this.initDataReport.add(aPClickStreamParams);
            return;
        }
        aPClickStreamParams.dataId = APDataId.getDataId();
        APMultiProcessData processData = APPluginDataInterface.singleton().getProcessData();
        if (processData != null) {
            aPClickStreamParams.VipFlags = processData.getGuid();
        }
        this.payDataReport.add(aPClickStreamParams);
    }

    private void invokeAPKReportManager(String str, int i16, String str2, String str3, String str4, String str5) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method declaredMethod;
        Object objInvoke;
        try {
            Class<?> cls = Class.forName("com.pay.data.report.APDataReportManager");
            Method method = null;
            try {
                declaredMethod = cls.getDeclaredMethod("getInstance", new Class[0]);
            } catch (NoSuchMethodException e16) {
                APLog.i("APPluginReportManager", "invokeAPKReportManager error:" + e16.toString());
                declaredMethod = null;
            }
            try {
                objInvoke = declaredMethod.invoke(null, new Object[0]);
            } catch (Exception e17) {
                APLog.i("APPluginReportManager", "invokeAPKReportManager error:" + e17.toString());
                objInvoke = null;
            }
            try {
                method = cls.getMethod("insertData", String.class, Integer.TYPE, String.class, String.class, String.class, String.class);
            } catch (NoSuchMethodException e18) {
                APLog.i("APPluginReportManager", "invokeAPKReportManager error:" + e18.toString());
            }
            try {
                method.invoke(objInvoke, str, Integer.valueOf(i16), str2, str3, str4, str5);
            } catch (Exception e19) {
                APLog.i("APPluginReportManager", "invokeAPKReportManager error:" + e19.toString());
            }
        } catch (Exception e26) {
            APLog.i("APPluginReportManager", "invokeAPKReportManager error:" + e26.toString());
        }
    }

    public static void payDataRelease() {
        try {
            if (getInstance() != null) {
                getInstance().payDataReport.clear();
            }
        } catch (Exception unused) {
        }
    }

    private StringBuffer reportParams2Str(APClickStreamParams aPClickStreamParams) {
        StringBuffer stringBuffer = new StringBuffer();
        if (aPClickStreamParams == null) {
            return stringBuffer;
        }
        stringBuffer.append("3=" + aPClickStreamParams.openid);
        stringBuffer.append("|7=0");
        stringBuffer.append("|13=" + aPClickStreamParams.dataId);
        stringBuffer.append("|24=" + aPClickStreamParams.offerid);
        if (!TextUtils.isEmpty(aPClickStreamParams.payid)) {
            stringBuffer.append("|4=" + aPClickStreamParams.payid);
        }
        if (!TextUtils.isEmpty(aPClickStreamParams.isBindQQ)) {
            stringBuffer.append("|55=" + aPClickStreamParams.isBindQQ);
        }
        stringBuffer.append("|21=" + aPClickStreamParams.format);
        stringBuffer.append("|26=" + aPClickStreamParams.f34554pf);
        if (!TextUtils.isEmpty(aPClickStreamParams.token)) {
            stringBuffer.append("|56=" + aPClickStreamParams.token);
        }
        APLog.i("getLogRecord extend pre", aPClickStreamParams.extend);
        if (!TextUtils.isEmpty(aPClickStreamParams.extend)) {
            stringBuffer.append("|8=" + aPClickStreamParams.extend);
        }
        if (!TextUtils.isEmpty(aPClickStreamParams.from)) {
            stringBuffer.append("|20=" + aPClickStreamParams.from);
        }
        if (!TextUtils.isEmpty(aPClickStreamParams.savetype)) {
            stringBuffer.append("|47=" + aPClickStreamParams.savetype);
        }
        stringBuffer.append("|29=" + aPClickStreamParams.guid);
        stringBuffer.append("|31=" + aPClickStreamParams.device);
        stringBuffer.append("|38=" + aPClickStreamParams.currentTimeMillis);
        stringBuffer.append("|34=" + aPClickStreamParams.uinTypeFromSvr);
        stringBuffer.append("|35=" + aPClickStreamParams.uinFromSvr);
        stringBuffer.append("|37=" + aPClickStreamParams.SessionId);
        stringBuffer.append("|43=" + aPClickStreamParams.SessionType);
        if (!TextUtils.isEmpty(aPClickStreamParams.PayLevel)) {
            stringBuffer.append("|54=" + aPClickStreamParams.PayLevel);
        }
        if (!TextUtils.isEmpty(aPClickStreamParams.VipFlags)) {
            stringBuffer.append("|53=" + aPClickStreamParams.VipFlags);
        }
        return stringBuffer;
    }

    public synchronized void dataReport(String str) {
        String allReportRecord;
        if (str.equals(APMidasPluginInfo.LAUNCH_INTERFACE_INIT)) {
            allReportRecord = getAllReportRecord(this.initDataReport);
            initDataRelease();
        } else {
            allReportRecord = getAllReportRecord(this.payDataReport);
            payDataRelease();
        }
        if (TextUtils.isEmpty(allReportRecord)) {
            return;
        }
        if (g.f269055b == null) {
            g.f269055b = f.f269054a;
        }
        g.f269055b.a(allReportRecord, new j() { // from class: com.tencent.midas.data.APPluginReportManager.2
            public AnonymousClass2() {
            }

            @Override // ib.j
            public void onError(a aVar) {
            }

            @Override // ib.j
            public void onFinish(a aVar) {
            }

            @Override // ib.j
            public void onStop(a aVar) {
            }
        });
    }

    public void initInterfaceInit(String str, APMidasBaseRequest aPMidasBaseRequest) {
        String string;
        APInitData.init();
        APInitData aPInitDataSingleton = APInitData.singleton();
        try {
            string = UUID.randomUUID().toString();
        } catch (Exception unused) {
            string = "";
        }
        aPInitDataSingleton.setInitGUID(string);
        APInitData.singleton().setInitInterfaceTime(System.currentTimeMillis());
        APPluginDataInterface.init();
        APPluginDataInterface.singleton().setLaunchInterface(str);
        APMidasAnalyzeParams.getInstance().AnalyzeParams(aPMidasBaseRequest);
    }

    public void insertData(String str, String str2, String str3, String str4) {
        APLog.i("insertTimeData interfaceName=", str + " format=" + str2 + " action=" + str3 + " extend=" + str4);
        insertOneRecord(str, str2, str3, str4);
    }

    public void insertTimeData(String str, String str2) {
        long jCurrentTimeMillis;
        APLog.i("insertTimeData interfaceName=", str);
        APLog.i("insertTimeData timeName=", str2);
        if (TextUtils.isEmpty(APPluginDataInterface.singleton().getOfferId())) {
            return;
        }
        if (str == APMidasPluginInfo.LAUNCH_INTERFACE_INIT) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - APInitData.singleton().getInitInterfaceTime();
            APLog.i("\u65f6\u8017", "insertTimeData timeName=" + str2 + ",initTime:" + jCurrentTimeMillis2);
            insertOneRecord(str, MIDASPLUGIN_FORMAT_TIME, "", constructTimeReport(str2, jCurrentTimeMillis2));
            return;
        }
        if (APPluginDataInterface.singleton().getProcessData() != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - APPluginDataInterface.singleton().getProcessData().getPayInterfaceTime();
        } else {
            jCurrentTimeMillis = 0;
        }
        APLog.i("\u65f6\u8017", "insertTimeData timeName=" + str2 + ",payTime:" + jCurrentTimeMillis);
        insertOneRecord(str, MIDASPLUGIN_FORMAT_TIME, "", constructTimeReport(str2, jCurrentTimeMillis));
    }

    public void insertTimeDataEx(String str, String str2, long j16) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        APLog.d("insertTimeDataEx", "timeName:" + str2 + ",time" + jCurrentTimeMillis);
        insertTimeData(str, str2, jCurrentTimeMillis);
    }

    public void payInterfaceInit(APMidasBaseRequest aPMidasBaseRequest, String str) {
        String string;
        APPluginDataInterface.init();
        APPluginDataInterface.singleton().setLaunchInterface(str);
        APMultiProcessData aPMultiProcessData = new APMultiProcessData();
        try {
            string = UUID.randomUUID().toString();
        } catch (Exception unused) {
            string = "";
        }
        aPMultiProcessData.setGuid(string);
        long jCurrentTimeMillis = System.currentTimeMillis();
        APLog.i("showFirstPageInsertDB=====", "all:" + jCurrentTimeMillis);
        aPMultiProcessData.setPayInterfaceTime(jCurrentTimeMillis);
        if (APInitData.singleton().getInitInterfaceTime() < 1) {
            aPMultiProcessData.setIntervalTime(0);
        } else {
            aPMultiProcessData.setIntervalTime((int) (System.currentTimeMillis() - APInitData.singleton().getInitInterfaceTime()));
        }
        APPluginDataInterface.singleton().setProcessData(aPMultiProcessData);
        APMidasAnalyzeParams.getInstance().setSaveType(aPMidasBaseRequest);
        APMidasAnalyzeParams.getInstance().AnalyzeParams(aPMidasBaseRequest);
    }

    public void reportDirectRecord(APMidasDirectRequest aPMidasDirectRequest, String str, String str2) {
        String string = "";
        try {
            APMidasAnalyzeParams.getInstance().AnalyzeParams(aPMidasDirectRequest);
            APClickStreamParams aPClickStreamParams = new APClickStreamParams();
            aPClickStreamParams.device = "android_v" + APMidasPayAPI.getMidasPluginVersion();
            aPClickStreamParams.openid = APPluginDataInterface.singleton().getOpenId();
            aPClickStreamParams.format = str;
            aPClickStreamParams.from = "";
            aPClickStreamParams.offerid = APPluginDataInterface.singleton().getOfferId();
            aPClickStreamParams.f34554pf = APPluginDataInterface.singleton().getPf();
            aPClickStreamParams.SessionId = APPluginDataInterface.singleton().getSessionId();
            aPClickStreamParams.SessionType = APPluginDataInterface.singleton().getSessionType();
            if (!TextUtils.isEmpty(str2)) {
                aPClickStreamParams.extend = b.f(str2, 3);
            }
            int saveType = APPluginDataInterface.singleton().getSaveType();
            if (saveType == 0) {
                aPClickStreamParams.savetype = "game";
            } else if (saveType == 1) {
                aPClickStreamParams.savetype = "goods";
            } else if (saveType == 2 || saveType == 3) {
                aPClickStreamParams.savetype = "acct";
            } else if (saveType == 4) {
                aPClickStreamParams.savetype = "month";
            } else if (saveType != 5) {
                aPClickStreamParams.savetype = "game";
            } else {
                aPClickStreamParams.savetype = "subscribe";
            }
            aPClickStreamParams.currentTimeMillis = String.valueOf(System.currentTimeMillis());
            aPClickStreamParams.dataId = APDataId.getDataId();
            try {
                string = UUID.randomUUID().toString();
            } catch (Exception unused) {
            }
            aPClickStreamParams.VipFlags = string;
            ArrayList<APClickStreamParams> arrayList = new ArrayList<>();
            arrayList.add(aPClickStreamParams);
            String allReportRecord = getAllReportRecord(arrayList);
            if (TextUtils.isEmpty(allReportRecord)) {
                return;
            }
            if (g.f269055b == null) {
                g.f269055b = f.f269054a;
            }
            g.f269055b.b(aPMidasDirectRequest, allReportRecord, new j() { // from class: com.tencent.midas.data.APPluginReportManager.3
                public AnonymousClass3() {
                }

                @Override // ib.j
                public void onError(a aVar) {
                }

                @Override // ib.j
                public void onFinish(a aVar) {
                }

                @Override // ib.j
                public void onStop(a aVar) {
                }
            });
        } catch (Exception e16) {
            APLog.i("APPluginReportManager", "reportDirectRecord error:" + e16.toString());
        }
    }

    public void reportImmediatelyOneRecord(String str, String str2, String str3) {
        APClickStreamParams aPClickStreamParams = new APClickStreamParams();
        aPClickStreamParams.device = "android_v" + APMidasPayAPI.getMidasPluginVersion();
        aPClickStreamParams.openid = APPluginDataInterface.singleton().getOpenId();
        aPClickStreamParams.format = str2;
        aPClickStreamParams.from = "";
        aPClickStreamParams.offerid = APPluginDataInterface.singleton().getOfferId();
        aPClickStreamParams.f34554pf = APPluginDataInterface.singleton().getPf();
        aPClickStreamParams.SessionId = APPluginDataInterface.singleton().getSessionId();
        aPClickStreamParams.SessionType = APPluginDataInterface.singleton().getSessionType();
        if (!TextUtils.isEmpty(str3)) {
            aPClickStreamParams.extend = b.f(str3, 3);
        }
        int saveType = APPluginDataInterface.singleton().getSaveType();
        if (saveType == 0) {
            aPClickStreamParams.savetype = "game";
        } else if (saveType == 1) {
            aPClickStreamParams.savetype = "goods";
        } else if (saveType == 2 || saveType == 3) {
            aPClickStreamParams.savetype = "acct";
        } else if (saveType == 4) {
            aPClickStreamParams.savetype = "month";
        } else if (saveType != 5) {
            aPClickStreamParams.savetype = "game";
        } else {
            aPClickStreamParams.savetype = "subscribe";
        }
        aPClickStreamParams.currentTimeMillis = String.valueOf(System.currentTimeMillis());
        if (str.equals(APMidasPluginInfo.LAUNCH_INTERFACE_INIT)) {
            APInitData.singleton();
            aPClickStreamParams.dataId = APInitData.getInitdataCount();
            aPClickStreamParams.VipFlags = APInitData.singleton().getInitGUID();
        } else {
            aPClickStreamParams.dataId = APDataId.getDataId();
            APMultiProcessData processData = APPluginDataInterface.singleton().getProcessData();
            if (processData != null) {
                aPClickStreamParams.VipFlags = processData.getGuid();
            }
        }
        ArrayList<APClickStreamParams> arrayList = new ArrayList<>();
        arrayList.add(aPClickStreamParams);
        String allReportRecord = getAllReportRecord(arrayList);
        if (TextUtils.isEmpty(allReportRecord)) {
            return;
        }
        if (g.f269055b == null) {
            g.f269055b = f.f269054a;
        }
        g.f269055b.a(allReportRecord, new j() { // from class: com.tencent.midas.data.APPluginReportManager.1
            public AnonymousClass1() {
            }

            @Override // ib.j
            public void onError(a aVar) {
            }

            @Override // ib.j
            public void onFinish(a aVar) {
            }

            @Override // ib.j
            public void onStop(a aVar) {
            }
        });
    }

    private APPluginReportManager() {
        this.initDataReport = null;
        this.payDataReport = null;
        this.initDataReport = new ArrayList<>();
        this.payDataReport = new ArrayList<>();
    }

    public void insertTimeData(String str, String str2, long j16) {
        APLog.d("insertTimeData interfaceName=", str + " timeName=" + str2 + " time=" + String.valueOf(j16));
        if (TextUtils.isEmpty(APPluginDataInterface.singleton().getOfferId())) {
            return;
        }
        if (str == APMidasPluginInfo.LAUNCH_INTERFACE_INIT) {
            insertOneRecord(str, MIDASPLUGIN_FORMAT_TIME, "", constructTimeReport(str2, j16));
        } else {
            insertOneRecord(str, MIDASPLUGIN_FORMAT_TIME, "", constructTimeReport(str2, j16));
        }
    }
}
