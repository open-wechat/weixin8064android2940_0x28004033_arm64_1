package com.tencent.mars.stn;

import com.tencent.mars.Mars;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class StnLogic {
    public static final int CONNECTED = 4;
    public static final int CONNECTTING = 3;
    public static int ECHECK_NEVER = 0;
    public static int ECHECK_NEXT = 0;
    public static int ECHECK_NOW = 0;
    public static final int GATEWAY_FAILED = 1;
    public static final int INVALID_TASK_ID = -1;
    public static final int NETWORK_UNAVAILABLE = 0;
    public static final int NETWORK_UNKNOWN = -1;
    public static int RESP_FAIL_HANDLE_DEFAULT = 0;
    public static int RESP_FAIL_HANDLE_ECDH_VERSON_MISMATCH = 0;
    public static int RESP_FAIL_HANDLE_NORMAL = 0;
    public static int RESP_FAIL_HANDLE_SESSION_TIMEOUT = 0;
    public static int RESP_FAIL_HANDLE_TASK_END = 0;
    public static final int SERVER_DOWN = 5;
    public static final int SERVER_FAILED = 2;
    private static final String TAG = "mars.StnLogic";
    private static ICallBack callBack = null;
    public static final int ectCancel = 10;
    public static final int ectDial = 2;
    public static final int ectDns = 3;
    public static final int ectEnDecode = 7;
    public static final int ectFalse = 1;
    public static final int ectHttp = 5;
    public static final int ectLocal = 9;
    public static final int ectNetMsgXP = 6;
    public static final int ectOK = 0;
    public static final int ectServer = 8;
    public static final int ectSocket = 4;

    public static class CgiProfile {
        public String netType;
        public long taskStartTime = 0;
        public long startTaskTick = 0;
        public long startTaskTS = 0;
        public long endTaskTick = 0;
        public long startConnectTime = 0;
        public long connectSuccessfulTime = 0;
        public long startHandshakeTime = 0;
        public long handshakeSuccessfulTime = 0;
        public long startSendPacketTime = 0;
        public long sendPacketFinishedTime = 0;
        public long startReadPacketTime = 0;
        public long readPacketFinishedTime = 0;
        public long startEncodePacketTime = 0;
        public long encodePacketFinishedTime = 0;
        public long startDecodePacketTime = 0;
        public long decodePacketFinishedTime = 0;
        public long rtt = 0;
        public int channelType = 0;
        public int protocolType = 0;
    }

    public interface ICallBack {
        public static final int BaseNetDetectEnd = 2;
        public static final int DetectConnectFail = 1;
        public static final int DetectConnectOK = 0;
        public static final int DetectEnd = 4;
        public static final int DetectLongLinkEnd = 0;
        public static final int DetectNotStart = 3;
        public static final int DetectShortLinkEnd = 1;
        public static final int DetectTimeout = 2;

        int buf2Resp(int i16, Object obj, byte[] bArr, int[] iArr, int[] iArr2, int i17, int[] iArr3);

        int getLongLinkIdentifyCheckBuffer(String str, ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2, int[] iArr);

        boolean isLogoned();

        boolean makesureAuthed(String str);

        void networkAnalysisCallBack(int i16, int i17, boolean z16, String str);

        boolean onLongLinkIdentifyResp(String str, byte[] bArr, byte[] bArr2);

        String[] onNewDns(String str);

        void onPush(String str, int i16, int i17, byte[] bArr);

        int onTaskEnd(int i16, Object obj, int i17, int i18, CgiProfile cgiProfile);

        void reportConnectInfo(int i16, int i17);

        boolean req2Buf(int i16, Object obj, ByteArrayOutputStream byteArrayOutputStream, int[] iArr, int i17, String str, int i18);

        void requestDoSync();

        String[] requestNetCheckShortLinkHosts();
    }

    static {
        ArrayList<String> loadLibraries;
        try {
            loadLibraries = getLoadLibraries();
        } catch (UnsatisfiedLinkError unused) {
            Mars.loadCppSharedLibrary();
            loadLibraries = null;
        }
        Mars.checkLoadedModules(loadLibraries, TAG);
        ECHECK_NOW = 0;
        ECHECK_NEXT = 1;
        ECHECK_NEVER = 2;
        RESP_FAIL_HANDLE_NORMAL = 0;
        RESP_FAIL_HANDLE_DEFAULT = -1;
        RESP_FAIL_HANDLE_SESSION_TIMEOUT = -13;
        RESP_FAIL_HANDLE_TASK_END = -14;
        RESP_FAIL_HANDLE_ECDH_VERSON_MISMATCH = -3800;
        callBack = null;
    }

    private static int buf2Resp(int i16, Object obj, byte[] bArr, int[] iArr, int i17, int[] iArr2) {
        return 0;
    }

    public static native void clearTask();

    private static String exception2String(Exception exc) {
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static native int genSequenceId();

    public static native int genTaskID();

    private static native ArrayList<String> getLoadLibraries();

    private static int getLongLinkIdentifyCheckBuffer(String str, ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2, int[] iArr) {
        ICallBack iCallBack = callBack;
        return iCallBack == null ? ECHECK_NEVER : iCallBack.getLongLinkIdentifyCheckBuffer(str, byteArrayOutputStream, byteArrayOutputStream2, iArr);
    }

    public static native boolean hasTask(int i16);

    public static boolean isLogoned() {
        ICallBack iCallBack = callBack;
        if (iCallBack == null) {
            return false;
        }
        return iCallBack.isLogoned();
    }

    public static native void keepSignalling();

    private static boolean makesureAuthed(String str) {
        ICallBack iCallBack = callBack;
        if (iCallBack == null) {
            return false;
        }
        return iCallBack.makesureAuthed(str);
    }

    public static native void makesureLongLinkConnected();

    private static void networkAnalysisCallBack(int i16, int i17, boolean z16, String str) {
        ICallBack iCallBack = callBack;
        if (iCallBack == null) {
            return;
        }
        iCallBack.networkAnalysisCallBack(i16, i17, z16, str);
    }

    private static boolean onLongLinkIdentifyResp(String str, byte[] bArr, byte[] bArr2) {
        ICallBack iCallBack = callBack;
        if (iCallBack == null) {
            return false;
        }
        return iCallBack.onLongLinkIdentifyResp(str, bArr, bArr2);
    }

    private static String[] onNewDns(String str) {
        ICallBack iCallBack = callBack;
        if (iCallBack == null) {
            return null;
        }
        return iCallBack.onNewDns(str);
    }

    private static void onPush(String str, int i16, int i17, byte[] bArr) {
        ICallBack iCallBack = callBack;
        if (iCallBack == null) {
            return;
        }
        iCallBack.onPush(str, i16, i17, bArr);
    }

    private static int onTaskEnd(int i16, Object obj, int i17, int i18, CgiProfile cgiProfile) {
        ICallBack iCallBack = callBack;
        if (iCallBack == null) {
            return 0;
        }
        return iCallBack.onTaskEnd(i16, obj, i17, i18, cgiProfile);
    }

    public static native void redoTask();

    private static void reportConnectStatus(int i16, int i17) {
        ICallBack iCallBack = callBack;
        if (iCallBack == null) {
            return;
        }
        iCallBack.reportConnectInfo(i16, i17);
    }

    private static void reportTaskProfile(String str) {
    }

    private static boolean req2Buf(int i16, Object obj, ByteArrayOutputStream byteArrayOutputStream, int[] iArr, int i17, String str, int i18) {
        ICallBack iCallBack = callBack;
        if (iCallBack == null) {
            return false;
        }
        return iCallBack.req2Buf(i16, obj, byteArrayOutputStream, iArr, i17, str, i18);
    }

    public static void requestDoSync() {
        ICallBack iCallBack = callBack;
        if (iCallBack == null) {
            return;
        }
        iCallBack.requestDoSync();
    }

    private static String[] requestNetCheckShortLinkHosts() {
        ICallBack iCallBack = callBack;
        if (iCallBack == null) {
            return null;
        }
        return iCallBack.requestNetCheckShortLinkHosts();
    }

    public static native void reset();

    public static native void resetAndInitEncoderVersion(int i16, String str);

    public static native void setBackupIPs(String str, String[] strArr);

    public static void setCallBack(ICallBack iCallBack) {
        callBack = iCallBack;
    }

    public static native void setDebugIP(String str, String str2);

    public static void setLonglinkSvrAddr(String str, int[] iArr) {
        setLonglinkSvrAddr(str, iArr, null);
    }

    public static native void setLonglinkSvrAddr(String str, int[] iArr, String str2);

    public static native void setProductID(short s16);

    public static void setShortlinkSvrAddr(int i16) {
        setShortlinkSvrAddr(i16, null);
    }

    public static native void setShortlinkSvrAddr(int i16, String str);

    public static native void setSignallingStrategy(long j16, long j17);

    public static native boolean startNetworkAnalysis();

    public static native void startTask(Task task);

    public static native void stopSignalling();

    public static native void stopTask(int i16);

    public static native void touchTasks();

    private static void trafficData(int i16, int i17) {
    }

    private static int buf2Resp(int i16, Object obj, byte[] bArr, int[] iArr, int[] iArr2, int i17, int[] iArr3) {
        ICallBack iCallBack = callBack;
        return iCallBack == null ? RESP_FAIL_HANDLE_TASK_END : iCallBack.buf2Resp(i16, obj, bArr, iArr, iArr2, i17, iArr3);
    }

    public static class Task {
        public static final int EBoth = 3;
        public static final int EFAST = 1;
        public static final int ELong = 2;
        public static final int ENORMAL = 0;
        public static final int EShort = 1;
        public static final int ETASK_PRIORITY_0 = 0;
        public static final int ETASK_PRIORITY_1 = 1;
        public static final int ETASK_PRIORITY_2 = 2;
        public static final int ETASK_PRIORITY_3 = 3;
        public static final int ETASK_PRIORITY_4 = 4;
        public static final int ETASK_PRIORITY_5 = 5;
        public static final int ETASK_PRIORITY_HIGHEST = 0;
        public static final int ETASK_PRIORITY_LOWEST = 5;
        public static final int ETASK_PRIORITY_NORMAL = 3;
        public static final int ETransportProtocolQUIC = 2;
        public static final int ETransportProtocolTCP = 1;
        public boolean bindCellular;
        public String cgi;
        public long cgiID;
        public int channelSelect;
        public int channelStrategy;
        public int clientSequenceId;
        public int cmdID;
        public Map<String, String> extraInfo;
        public Map<String, String> headers;
        public boolean limitFlow;
        public boolean limitFrequency;
        public boolean longPolling;
        public int longPollingTimeout;
        public boolean needAuthed;
        public boolean needRealtimeNetInfo;
        public boolean networkStatusSensitive;
        public int priority;
        public int retryCount;
        public boolean sendOnly;
        public int serverProcessCost;
        public ArrayList<String> shortLinkHostList;
        public int taskID;
        public int totalTimeout;
        public Object userContext;

        public Task() {
            this.retryCount = -1;
            this.taskID = StnLogic.genTaskID();
            this.headers = new HashMap();
        }

        public Task(int i16, int i17, String str, ArrayList<String> arrayList) {
            this.retryCount = -1;
            this.taskID = StnLogic.genTaskID();
            this.channelSelect = i16;
            this.cmdID = i17;
            this.cgi = str;
            this.shortLinkHostList = arrayList;
            this.sendOnly = false;
            this.needAuthed = true;
            this.limitFlow = true;
            this.limitFrequency = true;
            this.channelStrategy = 0;
            this.networkStatusSensitive = false;
            this.priority = 3;
            this.retryCount = -1;
            this.serverProcessCost = 0;
            this.totalTimeout = 0;
            this.userContext = null;
            this.headers = new HashMap();
            this.longPolling = false;
            this.longPollingTimeout = 0;
            this.needRealtimeNetInfo = false;
            this.bindCellular = false;
        }
    }
}
