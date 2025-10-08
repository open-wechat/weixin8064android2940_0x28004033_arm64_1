package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes.dex */
public final class d7 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175936e;

    public d7(gj4.j jVar, gj4.y2 y2Var) {
        this.f175935d = jVar;
        this.f175936e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        boolean z16 = ((IPCBoolean) obj).f64400d;
        gj4.j jVar = this.f175935d;
        gj4.y2 y2Var = this.f175936e;
        if (z16) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
            return;
        }
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail open fail", null);
    }
}
