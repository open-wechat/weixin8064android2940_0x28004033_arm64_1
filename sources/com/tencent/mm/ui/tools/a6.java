package com.tencent.mm.ui.tools;

/* loaded from: classes10.dex */
public class a6 implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiStageCitySelectUI f197024a;

    public a6(MultiStageCitySelectUI multiStageCitySelectUI) {
        this.f197024a = multiStageCitySelectUI;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        yt4.h0 h0Var = yt4.h0.LOCAION;
        MultiStageCitySelectUI multiStageCitySelectUI = this.f197024a;
        if (zBooleanValue) {
            multiStageCitySelectUI.onBusinessPermissionGranted(h0Var.f439632d);
        } else {
            multiStageCitySelectUI.onBusinessPermissionDenied(h0Var.f439632d);
        }
    }
}
