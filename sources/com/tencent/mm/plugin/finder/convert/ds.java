package com.tencent.mm.plugin.finder.convert;

import android.view.View;

/* loaded from: classes2.dex */
public final class ds extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97656a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f97657b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ fs f97658c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f97659d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.t4 f97660e;

    public ds(c75.s0 s0Var, String str, fs fsVar, String str2, sf2.t4 t4Var) {
        this.f97656a = s0Var;
        this.f97657b = str;
        this.f97658c = fsVar;
        this.f97659d = str2;
        this.f97660e = t4Var;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return this.f97660e.getFeedObject().getFinderObject().getId();
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).g(new cs(this.f97656a, this.f97657b, this.f97658c, this.f97659d));
        }
    }
}
