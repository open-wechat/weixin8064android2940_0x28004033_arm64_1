package com.tencent.mm.ui;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

/* loaded from: classes12.dex */
public class rb extends y9 implements ew4.d {

    /* renamed from: x0, reason: collision with root package name */
    public MMFragment f196433x0 = null;

    /* renamed from: y0, reason: collision with root package name */
    public androidx.appcompat.app.b f196434y0;

    /* renamed from: z0, reason: collision with root package name */
    public ew4.e f196435z0;

    @Override // com.tencent.mm.ui.y9
    public ot4.b B() {
        MMFragment mMFragment = this.f196433x0;
        if (mMFragment != null) {
            return mMFragment.getIdentityString();
        }
        return null;
    }

    @Override // com.tencent.mm.ui.y9
    public int C() {
        MMFragment mMFragment = this.f196433x0;
        if (mMFragment != null) {
            return mMFragment.getLayoutId();
        }
        return -1;
    }

    @Override // com.tencent.mm.ui.y9
    public View D() {
        MMFragment mMFragment = this.f196433x0;
        if (mMFragment != null) {
            return mMFragment.getLayoutView();
        }
        return null;
    }

    @Override // com.tencent.mm.ui.y9
    public androidx.appcompat.app.b G() {
        if (this.f196434y0 == null) {
            this.f196434y0 = y45.g0.N(this.f196435z0.e());
        }
        return this.f196434y0;
    }

    @Override // com.tencent.mm.ui.y9
    public void N0() {
        ew4.e eVar = this.f196435z0;
        if (eVar.f224414o) {
            return;
        }
        eVar.f224414o = true;
        ((ew4.c) eVar.f224415p).run();
    }

    @Override // com.tencent.mm.ui.y9
    public boolean T() {
        return true;
    }

    @Override // com.tencent.mm.ui.y9
    public boolean V() {
        MMFragment mMFragment = this.f196433x0;
        if (mMFragment != null) {
            return mMFragment.isActionbarMenuUseOriginalSys();
        }
        return false;
    }

    @Override // com.tencent.mm.ui.y9
    public boolean W() {
        return true;
    }

    @Override // ew4.d
    public void a(l0.r rVar, boolean z16) {
    }

    @Override // ew4.d
    public boolean b(l0.r rVar, MenuItem menuItem) {
        return k0(menuItem);
    }

    @Override // com.tencent.mm.ui.y9
    public void g0() {
        MMFragment mMFragment = this.f196433x0;
        if (mMFragment != null) {
            mMFragment.onCreateBeforeSetContentView();
        }
    }

    @Override // com.tencent.mm.ui.y9
    public void j0() {
        MMFragment mMFragment = this.f196433x0;
        if (mMFragment != null) {
            mMFragment.onKeyboardStateChanged();
        }
    }

    @Override // com.tencent.mm.ui.y9
    public void m(View view) {
        MMFragment mMFragment = this.f196433x0;
        if (mMFragment != null) {
            mMFragment.dealContentView(view);
        }
    }

    @Override // ew4.d
    public boolean onCreatePanelMenu(int i16, Menu menu) {
        this.f196433x0.onCreateOptionsMenu(menu, this.f196435z0.f());
        return true;
    }

    @Override // ew4.d
    public boolean onPreparePanel(int i16, View view, Menu menu) {
        MMFragment mMFragment = this.f196433x0;
        if (mMFragment == null) {
            return true;
        }
        mMFragment.onPrepareOptionsMenu(menu);
        return true;
    }

    @Override // com.tencent.mm.ui.y9
    public boolean s() {
        return false;
    }

    @Override // com.tencent.mm.ui.y9
    public String v() {
        return this.f196433x0.getClass().getName();
    }

    @Override // com.tencent.mm.ui.y9
    public int y() {
        MMFragment mMFragment = this.f196433x0;
        if (mMFragment != null) {
            return mMFragment.getCustomBounceId();
        }
        return -1;
    }
}
