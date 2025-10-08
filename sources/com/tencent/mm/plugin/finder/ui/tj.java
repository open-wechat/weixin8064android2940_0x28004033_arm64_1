package com.tencent.mm.plugin.finder.ui;

import android.view.View;

/* loaded from: classes9.dex */
public final class tj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFinderUI f122127d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f122128e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj(MMFinderUI mMFinderUI, boolean z16) {
        super(0);
        this.f122127d = mMFinderUI;
        this.f122128e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        MMFinderUI mMFinderUI = this.f122127d;
        if (mMFinderUI.isFragmentMode() || this.f122128e) {
            fk2.g0 g0Var = fk2.g0.f230330a;
            int i16 = MMFinderUI.f121153p;
            View contentView = mMFinderUI.getContentView();
            kotlin.jvm.internal.o.f(contentView, "access$getContentView(...)");
            g0Var.g(contentView, mMFinderUI);
        } else {
            fk2.g0 g0Var2 = fk2.g0.f230330a;
            View decorView = mMFinderUI.getWindow().getDecorView();
            kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
            g0Var2.g(decorView, mMFinderUI);
        }
        return oh5.f0.f319900a;
    }
}
