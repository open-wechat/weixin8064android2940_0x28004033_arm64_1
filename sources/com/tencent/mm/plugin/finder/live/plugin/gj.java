package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class gj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rk f106764e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj(ViewGroup viewGroup, rk rkVar) {
        super(0);
        this.f106763d = viewGroup;
        this.f106764e = rkVar;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f106763d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new k82.e1(context, viewGroup, new fj(this.f106764e), null);
    }
}
