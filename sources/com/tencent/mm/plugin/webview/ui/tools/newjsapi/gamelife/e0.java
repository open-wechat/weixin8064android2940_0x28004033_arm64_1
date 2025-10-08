package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import gj4.y2;

/* loaded from: classes6.dex */
public final class e0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f176049e;

    public e0(gj4.j jVar, y2 y2Var) {
        this.f176048d = jVar;
        this.f176049e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        GamelifeGeneralReturnParam gamelifeGeneralReturnParam = (GamelifeGeneralReturnParam) obj;
        boolean z16 = gamelifeGeneralReturnParam.f176017d;
        y2 y2Var = this.f176049e;
        gj4.j jVar = this.f176048d;
        String str = gamelifeGeneralReturnParam.f176018e;
        if (z16) {
            jVar.f247399d.c(y2Var.f247558c, "gamelifeManager:ok addConversation" + str, null);
            return;
        }
        jVar.f247399d.c(y2Var.f247558c, "gamelifeManager:fail addConversation" + str, null);
    }
}
