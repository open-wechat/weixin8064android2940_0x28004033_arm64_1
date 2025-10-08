package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import gj4.y2;

/* loaded from: classes.dex */
public final class f0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176053d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f176054e;

    public f0(gj4.j jVar, y2 y2Var) {
        this.f176053d = jVar;
        this.f176054e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        boolean z16 = ((IPCBoolean) obj).f64400d;
        y2 y2Var = this.f176054e;
        gj4.j jVar = this.f176053d;
        if (z16) {
            jVar.f247399d.c(y2Var.f247558c, "gamelifeManager:ok deleteConversation", null);
        } else {
            jVar.f247399d.c(y2Var.f247558c, "gamelifeManager:fail deleteConversation", null);
        }
    }
}
