package com.tencent.mm.plugin.finder.activity.poi.ui;

/* loaded from: classes10.dex */
public final class j0 implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderPoiNormalLbsListUI f96166a;

    public j0(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI) {
        this.f96166a = finderPoiNormalLbsListUI;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        yt4.h0 h0Var = yt4.h0.LOCAION;
        FinderPoiNormalLbsListUI finderPoiNormalLbsListUI = this.f96166a;
        if (zBooleanValue) {
            finderPoiNormalLbsListUI.onBusinessPermissionGranted(h0Var.f439632d);
        } else {
            finderPoiNormalLbsListUI.onBusinessPermissionDenied(h0Var.f439632d);
        }
    }
}
