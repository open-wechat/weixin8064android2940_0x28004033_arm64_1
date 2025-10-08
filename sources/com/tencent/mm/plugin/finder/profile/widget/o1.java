package com.tencent.mm.plugin.finder.profile.widget;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes2.dex */
public final class o1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f117783d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f117784e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s1 f117785f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f117786g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f117787h;

    public o1(kotlin.jvm.internal.c0 c0Var, String str, s1 s1Var, boolean z16, boolean z17) {
        this.f117783d = c0Var;
        this.f117784e = str;
        this.f117785f = s1Var;
        this.f117786g = z16;
        this.f117787h = z17;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            s1.m(this.f117783d, this.f117784e, this.f117785f, this.f117786g, this.f117787h);
        }
    }
}
