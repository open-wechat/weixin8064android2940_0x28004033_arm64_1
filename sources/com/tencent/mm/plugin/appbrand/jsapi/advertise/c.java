package com.tencent.mm.plugin.appbrand.jsapi.advertise;

import com.tencent.mm.autogen.events.OpenCanvasEvent;
import dl.ln;

/* loaded from: classes.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiOpenAdCanvas$JsApiOpenAdCanvasTask f74312d;

    public c(JsApiOpenAdCanvas$JsApiOpenAdCanvasTask jsApiOpenAdCanvas$JsApiOpenAdCanvasTask) {
        this.f74312d = jsApiOpenAdCanvas$JsApiOpenAdCanvasTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        OpenCanvasEvent openCanvasEvent = new OpenCanvasEvent();
        JsApiOpenAdCanvas$JsApiOpenAdCanvasTask jsApiOpenAdCanvas$JsApiOpenAdCanvasTask = this.f74312d;
        String str = jsApiOpenAdCanvas$JsApiOpenAdCanvasTask.f74304i;
        ln lnVar = openCanvasEvent.f51938g;
        lnVar.f213525a = str;
        lnVar.f213526b = jsApiOpenAdCanvas$JsApiOpenAdCanvasTask.f74308p;
        lnVar.f213527c = jsApiOpenAdCanvas$JsApiOpenAdCanvasTask.f74305m;
        lnVar.f213528d = jsApiOpenAdCanvas$JsApiOpenAdCanvasTask.f74306n;
        lnVar.f213530f = 0;
        lnVar.f213529e = 28;
        lnVar.f213531g = jsApiOpenAdCanvas$JsApiOpenAdCanvasTask.f74309q;
        lnVar.f213532h = jsApiOpenAdCanvas$JsApiOpenAdCanvasTask.f74311s;
        openCanvasEvent.e();
        jsApiOpenAdCanvas$JsApiOpenAdCanvasTask.f74310r = openCanvasEvent.f51939h.f213598a;
        jsApiOpenAdCanvas$JsApiOpenAdCanvasTask.c();
    }
}
