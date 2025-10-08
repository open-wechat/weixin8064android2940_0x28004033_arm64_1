package m42;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import wq4.kk2;

/* loaded from: classes6.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    public static final h1 f302308a = new h1();

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f302309b;

    static {
        boolean z16;
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        f302309b = z17;
    }

    public final kk2 a(y2 key) {
        kotlin.jvm.internal.o.g(key, "key");
        kk2 kk2Var = new kk2();
        try {
            Object objM = rg0.j1.u().d().m(key, "");
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
            kk2Var.parseFrom(x8.h((String) objM));
            m2.j("FinderKaraInfoManager.Storage", key + " getTimeInfo exit=" + kk2Var.getInteger(2) + ",expose=" + kk2Var.getInteger(0) + ",reddot_click=" + kk2Var.getInteger(1), null);
        } catch (Exception e16) {
            m2.n("FinderKaraInfoManager.Storage", e16, "", new Object[0]);
        }
        return kk2Var;
    }

    public final void b(y2 key, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(key, "key");
        kk2 kk2Var = new kk2();
        kk2Var.set(0, Integer.valueOf(i17));
        kk2Var.set(1, Integer.valueOf(i18));
        kk2Var.set(2, Integer.valueOf(i16));
        rg0.j1.u().d().x(key, x8.l(kk2Var.toByteArray()));
        if (f302309b) {
            m2.j("FinderKaraInfoManager.Storage", "saveTimeInfo " + key + " lastExitTime=" + i16 + " lastRedDotExposeTime=" + i17 + " lastRedDotClickTime=" + i18 + ' ', null);
        }
    }
}
