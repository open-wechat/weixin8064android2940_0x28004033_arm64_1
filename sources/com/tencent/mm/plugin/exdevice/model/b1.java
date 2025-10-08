package com.tencent.mm.plugin.exdevice.model;

/* loaded from: classes10.dex */
public class b1 extends yv1.i0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f93306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f93307e;

    public b1(d1 d1Var, c1 c1Var) {
        this.f93307e = d1Var;
        this.f93306d = c1Var;
    }

    @Override // yv1.j0
    public void u6(long j16, int i16, int i17, int i18, long j17) {
        int i19 = d1.f93326g;
        yv1.v vVarE = this.f93307e.f93328e.e(j16);
        if (vVarE != null) {
            vVarE.f439990e = i17;
            vVarE.f439992g = j17;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("com.tencent.mm.plugin.exdevice.model.d1", "get connect state faild : %d", Long.valueOf(j16));
        }
        ((i0) this.f93306d).a(j16, i16, i17, i18, j17);
    }
}
