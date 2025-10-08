package com.tencent.mm.plugin.finder.profile.widget;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes3.dex */
public final class j3 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f117735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n3 f117736e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b4 f117737f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w2 f117738g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f117739h;

    public j3(kotlin.jvm.internal.c0 c0Var, n3 n3Var, b4 b4Var, w2 w2Var, int i16) {
        this.f117735d = c0Var;
        this.f117736e = n3Var;
        this.f117737f = b4Var;
        this.f117738g = w2Var;
        this.f117739h = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            n3.v(this.f117735d, this.f117736e, this.f117737f, this.f117738g, this.f117739h);
        }
    }
}
