package com.tencent.mm.plugin.nearlife.ui;

import yt4.h0;
import yt4.l0;

/* loaded from: classes10.dex */
public class h implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseLifeUI f143496a;

    public h(BaseLifeUI baseLifeUI) {
        this.f143496a = baseLifeUI;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        h0 h0Var = h0.LOCAION;
        BaseLifeUI baseLifeUI = this.f143496a;
        if (zBooleanValue) {
            baseLifeUI.onBusinessPermissionGranted(h0Var.f439632d);
        } else {
            baseLifeUI.onBusinessPermissionDenied(h0Var.f439632d);
        }
    }
}
