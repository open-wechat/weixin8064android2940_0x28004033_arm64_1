package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class ge0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f106741d;

    /* renamed from: e */
    public final /* synthetic */ he0 f106742e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge0(ViewGroup viewGroup, he0 he0Var) {
        super(0);
        this.f106741d = viewGroup;
        this.f106742e = he0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f106741d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        he0 he0Var = this.f106742e;
        return new u82.g(context, he0Var.S0(), new ee0(he0Var), new fe0(he0Var));
    }
}
