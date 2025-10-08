package com.tencent.mm.plugin.finder.playlist;

import wq4.ss0;
import wq4.us0;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPlayListDrawer f115418d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(FinderPlayListDrawer finderPlayListDrawer) {
        super(0);
        this.f115418d = finderPlayListDrawer;
    }

    @Override // di5.a
    public Object invoke() {
        ss0 ss0Var;
        us0 us0Var;
        k kVar = FinderPlayListDrawer.G;
        FinderPlayListDrawer finderPlayListDrawer = this.f115418d;
        if (finderPlayListDrawer.x() && (ss0Var = finderPlayListDrawer.F.f115381a) != null && (us0Var = (us0) ss0Var.getCustom(23)) != null) {
            long j16 = us0Var.getLong(1);
            p0 p0Var = finderPlayListDrawer.C;
            if (p0Var != null) {
                p0Var.b(true);
            }
            t1 t1Var = finderPlayListDrawer.mPresenter;
            if (t1Var != null) {
                l lVar = new l(finderPlayListDrawer);
                if (t1Var.k()) {
                    t1Var.o(j16, lVar);
                } else {
                    t1Var.n(Long.valueOf(j16), lVar);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
