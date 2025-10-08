package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes.dex */
public final class w2 implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ z2 f111011a;

    /* renamed from: b */
    public final /* synthetic */ l2 f111012b;

    /* renamed from: c */
    public final /* synthetic */ x2 f111013c;

    public w2(z2 z2Var, l2 l2Var, x2 x2Var) {
        this.f111011a = z2Var;
        this.f111012b = l2Var;
        this.f111013c = x2Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        z2 z2Var = this.f111011a;
        z2Var.f111093p = true;
        this.f111012b.f110759d = z16;
        if (z2Var.f111088h) {
            kotlinx.coroutines.l.d(z2Var.f111092o, null, null, new v2(z2Var, null), 3, null);
        }
        this.f111013c.notifyDataSetChanged();
    }
}
