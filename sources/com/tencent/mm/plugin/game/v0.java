package com.tencent.mm.plugin.game;

import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.plugin.game.luggage.jsapi.r5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class v0 implements uv2.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vt2.j1 f133463a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r3 f133464b;

    public v0(p0 p0Var, vt2.j1 j1Var, r3 r3Var) {
        this.f133463a = j1Var;
        this.f133464b = r3Var;
    }

    @Override // uv2.a
    public void a(String str) {
        vt2.j1 j1Var = this.f133463a;
        if (j1Var != null) {
            ((r5) j1Var).a(str);
        }
        final r3 r3Var = this.f133464b;
        s4.b(new Runnable() { // from class: com.tencent.mm.plugin.game.v0$$a
            @Override // java.lang.Runnable
            public final void run() {
                r3Var.dismiss();
            }
        });
    }

    @Override // uv2.a
    public void b(String str, String str2) throws JSONException {
        vt2.j1 j1Var = this.f133463a;
        if (j1Var != null) {
            r5 r5Var = (r5) j1Var;
            r5Var.f131325a.getClass();
            m2.j("uploadMiniGameVideoToShare", "gamelog.jsapi, web , uploadMiniGameVideoToShare, error videoId = " + r5Var.f131326b + ", videoUrl = " + str + ", thumbUrl = " + str2, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("videoUrl", str);
            jSONObject.put("thumbUrl", str2);
            r5Var.f131327c.a(null, jSONObject);
        }
    }

    @Override // uv2.a
    public void c() {
        final r3 r3Var = this.f133464b;
        s4.b(new Runnable() { // from class: com.tencent.mm.plugin.game.v0$$b
            @Override // java.lang.Runnable
            public final void run() {
                r3Var.dismiss();
            }
        });
    }

    @Override // uv2.a
    public void onCancel() {
        vt2.j1 j1Var = this.f133463a;
        if (j1Var != null) {
            r5 r5Var = (r5) j1Var;
            r5Var.f131325a.getClass();
            m2.j("uploadMiniGameVideoToShare", "gamelog.jsapi, web , uploadMiniGameVideoToShare, user cancel", null);
            r5Var.f131327c.a("user cancel", null);
        }
    }

    @Override // uv2.a
    public void onSuccess() {
    }
}
