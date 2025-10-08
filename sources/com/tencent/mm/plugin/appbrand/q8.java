package com.tencent.mm.plugin.appbrand;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class q8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ge.n f82648d;

    /* renamed from: e */
    public final /* synthetic */ String f82649e;

    /* renamed from: f */
    public final /* synthetic */ JSONObject f82650f;

    public q8(ge.n nVar, String str, JSONObject jSONObject) {
        this.f82648d = nVar;
        this.f82649e = str;
        this.f82650f = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t8 t8VarG0 = this.f82648d.g0();
        String str = this.f82649e;
        if (t8VarG0 != null) {
            JSONObject jSONObject = this.f82650f;
            t8VarG0.i0(str, jSONObject != null ? jSONObject.toString() : null, 0, 0);
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a() && ph5.z.E(new String[]{"onRequestStatusEmojiPanelDismiss", "onRequestStatusEmojiPanelShow", "onPostTextStatus", "onRequestRecommendIconComplete"}, str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWidgetImpl", "dispatchJsEvent(" + str + ')', null);
        }
    }
}
