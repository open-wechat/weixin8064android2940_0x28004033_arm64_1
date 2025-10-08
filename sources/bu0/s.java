package bu0;

import tq4.lf;

/* loaded from: classes7.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    public final rj.t f17932a = new rj.t(64);

    /* renamed from: b, reason: collision with root package name */
    public final boolean f17933b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f17934c;

    public s(x xVar, r rVar) {
        this.f17934c = xVar;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean z16 = true;
        if (!lf.f366630k && !qy1.d.g().l("clicfg_enable_bizinfo_cache", false, true, true)) {
            z16 = false;
        }
        this.f17933b = z16;
        if (z16) {
            xVar.add(new ht4.o0() { // from class: bu0.s$$a
                @Override // ht4.o0
                public final void onNotifyChange(String str2, ht4.u0 u0Var) {
                    s sVar = this.f17935d;
                    sVar.getClass();
                    Object obj = u0Var.f264845d;
                    if ((obj instanceof vj.o) && u0Var.f264844c == sVar.f17934c) {
                        vj.o oVar = (vj.o) obj;
                        int i16 = u0Var.f264843b;
                        if (i16 == 3 || i16 == 4) {
                            sVar.f17932a.b(oVar.field_username, oVar);
                            return;
                        }
                        if (i16 != 5) {
                            return;
                        }
                        rj.t tVar = sVar.f17932a;
                        String str3 = oVar.field_username;
                        synchronized (tVar) {
                            rj.s sVar2 = (rj.s) tVar.f346449c.remove(str3);
                            if (sVar2 == null) {
                                return;
                            }
                            int i17 = sVar2.f346446g;
                            int i18 = tVar.f346450d - 1;
                            tVar.f346450d = i18;
                            tVar.d(i17, i18);
                            tVar.c(sVar2.f346446g);
                        }
                    }
                }
            });
        }
    }
}
