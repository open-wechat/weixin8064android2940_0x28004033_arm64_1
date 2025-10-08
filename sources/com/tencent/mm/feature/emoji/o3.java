package com.tencent.mm.feature.emoji;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f62548d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f62549e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f62550f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(di5.a aVar, Long l16, String str) {
        super(0);
        this.f62548d = aVar;
        this.f62549e = l16;
        this.f62550f = str;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        di5.a aVar = this.f62548d;
        if (aVar != null) {
            aVar.invoke();
        }
        Long l16 = this.f62549e;
        if (l16 != null) {
            n2 n2Var = EmoticonJsApiDownloadModel.f62205h;
            long jLongValue = l16.longValue();
            String md52 = this.f62550f;
            kotlin.jvm.internal.o.g(md52, "md5");
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("canAdd", 0);
            jSONObject.put(md52, jSONObject2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmoticonJsApiDownloadModel", "callback: publish " + jLongValue + ", " + md52 + ' ' + jSONObject, null);
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ad(jLongValue, "onSignleEmojiDownloadUpdate", jSONObject);
        }
        return oh5.f0.f319900a;
    }
}
