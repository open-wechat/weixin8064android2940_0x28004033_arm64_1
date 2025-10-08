package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

import gj4.y2;
import java.util.Map;
import ph5.b1;

/* loaded from: classes9.dex */
public final class k0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f176064e;

    public k0(gj4.j jVar, y2 y2Var) {
        this.f176063d = jVar;
        this.f176064e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        GetGamelifeSessionIdData getGamelifeSessionIdData = (GetGamelifeSessionIdData) obj;
        boolean z16 = getGamelifeSessionIdData.f176027f;
        y2 y2Var = this.f176064e;
        gj4.j jVar = this.f176063d;
        String str = getGamelifeSessionIdData.f176026e;
        if (!z16) {
            jVar.f247399d.c(y2Var.f247558c, "gamelifeManager fail" + str, null);
            return;
        }
        Map mapD = b1.d(new oh5.l("sessionId", getGamelifeSessionIdData.f176025d));
        jVar.f247399d.c(y2Var.f247558c, "gamelifeManager success" + str, mapD);
    }
}
