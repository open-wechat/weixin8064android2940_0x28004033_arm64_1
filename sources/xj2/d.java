package xj2;

import wq4.ay1;
import wq4.g21;
import wq4.jp1;
import wq4.uz1;

/* loaded from: classes3.dex */
public final class d implements ak2.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f424114a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f424115b;

    public d(k1 k1Var, h hVar) {
        this.f424114a = k1Var;
        this.f424115b = hVar;
    }

    public void a(g21 g21Var) {
        jp1 jp1Var;
        jp1 jp1Var2;
        uz1 uz1Var;
        oh5.f0 f0Var = null;
        byte b16 = 0;
        if (g21Var != null) {
            k1 k1Var = this.f424114a;
            b0 b0Var = (b0) k1Var.e(b0.class);
            if (b0Var != null) {
                r62.c cVar = new r62.c();
                cVar.f342817a = cVar.f342817a;
                cVar.f342818b = cVar.f342818b;
                cVar.f342819c = new r62.b(g21Var, 0, 2, b16 == true ? 1 : 0);
                zd2.x0 x0Var = (zd2.x0) k1Var.e(zd2.x0.class);
                cVar.f342820d = x0Var != null ? x0Var.f444324x : null;
                b0Var.C3(cVar);
            }
            String str = this.f424115b.f424137b;
            StringBuilder sb6 = new StringBuilder("handleMsg,cur liveId:");
            dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
            sb6.append(jVar != null ? Long.valueOf(jVar.B3()) : null);
            sb6.append(",uv:");
            zd2.x0 x0Var2 = (zd2.x0) k1Var.e(zd2.x0.class);
            sb6.append((x0Var2 == null || (jp1Var2 = x0Var2.f444317q) == null || (uz1Var = (uz1) jp1Var2.getCustom(44)) == null) ? null : Long.valueOf(uz1Var.getLong(1)));
            sb6.append(",liveCharge:");
            qd2.a aVar = qd2.a.f335566a;
            zd2.x0 x0Var3 = (zd2.x0) k1Var.e(zd2.x0.class);
            sb6.append(aVar.l((x0Var3 == null || (jp1Var = x0Var3.f444317q) == null) ? null : (ay1) jp1Var.getCustom(28)));
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            xi0.h.f423953a.a();
        }
    }
}
