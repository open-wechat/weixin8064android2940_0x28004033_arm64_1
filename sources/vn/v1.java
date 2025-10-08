package vn;

import com.tencent.mm.autogen.events.DeviceInfoUpdateEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public abstract class v1 {

    /* renamed from: a */
    public static final u f384933a = new u();

    /* renamed from: b */
    public static final e f384934b = new e();

    /* renamed from: c */
    public static final c f384935c = new c();

    /* renamed from: d */
    public static final o1 f384936d = new o1();

    /* renamed from: e */
    public static final x1 f384937e = new x1();

    /* renamed from: f */
    public static final z0 f384938f = new z0();

    /* renamed from: g */
    public static final h1 f384939g = new h1();

    /* renamed from: h */
    public static final u1 f384940h = new u1();

    /* renamed from: i */
    public static final g1 f384941i = new g1();

    /* renamed from: j */
    public static final g1 f384942j = new g1();

    /* renamed from: k */
    public static final b f384943k = new b();

    /* renamed from: l */
    public static int f384944l = -1;

    /* renamed from: m */
    public static final o f384945m = new o();

    public static void a(String str) {
        m2.j("MicroMsg.SrvDeviceInfo", "update deviceInfo %s", str);
        if (str == null || str.length() <= 0 || str.hashCode() == f384944l) {
            return;
        }
        f384944l = str.hashCode();
        u uVar = f384933a;
        uVar.f384915a = false;
        uVar.f384916b = 0;
        uVar.f384917c = 0;
        e eVar = f384934b;
        eVar.a();
        c cVar = f384935c;
        cVar.f();
        o oVar = f384945m;
        oVar.b();
        o1 o1Var = f384936d;
        o1Var.f384882a = 0;
        x1 x1Var = f384937e;
        x1Var.f384978a = false;
        z0 z0Var = f384938f;
        z0Var.f384979a = 0;
        z0Var.f384980b = 0;
        h1 h1Var = f384939g;
        h1Var.f384829a = null;
        u1 u1Var = f384940h;
        u1Var.f384922a = false;
        u1Var.f384923b = 0;
        g1 g1Var = f384941i;
        g1Var.a();
        g1 g1Var2 = f384942j;
        g1Var2.a();
        b bVar = f384943k;
        bVar.f384698a = false;
        bVar.f384699b = "";
        if (new y0().a(str, uVar, eVar, cVar, oVar, o1Var, x1Var, z0Var, h1Var, u1Var, g1Var, bVar, g1Var2)) {
            m2.j("MicroMsg.SrvDeviceInfo", "steve: mCameraInfo.mSupportVoipBeauty = " + eVar.I + ", mVoipBeautyWhiteCfg=" + eVar.f384767J, null);
            new DeviceInfoUpdateEvent().e();
        }
    }
}
