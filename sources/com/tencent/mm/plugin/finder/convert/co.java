package com.tencent.mm.plugin.finder.convert;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: classes2.dex */
public final class co implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Cdo f97543e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.g f97544f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f97545g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f97546h;

    public co(c75.s0 s0Var, Cdo cdo, sf2.g gVar, String str, ViewGroup viewGroup) {
        this.f97542d = s0Var;
        this.f97543e = cdo;
        this.f97544f = gVar;
        this.f97545g = str;
        this.f97546h = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        StringBuilder sb6 = new StringBuilder("doPreDraw holder: ");
        c75.s0 s0Var = this.f97542d;
        sb6.append(s0Var.hashCode());
        com.tencent.mm.sdk.platformtools.m2.j("FinderMsgConvert", sb6.toString(), null);
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).findViewById(R.id.content).getViewTreeObserver().removeOnPreDrawListener(this);
        String timeText = this.f97545g;
        kotlin.jvm.internal.o.f(timeText, "$timeText");
        this.f97543e.w(s0Var, this.f97544f, timeText, this.f97546h);
        return false;
    }
}
