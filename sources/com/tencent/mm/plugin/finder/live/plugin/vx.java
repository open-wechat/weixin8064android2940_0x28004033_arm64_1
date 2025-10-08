package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class vx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f108777d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fy f108778e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx(ViewGroup viewGroup, fy fyVar) {
        super(0);
        this.f108777d = viewGroup;
        this.f108778e = fyVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f108777d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new ic2.h(context, this.f108778e);
    }
}
