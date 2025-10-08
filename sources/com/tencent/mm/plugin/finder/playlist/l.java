package com.tencent.mm.plugin.finder.playlist;

/* loaded from: classes2.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPlayListDrawer f115435d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(FinderPlayListDrawer finderPlayListDrawer) {
        super(1);
        this.f115435d = finderPlayListDrawer;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FinderPlayListDrawer finderPlayListDrawer = this.f115435d;
        p0 p0Var = finderPlayListDrawer.C;
        if (p0Var != null) {
            p0Var.b(false);
        }
        if (zBooleanValue) {
            finderPlayListDrawer.x();
        } else {
            finderPlayListDrawer.y();
        }
        return oh5.f0.f319900a;
    }
}
