package com.tencent.mm.plugin.finder.activity.poi.ui;

/* loaded from: classes10.dex */
public final class t implements yt4.l0 {

    /* renamed from: a */
    public final /* synthetic */ FinderPoiLbsListUI f96189a;

    public t(FinderPoiLbsListUI finderPoiLbsListUI) {
        this.f96189a = finderPoiLbsListUI;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        yt4.h0 h0Var = yt4.h0.LOCAION;
        FinderPoiLbsListUI finderPoiLbsListUI = this.f96189a;
        if (zBooleanValue) {
            finderPoiLbsListUI.onBusinessPermissionGranted(h0Var.f439632d);
        } else {
            finderPoiLbsListUI.onBusinessPermissionDenied(h0Var.f439632d);
        }
    }
}
