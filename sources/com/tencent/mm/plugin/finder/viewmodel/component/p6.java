package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.ViewTreeObserver;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class p6 implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderBulletUIC f127353a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f127354b;

    public p6(FinderBulletUIC finderBulletUIC, AppCompatActivity appCompatActivity) {
        this.f127353a = finderBulletUIC;
        this.f127354b = appCompatActivity;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public void onWindowFocusChanged(boolean z16) {
        if (z16) {
            this.f127353a.Y3();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderBulletUIC", "bulletBtnClick onWindowFocusChanged " + z16, null);
        }
        this.f127354b.getWindow().getDecorView().getViewTreeObserver().removeOnWindowFocusChangeListener(this);
    }
}
