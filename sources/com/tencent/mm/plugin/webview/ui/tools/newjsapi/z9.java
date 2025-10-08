package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes.dex */
public final class z9 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176551e;

    public z9(gj4.j jVar, gj4.y2 y2Var) {
        this.f176550d = jVar;
        this.f176551e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCString iPCString = (IPCString) obj;
        StringBuilder sb6 = new StringBuilder("bindPhone :");
        sb6.append(iPCString != null ? iPCString.f64406d : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestBindPhoneNumber.", sb6.toString(), null);
        ((rd5.t0) rd5.t0.f344539d).B(new y9(this.f176550d, this.f176551e, iPCString));
    }
}
