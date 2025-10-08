package com.tencent.mm.normsgext;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import cd3.r0;
import com.tencent.cso.CsoLoader;
import com.tencent.mm.plugin.normsg.u;
import com.tencent.mm.plugin.report.service.g0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CountDownLatch;
import vn.w0;

/* loaded from: classes6.dex */
final class d {

    public static final class m {
        static {
            StringBuilder sbReverse = new StringBuilder("tahcew").reverse();
            sbReverse.append(new StringBuilder("txegsmron").reverse().toString());
            String string = sbReverse.toString();
            if (Process.myPid() != Process.myTid()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new e(string, countDownLatch));
                try {
                    countDownLatch.await();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(string);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/normsgext/d$m", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            ie0.a.f(obj, "com/tencent/mm/normsgext/d$m", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        }

        public static native boolean ba(int i16, byte[] bArr, int i17, int i18, QValue<Integer> qValue, QValue<Integer> qValue2, QValue<byte[]> qValue3);
    }

    /* loaded from: classes11.dex */
    public static final class n {

        /* renamed from: a, reason: collision with root package name */
        public static volatile a f68082a;

        public static synchronized void c0(a aVar) {
            f68082a = aVar;
        }

        public static synchronized String c1() {
            if (f68082a == null) {
                return "";
            }
            f68082a.getClass();
            return "";
        }

        private static String c10() {
            if (f68082a == null) {
                return "";
            }
            ((u) f68082a).getClass();
            return w0.k();
        }

        private static boolean c11(String str, byte[] bArr) {
            if (f68082a != null) {
                return ((u) f68082a).Ca(str, bArr);
            }
            return false;
        }

        private static byte[] c12(String str) {
            return f68082a != null ? ((u) f68082a).fa(str) : new byte[0];
        }

        private static void c13(String str) {
            if (f68082a != null) {
                ((u) f68082a).Fa(str);
            }
        }

        private static String c14() {
            return f68082a != null ? ((u) f68082a).q8() : "";
        }

        private static String c15(Context context, String str) {
            return f68082a != null ? ((u) f68082a).da(context, str) : str;
        }

        private static boolean c16(Context context) {
            if (f68082a != null) {
                return ((u) f68082a).ma(context);
            }
            return false;
        }

        public static synchronized long c2() {
            if (f68082a == null) {
                return 0L;
            }
            return ((u) f68082a).ga();
        }

        public static synchronized void c3(int i16, String str) {
            if (f68082a != null) {
                ((u) f68082a).getClass();
                g0.INSTANCE.kvStat(i16, str);
            }
        }

        public static synchronized void c4(int i16, int i17, int i18) {
            if (f68082a != null) {
                ((u) f68082a).getClass();
                g0.INSTANCE.B(i16, i17, i18);
            }
        }

        public static synchronized void c5(int i16, int i17, int i18, int i19) {
            if (f68082a != null) {
                ((u) f68082a).getClass();
                g0.INSTANCE.m(i16, i17, i18, i19, true);
            }
        }

        public static synchronized String c6() {
            return "";
        }

        public static synchronized String c7() {
            if (f68082a == null) {
                return "";
            }
            ((u) f68082a).getClass();
            String str = i14.u.a().f266270a;
            if (str == null) {
                str = "";
            }
            return str;
        }

        private static boolean c8() {
            if (f68082a == null) {
                return false;
            }
            ((u) f68082a).getClass();
            return r0.f23102b;
        }

        private static String c9() {
            if (f68082a == null) {
                return "";
            }
            ((u) f68082a).getClass();
            String str = i14.u.a().f266271b;
            return str != null ? str : "";
        }
    }
}
