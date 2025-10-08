package com.tencent.mm.plugin.finder.live.widget;

import android.view.MenuItem;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class s2 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f113103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z2 f113104e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f113105f;

    public s2(kotlin.jvm.internal.c0 c0Var, z2 z2Var, TextView textView) {
        this.f113103d = c0Var;
        this.f113104e = z2Var;
        this.f113105f = textView;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            u2.a(this.f113103d, this.f113104e, this.f113105f);
        }
    }
}
