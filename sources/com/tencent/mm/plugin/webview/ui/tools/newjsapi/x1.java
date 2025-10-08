package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import java.util.Map;

/* loaded from: classes.dex */
public final class x1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f176503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176504e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176505f;

    public x1(Map map, gj4.j jVar, gj4.y2 y2Var) {
        this.f176503d = map;
        this.f176504e = jVar;
        this.f176505f = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Boolean boolValueOf = Boolean.valueOf(dw4.b.f216875a.g(true));
        Map map = this.f176503d;
        map.put("isAccessibilityMode", boolValueOf);
        map.put("isCareMode", Boolean.valueOf(((IPCBoolean) obj).f64400d));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetUserConfig", "isAccessibilityMode:" + map.get("isAccessibilityMode") + ", isCareMode:" + map.get("isCareMode"), null);
        this.f176504e.f247399d.c(this.f176505f.f247558c, "getUserConfig:ok", map);
    }
}
