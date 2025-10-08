package com.tencent.mm.plugin.appbrand.jsapi.game;

import com.tencent.mm.plugin.appbrand.jsapi.game.JsApiOpenGameDetail$OpenGameDetailTask;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import vt2.h1;

/* loaded from: classes8.dex */
public class c implements h1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JsApiOpenGameDetail$OpenGameDetailTask.OpenGameDetailResult f76467a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JsApiOpenGameDetail$OpenGameDetailTask f76468b;

    public c(JsApiOpenGameDetail$OpenGameDetailTask jsApiOpenGameDetail$OpenGameDetailTask, JsApiOpenGameDetail$OpenGameDetailTask.OpenGameDetailResult openGameDetailResult) {
        this.f76468b = jsApiOpenGameDetail$OpenGameDetailTask;
        this.f76467a = openGameDetailResult;
    }

    @Override // vt2.h1
    public void a(Map map) {
        m2.j("MicroMsg.JsApiOpenGameDetail", "JsApiOpenGameDetail fail", null);
        JsApiOpenGameDetail$OpenGameDetailTask.OpenGameDetailResult openGameDetailResult = this.f76467a;
        openGameDetailResult.f76459d = false;
        openGameDetailResult.f76460e = "";
        openGameDetailResult.f76461f = "";
        if (map.containsKey("error")) {
            openGameDetailResult.f76460e = (String) map.get("error");
        }
        if (map.containsKey("type")) {
            openGameDetailResult.f76461f = (String) map.get("type");
        }
        this.f76468b.finishProcess(openGameDetailResult);
    }

    @Override // vt2.h1
    public void b(Map map) {
        m2.j("MicroMsg.JsApiOpenGameDetail", "JsApiOpenGameDetail success", null);
        JsApiOpenGameDetail$OpenGameDetailTask.OpenGameDetailResult openGameDetailResult = this.f76467a;
        openGameDetailResult.f76459d = true;
        this.f76468b.finishProcess(openGameDetailResult);
    }
}
