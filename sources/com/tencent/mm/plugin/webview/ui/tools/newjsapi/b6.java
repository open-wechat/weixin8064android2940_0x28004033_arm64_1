package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCInteger;

/* loaded from: classes.dex */
public final class b6 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175891d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175892e;

    public b6(gj4.j jVar, gj4.y2 y2Var) {
        this.f175891d = jVar;
        this.f175892e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCInteger iPCInteger = (IPCInteger) obj;
        int i16 = iPCInteger.f64404d;
        gj4.j jVar = this.f175891d;
        gj4.y2 y2Var = this.f175892e;
        if (i16 > 0) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", ph5.b1.d(new oh5.l("state", Integer.valueOf(iPCInteger.f64404d))));
            return;
        }
        if (i16 == -1000) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
            return;
        }
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + "pre check fail", null);
    }
}
