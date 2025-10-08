package com.tencent.mm.normsgcontent;

import android.text.TextUtils;
import com.tencent.cso.CsoLoader;
import com.tencent.mm.plugin.normsg.u;
import com.tencent.mm.plugin.report.service.g0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
final class e {

    public static final class m {
        static {
            StringBuilder sbReverse = new StringBuilder("wg").reverse();
            sbReverse.append(new StringBuilder("ofni").reverse().toString());
            String string = sbReverse.toString();
            ArrayList arrayList = new ArrayList();
            arrayList.add(string);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/normsgcontent/e$m", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            ie0.a.f(obj, "com/tencent/mm/normsgcontent/e$m", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        }

        public static native byte[] aa(String str, String str2, String str3, int i16, int i17);
    }

    /* loaded from: classes11.dex */
    public static final class n {

        /* renamed from: a, reason: collision with root package name */
        public static volatile a f68081a;

        public static synchronized void c0(a aVar) {
            f68081a = aVar;
        }

        public static synchronized void c1(int i16, String str) {
            if (f68081a != null) {
                ((u) f68081a).getClass();
                g0.INSTANCE.kvStat(i16, str);
            }
        }

        public static synchronized void c2(int i16, int i17, int i18) {
            if (f68081a != null) {
                ((u) f68081a).getClass();
                g0.INSTANCE.B(i16, i17, i18);
            }
        }

        public static synchronized void c3(int i16, int i17, int i18, int i19) {
            if (f68081a != null) {
                ((u) f68081a).getClass();
                g0.INSTANCE.m(i16, i17, i18, i19, true);
            }
        }

        private static boolean c4(String str, byte[] bArr) {
            if (f68081a != null) {
                return ((u) f68081a).Ca(str, bArr);
            }
            return false;
        }

        private static byte[] c5(String str) {
            return f68081a != null ? ((u) f68081a).fa(str) : new byte[0];
        }

        private static void c6(String str) {
            if (f68081a != null) {
                ((u) f68081a).Fa(str);
            }
        }

        private static String c7() {
            if (f68081a == null) {
                return "";
            }
            String strYa = ((u) f68081a).ya();
            return !TextUtils.isEmpty(strYa) ? strYa : "";
        }
    }
}
