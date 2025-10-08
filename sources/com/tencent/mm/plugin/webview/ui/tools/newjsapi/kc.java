package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class kc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176186d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176187e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc(gj4.j jVar, gj4.y2 y2Var) {
        super(1);
        this.f176186d = jVar;
        this.f176187e = y2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        gj4.g gVar = this.f176186d.f247399d;
        gj4.y2 y2Var = this.f176187e;
        gVar.c(y2Var.f247558c, " " + y2Var.f247564i + ":ok", ph5.b1.d(new oh5.l("height", Integer.valueOf(iIntValue))));
        return oh5.f0.f319900a;
    }
}
