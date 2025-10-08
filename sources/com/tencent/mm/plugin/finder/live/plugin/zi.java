package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class zi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f109299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rk f109300e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi(ViewGroup viewGroup, rk rkVar) {
        super(0);
        this.f109299d = viewGroup;
        this.f109300e = rkVar;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f109299d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new k82.q(context, viewGroup, this.f109300e.f108148z1);
    }
}
