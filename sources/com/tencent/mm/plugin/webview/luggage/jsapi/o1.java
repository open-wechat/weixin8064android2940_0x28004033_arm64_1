package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class o1 implements com.tencent.mm.plugin.webview.modeltools.w0 {

    /* renamed from: a */
    public final /* synthetic */ zc.b f172383a;

    /* renamed from: b */
    public final /* synthetic */ JSONObject f172384b;

    /* renamed from: c */
    public final /* synthetic */ r1 f172385c;

    public o1(r1 r1Var, zc.b bVar, JSONObject jSONObject) {
        this.f172385c = r1Var;
        this.f172383a = bVar;
        this.f172384b = jSONObject;
    }

    public void a() {
        r1 r1Var = this.f172385c;
        r1Var.getClass();
        String str = z9.f182649a;
        JSONObject jSONObject = this.f172384b;
        com.tencent.mm.ipcinvoker.d0.d(str, new IPCString(jSONObject.toString()), q1.class, new p1(r1Var, this.f172383a, jSONObject));
    }

    public void b() {
        r1 r1Var = this.f172385c;
        r1Var.getClass();
        String str = z9.f182649a;
        JSONObject jSONObject = this.f172384b;
        com.tencent.mm.ipcinvoker.d0.d(str, new IPCString(jSONObject.toString()), q1.class, new p1(r1Var, this.f172383a, jSONObject));
    }
}
