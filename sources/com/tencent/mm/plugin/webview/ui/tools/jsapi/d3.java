package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.os.Bundle;
import com.tencent.mm.autogen.events.WebViewCloseWindowEvent;
import java.util.Map;

/* loaded from: classes.dex */
public class d3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f174937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f174938e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174939f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0 f174940g;

    public d3(y0 y0Var, Bundle bundle, Map map, gj4.y2 y2Var) {
        this.f174940g = y0Var;
        this.f174937d = bundle;
        this.f174938e = map;
        this.f174939f = y2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = this.f174938e;
        y0 y0Var = this.f174940g;
        try {
            y0Var.f175455x.Ta();
            y0Var.f175455x.b(this.f174937d);
            new WebViewCloseWindowEvent().e();
            map.put("err_code", 0);
            map.put("err_msg", "ok");
            y0Var.j5(this.f174939f, "close window and next:ok", map);
        } catch (Exception e16) {
            y0Var.B5(e16, map);
        }
    }
}
