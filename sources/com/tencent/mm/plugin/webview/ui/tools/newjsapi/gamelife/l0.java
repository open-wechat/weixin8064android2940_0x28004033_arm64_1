package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import gj4.y2;

/* loaded from: classes6.dex */
public final class l0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176065d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f176066e;

    public l0(gj4.j jVar, y2 y2Var) {
        this.f176065d = jVar;
        this.f176066e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        GamelifeGeneralReturnParam gamelifeGeneralReturnParam = (GamelifeGeneralReturnParam) obj;
        boolean z16 = gamelifeGeneralReturnParam.f176017d;
        y2 y2Var = this.f176066e;
        gj4.j jVar = this.f176065d;
        String str = gamelifeGeneralReturnParam.f176018e;
        if (z16) {
            jVar.f247399d.c(y2Var.f247558c, "gamelifeManager success" + str, null);
            return;
        }
        jVar.f247399d.c(y2Var.f247558c, "gamelifeManager fail" + str, null);
    }
}
