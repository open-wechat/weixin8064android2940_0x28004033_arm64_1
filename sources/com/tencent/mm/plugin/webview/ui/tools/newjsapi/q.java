package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class q implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176330d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176331e;

    public q(gj4.j jVar, gj4.y2 y2Var) {
        this.f176330d = jVar;
        this.f176331e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        HashMap map = new HashMap();
        map.put("cleanRet", Integer.valueOf(((IPCInteger) obj).f64404d));
        gj4.g gVar = this.f176330d.f247399d;
        gj4.y2 y2Var = this.f176331e;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":success", map);
    }
}
