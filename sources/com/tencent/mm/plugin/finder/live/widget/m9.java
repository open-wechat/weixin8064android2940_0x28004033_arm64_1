package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes9.dex */
public final class m9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p9 f112492d;

    public m9(p9 p9Var) {
        this.f112492d = p9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p9 p9Var = this.f112492d;
        p9Var.f112804n = p9Var.f112795e.getMeasuredWidth() - p9Var.f112794d.getMeasuredWidth();
        vi0.i0 i0Var = p9Var.f112801k;
        if (i0Var != null) {
            qb2.nc ncVar = qb2.nc.f334681a;
            vi0.i0 i0Var2 = (vi0.i0) qb2.nc.f334712x.get(i0Var.f382021a);
            p9.c(p9Var, i0Var2 != null ? i0Var2.f382024d : 0);
            p9Var.f();
        }
    }
}
