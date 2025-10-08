package com.hilive.mediasdk;

/* loaded from: classes6.dex */
public class LogDelegate {
    private static ILog sImp = new DefaultLog();

    public static class DefaultLog implements ILog {
        private DefaultLog() {
        }

        @Override // com.hilive.mediasdk.LogDelegate.ILog
        public void d(String str, String str2, Object... objArr) {
            if (objArr != null) {
                try {
                    if (objArr.length > 0) {
                        String.format(str2, objArr);
                    }
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.hilive.mediasdk.LogDelegate.ILog
        public void e(String str, String str2, Object... objArr) {
            if (objArr != null) {
                try {
                    if (objArr.length > 0) {
                        String.format(str2, objArr);
                    }
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.hilive.mediasdk.LogDelegate.ILog
        public void i(String str, String str2, Object... objArr) {
            if (objArr != null) {
                try {
                    if (objArr.length > 0) {
                        String.format(str2, objArr);
                    }
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.hilive.mediasdk.LogDelegate.ILog
        public void printStackTrace(String str, Throwable th6, String str2, Object... objArr) {
            if (th6 == null || objArr == null) {
                return;
            }
            try {
                if (objArr.length > 0) {
                    String.format(str2, objArr);
                }
            } catch (Exception unused) {
            }
        }

        @Override // com.hilive.mediasdk.LogDelegate.ILog
        public void v(String str, String str2, Object... objArr) {
            if (objArr != null) {
                try {
                    if (objArr.length > 0) {
                        String.format(str2, objArr);
                    }
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.hilive.mediasdk.LogDelegate.ILog
        public void w(String str, String str2, Object... objArr) {
            if (objArr != null) {
                try {
                    if (objArr.length > 0) {
                        String.format(str2, objArr);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public interface ILog {
        void d(String str, String str2, Object... objArr);

        void e(String str, String str2, Object... objArr);

        void i(String str, String str2, Object... objArr);

        void printStackTrace(String str, Throwable th6, String str2, Object... objArr);

        void v(String str, String str2, Object... objArr);

        void w(String str, String str2, Object... objArr);
    }

    public static void d(String str, String str2, Object... objArr) {
        sImp.d(str, str2, objArr);
    }

    public static void e(String str, String str2, Object... objArr) {
        sImp.e(str, str2, objArr);
    }

    public static void i(String str, String str2, Object... objArr) {
        sImp.i(str, str2, objArr);
    }

    public static void printStackTrace(String str, Throwable th6, String str2, Object... objArr) {
        sImp.printStackTrace(str, th6, str2, objArr);
    }

    public static void setImp(ILog iLog) {
        if (iLog != null) {
            sImp = iLog;
        }
    }

    public static void v(String str, String str2, Object... objArr) {
        sImp.v(str, str2, objArr);
    }

    public static void w(String str, String str2, Object... objArr) {
        sImp.w(str, str2, objArr);
    }
}
