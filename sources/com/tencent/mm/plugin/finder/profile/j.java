package com.tencent.mm.plugin.finder.profile;

import android.content.Context;
import android.view.View;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class j implements w65.d {

    /* renamed from: d, reason: collision with root package name */
    public Context f116468d;

    /* renamed from: e, reason: collision with root package name */
    public FinderProfilePoiDrawer f116469e;

    /* renamed from: f, reason: collision with root package name */
    public View f116470f;

    /* renamed from: g, reason: collision with root package name */
    public RefreshLoadMoreLayout f116471g;

    @Override // w65.d
    public void a(float f16) {
    }

    @Override // w65.d
    public void b() {
        g().t(this);
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
    }

    public final FinderProfilePoiDrawer g() {
        FinderProfilePoiDrawer finderProfilePoiDrawer = this.f116469e;
        if (finderProfilePoiDrawer != null) {
            return finderProfilePoiDrawer;
        }
        kotlin.jvm.internal.o.o("drawer");
        throw null;
    }
}
