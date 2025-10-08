package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class df0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f106378d;

    /* renamed from: e */
    public final /* synthetic */ ef0 f106379e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df0(ViewGroup viewGroup, ef0 ef0Var) {
        super(0);
        this.f106378d = viewGroup;
        this.f106379e = ef0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f106378d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.plugin.finder.live.widget.mw mwVar = new com.tencent.mm.plugin.finder.live.widget.mw(context);
        ef0 plugin = this.f106379e;
        mwVar.f112544h = new cf0(plugin);
        kotlin.jvm.internal.o.g(plugin, "plugin");
        mwVar.f112545i = plugin;
        return mwVar;
    }
}
