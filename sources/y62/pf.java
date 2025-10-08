package y62;

import wq4.ny2;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class pf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ag f431480d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f431481e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf(ag agVar, String str) {
        super(0);
        this.f431480d = agVar;
        this.f431481e = str;
    }

    @Override // di5.a
    public Object invoke() {
        zw2 zw2Var;
        ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.d1 d1VarYa = qd3.p.ya();
        ag agVar = this.f431480d;
        ny2 ny2VarQ3 = agVar.Q3();
        d1VarYa.d((ny2VarQ3 == null || (zw2Var = (zw2) ny2VarQ3.getCustom(1)) == null) ? null : zw2Var.getString(0));
        ah0.v.V(new of(agVar, this.f431481e));
        return oh5.f0.f319900a;
    }
}
