package com.tencent.mm.normsg;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import bv4.n0;
import cd3.f0;
import cd3.l0;
import cd3.r0;
import com.tencent.mars.comm.NetworkSignalUtil;
import com.tencent.mm.plugin.normsg.NormsgDataService;
import com.tencent.mm.plugin.normsg.u;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.u0;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.util.HotpotService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kb0.r;
import nd4.p0;
import rg0.j1;
import vn.w0;
import wq4.xk4;

/* loaded from: classes11.dex */
final class c {

    public static final class p {
        static {
            StringBuilder sbReverse = new StringBuilder("tahcew").reverse();
            sbReverse.append(new StringBuilder("gsmron").reverse().toString());
            String string = sbReverse.toString();
            ArrayList arrayList = new ArrayList();
            arrayList.add(string);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/normsg/c$p", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            System.loadLibrary((String) arrayList.get(0));
            ie0.a.f(obj, "com/tencent/mm/normsg/c$p", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        }

        public static native byte[] aa(int i16, int i17, int i18);

        public static native boolean ab();

        public static native String ac(String str, boolean z16);

        public static native byte[] ad();

        public static native byte[] ae(int i16);

        public static native byte[] af(int i16);

        public static native boolean ag();

        public static native boolean ah();

        public static native boolean ai();

        public static native boolean aj();

        public static native void ak();

        public static native boolean al();

        public static native byte[] am(Intent intent);

        public static native byte[] an(String str, long j16, String str2, int i16);

        public static native int ao();

        public static native byte[] ap(int i16, String str, long j16, int i17, String str2);

        public static native byte[] aq(String str, String str2, String str3, String str4, String str5, int i16);

        public static native byte[] ar(long j16, Object obj, Object obj2, long j17, Object obj3, Object obj4);

        public static native byte[] as(byte[] bArr);

        public static native byte[] at(int i16, List<i> list, int i17);

        public static native byte[] au(String str);

        public static native String ba(int i16);

        public static native String bb(int i16);

        public static native boolean bc(int i16, byte[] bArr, int i17, int i18, PValue<Integer> pValue, PValue<Integer> pValue2, PValue<byte[]> pValue3);

        public static native boolean bd(byte[] bArr, int i16, int i17, PValue<byte[]> pValue, PValue<byte[]> pValue2);

        public static native boolean be(byte[] bArr, int i16, int i17, PValue<byte[]> pValue, PValue<byte[]> pValue2);

        public static native boolean ca(Object obj, Class<?> cls);

        public static native boolean cb(Object obj);

        public static native void da(String str);

        public static native void db(String str);

        public static native void dc(String str);

        public static native boolean dd(String str);

        public static native byte[] de(String str);

        public static native void df(String str, String str2, String str3);

        public static native void dg(String str, MotionEvent motionEvent, int i16);

        public static native void dh(String str);

        public static native boolean di(String str);

        public static native byte[] dj(String str, boolean z16);

        public static native String dk(String str);

        public static native void dl(String str, int i16);

        public static native boolean dm(String str, MotionEvent motionEvent, String str2);

        public static native byte[] dn(String str);

        public static native void dp(String str);

        public static native byte[] ea(int i16, int i17);

        public static native boolean eb(byte[] bArr, int i16, int i17);

        public static native boolean ec();

        public static native byte[] ed();

        public static native byte[] ee();

        public static native String ef();

        public static native String eg();

        public static native String eh();

        public static native void fa(String str, int i16, int i17);

        public static native void fb(int i16, List<h> list);

        public static native boolean fc();

        public static native void fd();

        public static native void fe(int i16);

        public static native void ff(int i16);

        public static native boolean fg(String str);

        public static native void fh(String str);

        public static native byte[] fi(String str);

        public static native void fj(String str);

        public static native void fk();

        public static native int fl(String str);
    }

    public static final class q {

        /* renamed from: a */
        public static volatile b f68059a;

        public static synchronized void c0(b bVar) {
            f68059a = bVar;
        }

        public static synchronized String c1() {
            if (f68059a == null) {
                return "";
            }
            f68059a.getClass();
            return "";
        }

        private static String c10() {
            if (f68059a == null) {
                return "";
            }
            ((u) f68059a).getClass();
            return w0.k();
        }

        private static boolean c11(String str, byte[] bArr) {
            if (f68059a != null) {
                return ((u) f68059a).Ca(str, bArr);
            }
            return false;
        }

        private static byte[] c12(String str) {
            return f68059a != null ? ((u) f68059a).fa(str) : new byte[0];
        }

        private static void c13(String str) {
            if (f68059a != null) {
                ((u) f68059a).Fa(str);
            }
        }

        private static String c14() {
            return f68059a != null ? ((u) f68059a).q8() : "";
        }

        private static String c15(Context context, String str) {
            return f68059a != null ? ((u) f68059a).da(context, str) : str;
        }

        private static boolean c16(Context context) {
            if (f68059a != null) {
                return ((u) f68059a).ma(context);
            }
            return false;
        }

        private static boolean c17() {
            String strT;
            if (f68059a == null) {
                return false;
            }
            ((u) f68059a).getClass();
            try {
                strT = (String) j1.u().d().l(274436, null);
            } catch (Throwable th6) {
                m2.n("MicroMsg.NormsgSourceImpl", th6, "[-] Error happened.", new Object[0]);
                strT = r4.H("mmkv_crossprocess_infos").t("mmkv_key_user_reg_ic", null);
            }
            if (TextUtils.isEmpty(strT)) {
                return true;
            }
            Set set = f0.f23061a;
            if (cv0.c.f(strT)) {
                return true;
            }
            f0.f23061a.contains(strT.toUpperCase());
            return true;
        }

