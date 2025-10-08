package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class l7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107286d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q7 f107287e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(ViewGroup viewGroup, q7 q7Var) {
        super(0);
        this.f107286d = viewGroup;
        this.f107287e = q7Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f107286d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new ba2.c0(context, this.f107287e);
    }
}
