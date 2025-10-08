package com.tencent.mm.plugin.textstatus.ui;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n6 implements j11.p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e64.p1 f164194d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164195e;

    public n6(e64.p1 p1Var, TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f164194d = p1Var;
        this.f164195e = textStatusDoWhatActivityV2;
    }

    @Override // j11.p0
    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject json = this.f164194d.toJSON();
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164195e;
        jSONObject.put(textStatusDoWhatActivityV2.f163626z, json);
        jSONObject.put(textStatusDoWhatActivityV2.A, textStatusDoWhatActivityV2.B);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "initEmojiPanel: configJson\uff1a%s", json.toString());
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
