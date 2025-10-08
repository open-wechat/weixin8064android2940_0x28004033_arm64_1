package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class v6 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176452e;

    public v6(gj4.j jVar, gj4.y2 y2Var) {
        this.f176451d = jVar;
        this.f176452e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        HashMap map = new HashMap();
        boolean z16 = ((IPCBoolean) obj).f64400d;
        gj4.j jVar = this.f176451d;
        gj4.y2 y2Var = this.f176452e;
        if (z16) {
            map.put("code", 100);
            map.put(StateEvent.Name.MESSAGE, "post successful");
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
            return;
        }
        map.put("code", 200);
        map.put(StateEvent.Name.MESSAGE, "post cancel");
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", map);
    }
}
