package com.tencent.mm.plugin.appbrand.ui;

import android.content.res.Resources;
import android.view.animation.Animation;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class r8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f84758d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f84759e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Animation.AnimationListener f84760f;

    public r8(AppBrandRuntime appBrandRuntime, int i16, Animation.AnimationListener animationListener) {
        this.f84758d = appBrandRuntime;
        this.f84759e = i16;
        this.f84760f = animationListener;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        t8.a(this.f84758d, this.f84759e, this.f84760f);
    }
}
