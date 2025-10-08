package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class d10 implements tw4.r4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m10 f126055a;

    public d10(m10 m10Var) {
        this.f126055a = m10Var;
    }

    @Override // tw4.r4
    public final void a(View view, int i16, MenuItem menuItem) {
        m10 m10Var = this.f126055a;
        BaseFinderFeed baseFinderFeed = m10Var.f127065e;
        if (baseFinderFeed != null) {
            com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
            Activity context = m10Var.getContext();
            kotlin.jvm.internal.o.d(view);
            kotlin.jvm.internal.o.d(menuItem);
            v4Var.U(context, view, i16, menuItem, baseFinderFeed);
        }
    }
}
