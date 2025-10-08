package in3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import mn0.i;
import nt0.w1;
import oh5.g;
import oh5.h;
import on0.f;
import rg0.j1;
import rj.j;
import tq4.lf;
import wq4.fi5;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: a */
    public static final e f271239a;

    /* renamed from: b */
    public static r4 f271240b;

    /* renamed from: c */
    public static y3 f271241c;

    /* renamed from: d */
    public static final HashMap f271242d;

    /* renamed from: e */
    public static final j f271243e;

    /* renamed from: f */
    public static final g f271244f;

    /* renamed from: g */
    public static final g f271245g;

    static {
        e eVar = new e();
        f271239a = eVar;
        f271242d = new HashMap();
        f271243e = new i(20);
        f271244f = h.a(c.f271237d);
        f271245g = h.a(d.f271238d);
        if (eVar.c()) {
            try {
                boolean zA = j1.a();
                if (zA && f271240b == null) {
                    String str = w1.s() + "scan_crash_protect_mmkv";
                    f271240b = r4.H(str);
                    r4 r4VarH = r4.H(str);
                    o.f(r4VarH, "getMMKV(...)");
                    f271241c = new y3(r4VarH, eVar.d());
                }
                m2.j("MicroMsg.ScanFileCrashManager", "initMMKV %s, mmkv: %s", Boolean.valueOf(zA), f271240b);
            } catch (Exception e16) {
                m2.n("MicroMsg.ScanFileCrashManager", e16, "checkInitMMKV exception", new Object[0]);
            }
        }
        if (f271239a.c()) {
            r4 r4Var = f271240b;
            int i16 = r4Var != null ? r4Var.getInt("key_client_version", 0) : 0;
            int i17 = lf.f366626g;
            if (i16 != i17) {
                m2.s("MicroMsg.ScanFileCrashManager", "initCrashInfo clientVersion not the same, and clear crash info. last: %X, current: %X", Integer.valueOf(i16), Integer.valueOf(i17));
                y3 y3Var = f271241c;
                if (y3Var != null) {
                    y3Var.a();
                }
                f271243e.clear();
                r4 r4Var2 = f271240b;
                if (r4Var2 != null) {
                    r4Var2.putInt("key_client_version", i17);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final wq4.fi5 a(java.lang.String r4) {
        /*
            r0 = 0
            rj.j r1 = in3.e.f271243e     // Catch: java.lang.Throwable -> L4d
            on0.f r1 = (on0.f) r1     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r1 = r1.i(r4)     // Catch: java.lang.Throwable -> L4d
            wq4.fi5 r1 = (wq4.fi5) r1     // Catch: java.lang.Throwable -> L4d
            if (r1 != 0) goto L4c
            com.tencent.mm.sdk.platformtools.y3 r1 = in3.e.f271241c     // Catch: java.lang.Throwable -> L4d
            if (r1 == 0) goto L4d
            java.lang.Object r1 = r1.i()     // Catch: java.lang.Throwable -> L4d
            com.tencent.mm.sdk.platformtools.r4 r1 = (com.tencent.mm.sdk.platformtools.r4) r1     // Catch: java.lang.Throwable -> L4d
            if (r1 == 0) goto L4d
            boolean r2 = r1.f(r4)     // Catch: java.lang.Throwable -> L4d
            if (r2 == 0) goto L49
            byte[] r4 = r1.j(r4)     // Catch: java.lang.Throwable -> L4d
            if (r4 == 0) goto L49
            int r1 = r4.length     // Catch: java.lang.Throwable -> L4d
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L2c
            r1 = r2
            goto L2d
        L2c:
            r1 = r3
        L2d:
            r1 = r1 ^ r2
            if (r1 == 0) goto L49
            java.lang.Class<wq4.fi5> r1 = wq4.fi5.class
            java.lang.Object r1 = r1.newInstance()     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L4d
            r2 = r1
            com.tencent.mm.protobuf.f r2 = (com.tencent.mm.protobuf.f) r2     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L4d
            r2.parseFrom(r4)     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L4d
            com.tencent.mm.protobuf.f r1 = (com.tencent.mm.protobuf.f) r1     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L4d
            goto L4a
        L3f:
            r4 = move-exception
            java.lang.String r1 = "MultiProcessMMKV.decodeProtoBuffer"
            java.lang.String r2 = "decode ProtoBuffer"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L4d
            com.tencent.mm.sdk.platformtools.m2.n(r1, r4, r2, r3)     // Catch: java.lang.Throwable -> L4d
        L49:
            r1 = r0
        L4a:
            wq4.fi5 r1 = (wq4.fi5) r1     // Catch: java.lang.Throwable -> L4d
        L4c:
            r0 = r1
        L4d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: in3.e.a(java.lang.String):wq4.fi5");
    }

    public static final String b(w80.a aVar, String str) {
        return "key_crash_info-" + aVar.f389717d + '-' + str;
    }

    public static final void e(String str, fi5 fi5Var) {
        r4 r4Var;
        y3 y3Var = f271241c;
        if (y3Var != null && (r4Var = (r4) y3Var.i()) != null) {
            r4Var.D(str, fi5Var.toByteArray());
        }
        ((f) f271243e).put(str, fi5Var);
    }

    public final boolean c() {
        return ((Boolean) f271244f.getValue()).booleanValue();
    }

    public final long d() {
        return ((Number) f271245g.getValue()).longValue();
    }
}
