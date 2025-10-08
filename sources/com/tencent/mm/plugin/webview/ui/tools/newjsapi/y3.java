package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class y3 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f176524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f176525e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176526f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176527g;

    public y3(HashMap map, kotlin.jvm.internal.c0 c0Var, gj4.j jVar, gj4.y2 y2Var) {
        this.f176524d = map;
        this.f176525e = c0Var;
        this.f176526f = jVar;
        this.f176527g = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        String value = ((IPCString) obj).f64406d;
        kotlin.jvm.internal.o.f(value, "value");
        HashMap map = this.f176524d;
        map.put("temporaryVisitInfoList", value);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "getTeenModeTemporaryVisitInfo isValidVisit=" + this.f176525e.f292771d + ", temporaryVisitInfoList=" + map.get("temporaryVisitInfoList"), null);
        gj4.g gVar = this.f176526f.f247399d;
        gj4.y2 y2Var = this.f176527g;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
    }
}
