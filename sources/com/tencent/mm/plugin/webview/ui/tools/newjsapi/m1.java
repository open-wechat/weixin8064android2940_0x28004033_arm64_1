package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class m1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176216e;

    public m1(gj4.j jVar, gj4.y2 y2Var) {
        this.f176215d = jVar;
        this.f176216e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        HashMap map = new HashMap();
        String str = ((IPCString) obj).f64406d;
        if (str == null) {
            str = "";
        }
        map.put("redDotInfo", new JSONObject(str));
        gj4.g gVar = this.f176215d.f247399d;
        gj4.y2 y2Var = this.f176216e;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":success", map);
    }
}
