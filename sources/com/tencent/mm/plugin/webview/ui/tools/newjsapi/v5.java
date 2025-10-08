package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class v5 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176450e;

    public v5(gj4.j jVar, gj4.y2 y2Var) {
        this.f176449d = jVar;
        this.f176450e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        HashMap map = new HashMap();
        int i16 = ((IPCInteger) obj).f64404d;
        if (i16 == 1) {
            map.put(StateEvent.Name.MESSAGE, "\u521b\u5efa\u6210\u529f");
            map.put("code", 100);
            map.put("err_msg", "openFinderCreateAcctView:ok");
        } else if (i16 == 2) {
            map.put(StateEvent.Name.MESSAGE, "\u7528\u6237\u53d6\u6d88");
            map.put("code", 200);
            map.put("err_msg", "openFinderCreateAcctView:cancel");
        } else if (i16 == 3) {
            map.put(StateEvent.Name.MESSAGE, "\u53c2\u6570\u4e3a\u7a7a");
            map.put("code", 300);
            map.put("err_msg", "openFinderCreateAcctView:fail");
        } else if (i16 == 4) {
            map.put(StateEvent.Name.MESSAGE, "\u8d26\u53f7\u5df2\u5b58\u5728");
            map.put("code", 301);
            map.put("err_msg", "openFinderCreateAcctView:fail");
        }
        gj4.g gVar = this.f176449d.f247399d;
        gj4.y2 y2Var = this.f176450e;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":success", map);
    }
}
