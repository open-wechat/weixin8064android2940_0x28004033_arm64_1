package com.tencent.mm.plugin.finder.viewmodel.component;

import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f127815d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f127816e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f127817f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(String str, al2 al2Var, String str2) {
        super(0);
        this.f127815d = str;
        this.f127816e = al2Var;
        this.f127817f = str2;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        b32.g gVar = b32.h.f11556a;
        String str = this.f127815d;
        b32.s1 s1VarB = gVar.b(str);
        boolean z16 = s1VarB != null && s1VarB.field_follow_Flag == b32.s1.G2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("finderusername", str);
        jSONObject.put("follow_button_type", z16 ? 1 : 2);
        jSONObject.put("recommend_source_finder_username", this.f127817f);
        fk2.p5.e(fk2.p5.f230556a, this.f127816e, "frifollow_page_follow_button", 0, jSONObject, false, 16, null);
        return oh5.f0.f319900a;
    }
}
