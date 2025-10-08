package com.tencent.mm.plugin.appbrand.ui.recents;

import android.content.Context;
import android.graphics.PointF;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes8.dex */
public final class b2 extends androidx.recyclerview.widget.l1 {

    /* renamed from: n, reason: collision with root package name */
    public final LinearLayoutManager f84810n;

    /* renamed from: o, reason: collision with root package name */
    public final int f84811o;

    /* renamed from: p, reason: collision with root package name */
    public final int f84812p;

    public b2(Context context, LinearLayoutManager linearLayoutManager) {
        super(context);
        this.f84810n = linearLayoutManager;
        this.f84811o = 3000;
        this.f84812p = Math.round(context.getResources().getDisplayMetrics().heightPixels * 0.75f);
    }

    @Override // androidx.recyclerview.widget.d3
    public PointF a(int i16) {
        return this.f84810n.a(i16);
    }

    @Override // androidx.recyclerview.widget.l1
    public int l(int i16) {
        return super.l(Math.max(this.f84812p, Math.min(this.f84811o, i16)));
    }
}
