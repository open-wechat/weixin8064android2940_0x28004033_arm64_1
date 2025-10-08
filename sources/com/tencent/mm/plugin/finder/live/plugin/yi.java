package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class yi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f109147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rk f109148e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi(ViewGroup viewGroup, rk rkVar) {
        super(0);
        this.f109147d = viewGroup;
        this.f109148e = rkVar;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f109147d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new k82.j(context, viewGroup, new xi(this.f109148e));
    }
}
