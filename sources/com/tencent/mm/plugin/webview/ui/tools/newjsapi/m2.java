package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f176217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176218e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176219f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(Activity activity, gj4.j jVar, gj4.y2 y2Var) {
        super(0);
        this.f176217d = activity;
        this.f176218e = jVar;
        this.f176219f = y2Var;
    }

    @Override // di5.a
    public Object invoke() {
        float fB = c71.x1.b(this.f176217d);
        HashMap map = new HashMap();
        map.put("data", Float.valueOf(fB));
        gj4.g gVar = this.f176218e.f247399d;
        gj4.y2 y2Var = this.f176219f;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
        StringBuilder sb6 = new StringBuilder("getScreenBrightness, currentBrightness=");
        sb6.append(fB);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleDeviceInfo", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
