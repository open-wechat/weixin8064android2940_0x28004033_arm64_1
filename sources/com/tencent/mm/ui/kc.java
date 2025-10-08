package com.tencent.mm.ui;

import android.view.View;

/* loaded from: classes12.dex */
public class kc extends y9 {

    /* renamed from: x0, reason: collision with root package name */
    public final /* synthetic */ MMFragment f195871x0;

    public kc(MMFragment mMFragment) {
        this.f195871x0 = mMFragment;
    }

    @Override // com.tencent.mm.ui.y9
    public ot4.b B() {
        return this.f195871x0.getIdentityString();
    }

    @Override // com.tencent.mm.ui.y9
    public int C() {
        return this.f195871x0.getLayoutId();
    }

    @Override // com.tencent.mm.ui.y9
    public View D() {
        return this.f195871x0.getLayoutView();
    }

    @Override // com.tencent.mm.ui.y9
    public boolean V() {
        return this.f195871x0.isActionbarMenuUseOriginalSys();
    }

    @Override // com.tencent.mm.ui.y9
    public boolean W() {
        return true;
    }

    @Override // com.tencent.mm.ui.y9
    public boolean Z() {
        return this.f195871x0.isLayoutInDecorView();
    }

    @Override // com.tencent.mm.ui.y9
    public boolean e0() {
        return this.f195871x0.noActionBar();
    }

    @Override // com.tencent.mm.ui.y9
    public void g0() {
        this.f195871x0.onCreateBeforeSetContentView();
    }

    @Override // com.tencent.mm.ui.y9
    public void j0() {
        this.f195871x0.onKeyboardStateChanged();
    }

    @Override // com.tencent.mm.ui.y9
    public void m(View view) {
        this.f195871x0.dealContentView(view);
    }

    @Override // com.tencent.mm.ui.y9
    public boolean s() {
        return false;
    }

    @Override // com.tencent.mm.ui.y9
    public String v() {
        return this.f195871x0.getClass().getName();
    }

    @Override // com.tencent.mm.ui.y9
    public int y() {
        return this.f195871x0.getCustomBounceId();
    }
}
