package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ zc.b f131233d;

    public g0(i0 i0Var, zc.b bVar) {
        this.f131233d = bVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        zc.b bVar = this.f131233d;
        try {
            bVar.e(new JSONObject(((Bundle) obj).getString("backResult")));
        } catch (JSONException unused) {
            bVar.a();
        }
    }
}
