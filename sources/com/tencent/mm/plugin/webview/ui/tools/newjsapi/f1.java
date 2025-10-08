package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.Map;

/* loaded from: classes.dex */
public final class f1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175962d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175963e;

    public f1(gj4.j jVar, gj4.y2 y2Var) {
        this.f175962d = jVar;
        this.f175963e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Map map = (Map) obj;
        gj4.j jVar = this.f175962d;
        gj4.y2 y2Var = this.f175963e;
        if (map != null) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
            return;
        }
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
    }
}
