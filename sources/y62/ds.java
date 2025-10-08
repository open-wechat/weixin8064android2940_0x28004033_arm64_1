package y62;

import com.tencent.mm.plugin.finder.live.plugin.a80;

/* loaded from: classes3.dex */
public final class ds implements yr.a4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fs f430484a;

    public ds(fs fsVar) {
        this.f430484a = fsVar;
    }

    @Override // yr.a4
    public void a(String str, String str2) {
        a80 a80Var;
        fs fsVar = this.f430484a;
        if (!kotlin.jvm.internal.o.b(str, fsVar.f430667n)) {
            com.tencent.mm.sdk.platformtools.m2.j(fsVar.f430666m, "appId not match, appId:" + str + ", lastAppId:" + fsVar.f430667n, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(fsVar.f430666m, "onDataCallback value:" + str2, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return;
        }
        try {
            boolean zOptBoolean = new lf0.g(str2).optBoolean("ignoreNextShopShelfOrderHintBeforeReopen");
            com.tencent.mm.plugin.finder.live.view.kc kcVar = fsVar.f208501e;
            boolean z16 = (kcVar == null || (a80Var = (a80) kcVar.getPlugin(a80.class)) == null || a80Var.u0() != 0) ? false : true;
            if (zOptBoolean && z16) {
                ((zd2.c6) fsVar.business(zd2.c6.class)).M3(true);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n(fsVar.f430666m, th6, "weAppDataCallback value invalid", new Object[0]);
        }
    }
}
