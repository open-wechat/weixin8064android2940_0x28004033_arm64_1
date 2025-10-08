package h54;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.tmassistantsdk.downloadservice.Downloads;
import com.tencent.wechat.aff.status.StatusStorageManager;
import r44.u;
import rg0.j1;
import xu4.a0;

/* loaded from: classes10.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f259209a;

    /* renamed from: b, reason: collision with root package name */
    public static final j54.g f259210b;

    /* renamed from: c, reason: collision with root package name */
    public static final j54.d f259211c;

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f259212d;

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f259213e;

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f259214f;

    static {
        o oVar = new o();
        f259209a = oVar;
        f259212d = oh5.h.a(k.f259205d);
        f259213e = oh5.h.a(n.f259208d);
        f259214f = oh5.h.a(m.f259207d);
        u uVar = u.f342021a;
        uVar.getClass();
        boolean z16 = u.f342023c;
        if (z16) {
            m2.o("MicroMsg.TextStatus.StatusDBWrapper", "[initAffStatusDB] ready on " + Thread.currentThread().getName(), new Object[0]);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((s01.f) ((y20.i) n0.c(y20.i.class))).aa();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            m2.j("MicroMsg.TextStatus.StatusDBWrapper", "[initAffStatusDB] initIlinkTimeCost=" + jCurrentTimeMillis2, null);
            f64.o.f226133a.l(4096L, (122 & 2) != 0 ? null : null, (122 & 4) != 0 ? null : null, (122 & 8) != 0 ? null : null, (122 & 16) != 0 ? null : Long.valueOf(jCurrentTimeMillis2), (122 & 32) != 0 ? null : null, (122 & 64) != 0 ? null : null);
            int i16 = z.f182623h;
            String strH = j1.u().h();
            String strK = j1.b().k();
            StatusStorageManager.getInstance().init(strH, strK, i16, false, strH + "status/media/");
            long jCurrentTimeMillis3 = System.currentTimeMillis() - Downloads.MAX_RETYR_AFTER;
            m2.j("MicroMsg.TextStatus.StatusDBWrapper", "clean timeStamp: " + jCurrentTimeMillis3, null);
            StatusStorageManager.getInstance().cleanExpireDBAsync(jCurrentTimeMillis3, false, false, l.f259206a);
            StatusStorageManager.getInstance().constructStatusInfoCache();
            m2.j("MicroMsg.TextStatus.StatusDBWrapper", "[initAffStatusDB] finish, myUserName=" + strK + ", clientVersion = " + i16 + ", rootPath = " + strH + ", isDebug = false", null);
        }
        uVar.getClass();
        if (u.f342024d) {
            j54.g gVarB = oVar.b(null);
            f259210b = gVarB;
            f259211c = oVar.a(gVarB);
        } else {
            j54.d dVarA = oVar.a(null);
            f259211c = dVarA;
            uVar.getClass();
            f259210b = z16 ? oVar.b(dVarA) : oVar.b(null);
        }
        m2.o("MicroMsg.TextStatus.StatusDBWrapper", "init, thread=" + Thread.currentThread().getName(), new Object[0]);
    }

    public final j54.d a(j54.a aVar) {
        StringBuilder sb6 = new StringBuilder("createAffInfoStorage: fallbackDB=");
        sb6.append(aVar != null ? Integer.valueOf(aVar.hashCode()) : null);
        m2.j("MicroMsg.TextStatus.StatusDBWrapper", sb6.toString(), null);
        return new j54.d(aVar);
    }

    public final j54.g b(j54.a aVar) {
        StringBuilder sb6 = new StringBuilder("createNativeInfoStorage: fallbackDB=");
        sb6.append(aVar != null ? Integer.valueOf(aVar.hashCode()) : null);
        m2.j("MicroMsg.TextStatus.StatusDBWrapper", sb6.toString(), null);
        return new j54.g(c(), aVar);
    }

    public final a0 c() {
        return (a0) f259212d.getValue();
    }

    public final j54.a d(boolean z16) {
        return z16 ? f259211c : f259210b;
    }
}
