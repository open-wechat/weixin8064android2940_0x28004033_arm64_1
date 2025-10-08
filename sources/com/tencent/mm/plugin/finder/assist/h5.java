package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f96727d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f96728e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f96729f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(Activity activity, String str, int i16) {
        super(0);
        this.f96727d = activity;
        this.f96728e = str;
        this.f96729f = i16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        m5 m5Var = m5.f96902a;
        String exportId = this.f96728e;
        kotlin.jvm.internal.o.f(exportId, "$exportId");
        m5Var.e(this.f96727d, exportId, 1);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("exportId", exportId);
        jSONObject.put("type", this.f96729f);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).lb("wxalite17bb73d0180cae18320aefbf49ecd90d", "finderOriginalStateDeclareRetAction", jSONObject.toString());
        return oh5.f0.f319900a;
    }
}
