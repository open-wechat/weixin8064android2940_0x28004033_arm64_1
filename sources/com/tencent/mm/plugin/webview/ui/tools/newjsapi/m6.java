package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes.dex */
public final class m6 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176231d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176232e;

    public m6(gj4.j jVar, gj4.y2 y2Var) {
        this.f176231d = jVar;
        this.f176232e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCBoolean iPCBoolean = (IPCBoolean) obj;
        gj4.j jVar = this.f176231d;
        gj4.y2 y2Var = this.f176232e;
        try {
            if (iPCBoolean.f64400d) {
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
            } else {
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail open fail", null);
            }
        } catch (Exception unused) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail open fail", null);
        }
    }
}
