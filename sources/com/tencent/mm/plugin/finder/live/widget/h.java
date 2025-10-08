package com.tencent.mm.plugin.finder.live.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f111943d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(d0 d0Var) {
        super(0);
        this.f111943d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        d0 d0Var = this.f111943d;
        View viewR = d0Var.r(d0Var.f111499g);
        return viewR == null ? LayoutInflater.from(d0Var.f111497e).inflate(d0Var.n(), (ViewGroup) null, false) : viewR;
    }
}
