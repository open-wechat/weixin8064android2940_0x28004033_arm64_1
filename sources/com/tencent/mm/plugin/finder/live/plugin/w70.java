package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;

/* loaded from: classes3.dex */
public final class w70 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f108817d;

    /* renamed from: e */
    public final /* synthetic */ y70 f108818e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w70(ViewGroup viewGroup, y70 y70Var) {
        super(0);
        this.f108817d = viewGroup;
        this.f108818e = y70Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f108817d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ViewGroup viewGroup = this.f108817d;
        y70 y70Var = this.f108818e;
        ViewGroup viewGroup2 = y70Var.f109103p;
        aj0.c cVar = y70Var.f109104q;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarR0 = y70Var.R0();
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = k0VarR0 instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) k0VarR0 : null;
        zk2.m3 m3Var = new zk2.m3(context, viewGroup, viewGroup2, cVar, finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.getReportObj() : null, this.f108818e);
        m3Var.setUserActionClick(new u70(y70Var));
        m3Var.setOnClickListener(new v70(y70Var));
        return m3Var;
    }
}
