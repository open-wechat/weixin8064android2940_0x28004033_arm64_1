package com.tencent.mm.ui.chatting;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j7 implements j11.p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f189645d;

    public j7(JSONObject jSONObject) {
        this.f189645d = jSONObject;
    }

    @Override // j11.p0
    public final String a() {
        return new JSONObject().put("iot", this.f189645d).toString();
    }
}
