package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.widget.ImageView;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.f0 f176460d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f176461e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(com.tencent.mm.ui.widget.dialog.f0 f0Var, JSONObject jSONObject, String str) {
        super(0);
        this.f176460d = f0Var;
        this.f176461e = jSONObject;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        com.tencent.mm.ui.widget.dialog.g0 g0VarA = this.f176460d.a();
        JSONObject jSONObject = this.f176461e;
        if (jSONObject.has("msgIconUrl")) {
            ImageView imageView = g0VarA.f198414t;
            vu0.a aVarB = vu0.a.b();
            String string = jSONObject.getString("msgIconUrl");
            wu0.f fVar = new wu0.f();
            fVar.f417281b = true;
            aVarB.h(string, imageView, fVar.a());
        }
        g0VarA.show();
        return oh5.f0.f319900a;
    }
}