        private static String c18(int i16) {
            if (f68059a == null) {
                return "";
            }
            ((u) f68059a).getClass();
            return (i16 & 1) > 0 ? v0.f182545a.j(false) : v0.f182545a.j(true);
        }

        private static String c19(int i16) {
            if (f68059a == null) {
                return "";
            }
            ((u) f68059a).getClass();
            return (i16 & 1) > 0 ? v0.f182545a.f(false) : v0.f182545a.f(true);
        }

        public static synchronized long c2() {
            if (f68059a == null) {
                return 0L;
            }
            return ((u) f68059a).ga();
        }

        private static List<String> c20() {
            if (f68059a == null) {
                return new ArrayList();
            }
            u uVar = (u) f68059a;
            uVar.getClass();
            try {
                LinkedList linkedList = new LinkedList();
                Collections.sort(linkedList, new com.tencent.mm.plugin.normsg.k(uVar));
                ArrayList arrayList = new ArrayList();
                for (int i16 = 0; i16 < linkedList.size(); i16++) {
                    String str = ((u0) linkedList.get(i16)).f182524b;
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(str);
                        if (arrayList.size() >= 5) {
                            return arrayList;
                        }
                    }
                }
                return arrayList;
            } catch (Throwable th6) {
                m2.n("MicroMsg.NormsgSourceImpl", th6, "[-] Error happened.", new Object[0]);
                return new ArrayList();
            }
        }

        private static long c21() {
            if (f68059a == null) {
                return -1L;
            }
            ((u) f68059a).getClass();
            try {
                return NetworkSignalUtil.getGSMSignalStrength();
            } catch (Throwable th6) {
                m2.n("MicroMsg.NormsgSourceImpl", th6, "[-] Error happened.", new Object[0]);
                return -1L;
            }
        }

        private static String c22() {
            if (f68059a == null) {
                return "";
            }
            ((u) f68059a).getClass();
            return w0.c();
        }

        private static boolean c23() {
            if (f68059a == null) {
                return false;
            }
            ((u) f68059a).getClass();
            return !(!"false".equalsIgnoreCase(vj0.a.f383341a));
        }

        private static int c24(Context context) {
            if (f68059a == null) {
                return 2;
            }
            ((u) f68059a).getClass();
            int i16 = NormsgDataService.f143571f;
            try {
                Bundle bundleA = HotpotService.a(context, NormsgDataService.class, 3, null);
                if (bundleA != null) {
                    return bundleA.getInt("result");
                }
                return 2;
            } catch (Throwable th6) {
                m2.n("MicroMsg.NormsgDS", th6, "Fail to call m3.", new Object[0]);
                return 2;
            }
        }

        private static Object c25() {
            if (f68059a == null) {
                return null;
            }
            ((u) f68059a).getClass();
            try {
                xk4 xk4VarH = l0.INSTANCE.h();
                if (xk4VarH != null) {
                    return new g(xk4VarH.f414426d, xk4VarH.f414427e, xk4VarH.f414428f);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.NormsgSourceImpl", "get sri error: %s", e16.toString());
            }
            return new g(0, "", 0L);
        }

        private static int c26() {
            if (f68059a == null) {
                return 0;
            }
            ((u) f68059a).getClass();
            if (!j1.a()) {
                return 0;
            }
            ((r) ((lb0.n) n0.c(lb0.n.class))).getClass();
            if (p0.f()) {
                return 1;
            }
            ((r) ((lb0.n) n0.c(lb0.n.class))).getClass();
            if (p0.e()) {
                return 2;
            }
            if (gp.b.H()) {
                return 3;
            }
            ((r) ((lb0.n) n0.c(lb0.n.class))).getClass();
            return p0.d() ? 4 : 0;
        }

        private static String c27() {
            if (f68059a == null) {
                return "";
            }
            ((u) f68059a).getClass();
            return w0.p();
        }

        public static synchronized void c3(int i16, String str) {
            if (f68059a != null) {
                ((u) f68059a).getClass();
                g0.INSTANCE.kvStat(i16, str);
            }
        }

        public static synchronized void c4(int i16, int i17, int i18) {
            if (f68059a != null) {
                ((u) f68059a).getClass();
                g0.INSTANCE.B(i16, i17, i18);
            }
        }

        public static synchronized void c5(int i16, int i17, int i18, int i19) {
            if (f68059a != null) {
                ((u) f68059a).getClass();
                g0.INSTANCE.m(i16, i17, i18, i19, true);
            }
        }

        public static synchronized String c6() {
            return "";
        }

        public static synchronized String c7() {
            if (f68059a == null) {
                return "";
            }
            ((u) f68059a).getClass();
            String str = i14.u.a().f266270a;
            if (str == null) {
                str = "";
            }
            return str;
        }

        private static boolean c8() {
            if (f68059a == null) {
                return false;
            }
            ((u) f68059a).getClass();
            return r0.f23102b;
        }

        private static String c9() {
            if (f68059a == null) {
                return "";
            }
            ((u) f68059a).getClass();
            String str = i14.u.a().f266271b;
            return str != null ? str : "";
        }
    }
}
