package com.tencent.midas.comm;

import android.content.Context;
import com.tencent.midas.comm.log.util.APLogDataReporter;
import com.tencent.midas.data.APPluginReportManager;

/* loaded from: classes11.dex */
public class APLogUtil {
    private static boolean HAS_INIT_LOG_IN_MAIN_PROCESS;
    private static boolean HAS_INIT_LOG_IN_NEW_PROCESS;
    public static boolean IS_IN_NEW_PROCESS;

    /* renamed from: com.tencent.midas.comm.APLogUtil$1 */
    public static class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context val$context;
        final /* synthetic */ boolean val$isLogEnable;
        final /* synthetic */ String val$logCallbackClassName;

        /* renamed from: com.tencent.midas.comm.APLogUtil$1$1 */
        public class C00451 implements APLogDataReporter.Reporter {
            public C00451() {
            }

            @Override // com.tencent.midas.comm.log.util.APLogDataReporter.Reporter
            public void report(String str, String str2, String str3) {
                APPluginReportManager.getInstance().insertData(str, str2, "", str3);
            }
        }

        public AnonymousClass1(Context context, boolean z16, String str) {
            context = context;
            z = z16;
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                APLogInfo aPLogInfo = new APLogInfo();
                APLogDataReporter.getInstance().setReporter(new APLogDataReporter.Reporter() { // from class: com.tencent.midas.comm.APLogUtil.1.1
                    public C00451() {
                    }

                    @Override // com.tencent.midas.comm.log.util.APLogDataReporter.Reporter
                    public void report(String str, String str2, String str3) {
                        APPluginReportManager.getInstance().insertData(str, str2, "", str3);
                    }
                });
                aPLogInfo.setContext(context);
                aPLogInfo.setLogEnable(z);
                aPLogInfo.setAutoFlush(true);
                aPLogInfo.setLogTag("TencentPay");
                aPLogInfo.setLogCallbackClassName(str);
                APLog.init(aPLogInfo);
                boolean unused = APLogUtil.HAS_INIT_LOG_IN_NEW_PROCESS = true;
            } catch (Throwable th6) {
                APLog.e("APLogUtil init", th6.toString());
            }
        }
    }

    /* renamed from: com.tencent.midas.comm.APLogUtil$2 */
    public static class AnonymousClass2 implements Runnable {
        final /* synthetic */ Context val$context;
        final /* synthetic */ boolean val$isLogEnable;
        final /* synthetic */ String val$logCallbackClassName;

        /* renamed from: com.tencent.midas.comm.APLogUtil$2$1 */
        public class AnonymousClass1 implements APLogDataReporter.Reporter {
            public AnonymousClass1() {
            }

            @Override // com.tencent.midas.comm.log.util.APLogDataReporter.Reporter
            public void report(String str, String str2, String str3) {
                APPluginReportManager.getInstance().insertData(str, str2, "", str3);
            }
        }

        public AnonymousClass2(Context context, boolean z16, String str) {
            context = context;
            z = z16;
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                APLogInfo aPLogInfo = new APLogInfo();
                APLogDataReporter.getInstance().setReporter(new APLogDataReporter.Reporter() { // from class: com.tencent.midas.comm.APLogUtil.2.1
                    public AnonymousClass1() {
                    }

                    @Override // com.tencent.midas.comm.log.util.APLogDataReporter.Reporter
                    public void report(String str, String str2, String str3) {
                        APPluginReportManager.getInstance().insertData(str, str2, "", str3);
                    }
                });
                aPLogInfo.setContext(context);
                aPLogInfo.setLogEnable(z);
                aPLogInfo.setAutoFlush(true);
                aPLogInfo.setLogTag("TencentPay");
                aPLogInfo.setLogCallbackClassName(str);
                APLog.init(aPLogInfo);
            } catch (Throwable th6) {
                APLog.e("APLogUtil init", th6.toString());
            }
        }
    }

    public static void flushIfNewProcess() {
        if (!IS_IN_NEW_PROCESS || APLog.getLogInfo() == null || APLog.getLogInfo().isAutoFlush()) {
            return;
        }
        APLog.flush();
    }

    public static void initAPLogIfNewProcess(Context context, boolean z16, boolean z17, String str) {
        if (!z16 || HAS_INIT_LOG_IN_NEW_PROCESS) {
            return;
        }
        IS_IN_NEW_PROCESS = true;
        new Thread(new Runnable() { // from class: com.tencent.midas.comm.APLogUtil.1
            final /* synthetic */ Context val$context;
            final /* synthetic */ boolean val$isLogEnable;
            final /* synthetic */ String val$logCallbackClassName;

            /* renamed from: com.tencent.midas.comm.APLogUtil$1$1 */
            public class C00451 implements APLogDataReporter.Reporter {
                public C00451() {
                }

                @Override // com.tencent.midas.comm.log.util.APLogDataReporter.Reporter
                public void report(String str, String str2, String str3) {
                    APPluginReportManager.getInstance().insertData(str, str2, "", str3);
                }
            }

            public AnonymousClass1(Context context2, boolean z172, String str2) {
                context = context2;
                z = z172;
                str = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    APLogInfo aPLogInfo = new APLogInfo();
                    APLogDataReporter.getInstance().setReporter(new APLogDataReporter.Reporter() { // from class: com.tencent.midas.comm.APLogUtil.1.1
                        public C00451() {
                        }

                        @Override // com.tencent.midas.comm.log.util.APLogDataReporter.Reporter
                        public void report(String str2, String str22, String str3) {
                            APPluginReportManager.getInstance().insertData(str2, str22, "", str3);
                        }
                    });
                    aPLogInfo.setContext(context);
                    aPLogInfo.setLogEnable(z);
                    aPLogInfo.setAutoFlush(true);
                    aPLogInfo.setLogTag("TencentPay");
                    aPLogInfo.setLogCallbackClassName(str);
                    APLog.init(aPLogInfo);
                    boolean unused = APLogUtil.HAS_INIT_LOG_IN_NEW_PROCESS = true;
                } catch (Throwable th6) {
                    APLog.e("APLogUtil init", th6.toString());
                }
            }
        }).start();
    }

    public static void initAPLogInPlugin(Context context, boolean z16, String str) {
        if (HAS_INIT_LOG_IN_MAIN_PROCESS) {
            return;
        }
        HAS_INIT_LOG_IN_MAIN_PROCESS = true;
        new Thread(new Runnable() { // from class: com.tencent.midas.comm.APLogUtil.2
            final /* synthetic */ Context val$context;
            final /* synthetic */ boolean val$isLogEnable;
            final /* synthetic */ String val$logCallbackClassName;

            /* renamed from: com.tencent.midas.comm.APLogUtil$2$1 */
            public class AnonymousClass1 implements APLogDataReporter.Reporter {
                public AnonymousClass1() {
                }

                @Override // com.tencent.midas.comm.log.util.APLogDataReporter.Reporter
                public void report(String str, String str2, String str3) {
                    APPluginReportManager.getInstance().insertData(str, str2, "", str3);
                }
            }

            public AnonymousClass2(Context context2, boolean z162, String str2) {
                context = context2;
                z = z162;
                str = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    APLogInfo aPLogInfo = new APLogInfo();
                    APLogDataReporter.getInstance().setReporter(new APLogDataReporter.Reporter() { // from class: com.tencent.midas.comm.APLogUtil.2.1
                        public AnonymousClass1() {
                        }

                        @Override // com.tencent.midas.comm.log.util.APLogDataReporter.Reporter
                        public void report(String str2, String str22, String str3) {
                            APPluginReportManager.getInstance().insertData(str2, str22, "", str3);
                        }
                    });
                    aPLogInfo.setContext(context);
                    aPLogInfo.setLogEnable(z);
                    aPLogInfo.setAutoFlush(true);
                    aPLogInfo.setLogTag("TencentPay");
                    aPLogInfo.setLogCallbackClassName(str);
                    APLog.init(aPLogInfo);
                } catch (Throwable th6) {
                    APLog.e("APLogUtil init", th6.toString());
                }
            }
        }).start();
    }
}
