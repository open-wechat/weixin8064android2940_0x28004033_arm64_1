package com.tencent.mm.plugin.finder.convert;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class el implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f97712d;

    /* renamed from: e */
    public final /* synthetic */ fl f97713e;

    /* renamed from: f */
    public final /* synthetic */ d52.b f97714f;

    /* renamed from: g */
    public final /* synthetic */ String f97715g;

    /* renamed from: h */
    public final /* synthetic */ ViewGroup f97716h;

    public el(c75.s0 s0Var, fl flVar, d52.b bVar, String str, ViewGroup viewGroup) {
        this.f97712d = s0Var;
        this.f97713e = flVar;
        this.f97714f = bVar;
        this.f97715g = str;
        this.f97716h = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        StringBuilder sb6 = new StringBuilder("doPreDraw holder: ");
        c75.s0 s0Var = this.f97712d;
        sb6.append(s0Var.hashCode());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMsgConvert", sb6.toString(), null);
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).findViewById(R.id.content).getViewTreeObserver().removeOnPreDrawListener(this);
        String timeText = this.f97715g;
        kotlin.jvm.internal.o.f(timeText, "$timeText");
        this.f97713e.q(s0Var, this.f97714f, timeText, this.f97716h);
        return false;
    }
}
