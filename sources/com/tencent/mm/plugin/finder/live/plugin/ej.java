package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class ej extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106532d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rk f106533e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(ViewGroup viewGroup, rk rkVar) {
        super(0);
        this.f106532d = viewGroup;
        this.f106533e = rkVar;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f106532d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rk rkVar = this.f106533e;
        return new k82.e1(context, viewGroup, new cj(rkVar), new dj(rkVar));
    }
}
