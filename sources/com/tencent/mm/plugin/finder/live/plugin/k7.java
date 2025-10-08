package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class k7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107133d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q7 f107134e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(ViewGroup viewGroup, q7 q7Var) {
        super(0);
        this.f107133d = viewGroup;
        this.f107134e = q7Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f107133d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new ba2.w(context, this.f107134e);
    }
}
