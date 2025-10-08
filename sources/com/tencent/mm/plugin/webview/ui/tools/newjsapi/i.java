package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class i implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176098e;

    public i(gj4.j jVar, gj4.y2 y2Var) {
        this.f176097d = jVar;
        this.f176098e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        HashMap map = new HashMap();
        boolean z16 = ((IPCBoolean) obj).f64400d;
        gj4.j jVar = this.f176097d;
        gj4.y2 y2Var = this.f176098e;
        if (z16) {
            map.put("ret", 0);
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
            return;
        }
        map.put("ret", -1);
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", map);
    }
}
