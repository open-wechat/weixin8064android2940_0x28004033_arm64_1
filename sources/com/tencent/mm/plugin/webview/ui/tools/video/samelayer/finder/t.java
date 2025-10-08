package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import oh5.f0;

/* loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176810d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f176811e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(gj4.j jVar, y2 y2Var) {
        super(1);
        this.f176810d = jVar;
        this.f176811e = y2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IPCVoid it = (IPCVoid) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.WebViewVideoFinderActionHandler", "operateFinderVideo callback", null);
        gj4.g gVar = this.f176810d.f247399d;
        y2 y2Var = this.f176811e;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
        return f0.f319900a;
    }
}
