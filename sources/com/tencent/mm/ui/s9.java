package com.tencent.mm.ui;

import android.view.View;

/* loaded from: classes12.dex */
public class s9 extends y9 {

    /* renamed from: x0, reason: collision with root package name */
    public final /* synthetic */ MMActivity f196588x0;

    public s9(MMActivity mMActivity) {
        this.f196588x0 = mMActivity;
    }

    @Override // com.tencent.mm.ui.y9
    public ot4.b B() {
        return this.f196588x0.getIdentString();
    }

    @Override // com.tencent.mm.ui.y9
    public int C() {
        MMActivity mMActivity = this.f196588x0;
        int layoutId = mMActivity.getLayoutId();
        return layoutId == 0 ? mMActivity.getLayoutUIC().getLayoutId() : layoutId;
    }

    @Override // com.tencent.mm.ui.y9
    public View D() {
        return this.f196588x0.getLayoutView();
    }

    @Override // com.tencent.mm.ui.y9
    public boolean U() {
        return this.f196588x0.isActionbarCenterLayoutMode();
    }

    @Override // com.tencent.mm.ui.y9
    public boolean V() {
        return this.f196588x0.isActionbarMenuUseOriginalSys();
    }

    @Override // com.tencent.mm.ui.y9
    public boolean W() {
        return false;
    }

    @Override // com.tencent.mm.ui.y9
    public boolean Z() {
        return this.f196588x0.isLayoutInDecorView();
    }

    @Override // com.tencent.mm.ui.y9
    public boolean c0() {
        return this.f196588x0.needResetStatusBarColorOnActivityCreate();
    }

    @Override // com.tencent.mm.ui.y9
    public boolean d0() {
        return this.f196588x0.needShowIdcError();
    }

    @Override // com.tencent.mm.ui.y9
    public boolean e0() {
        return this.f196588x0.noActionBar();
    }

    @Override // com.tencent.mm.ui.y9
    public void g0() {
        this.f196588x0.onCreateBeforeSetContentView();
    }

    @Override // com.tencent.mm.ui.y9
    public void j0() {
        this.f196588x0.onKeyboardStateChanged();
    }

    @Override // com.tencent.mm.ui.y9
    public void m(View view) {
        this.f196588x0.dealContentView(view);
    }

    @Override // com.tencent.mm.ui.y9
    public View n0() {
        return this.f196588x0.provideCustomActivityContentView();
    }

    @Override // com.tencent.mm.ui.y9
    public boolean s() {
        return this.f196588x0.fromFullScreenActivity();
    }

    @Override // com.tencent.mm.ui.y9
    public String v() {
        return this.f196588x0.getClass().getName();
    }

    @Override // com.tencent.mm.ui.y9
    public int y() {
        return this.f196588x0.getCustomBounceId();
    }
}
