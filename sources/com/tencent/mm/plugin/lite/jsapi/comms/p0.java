package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.fa0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/p0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class p0 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public final fa0 f135139g = new fa0();

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        oh5.f0 f0Var;
        if (jSONObject != null) {
            this.f135139g.f398916f = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            this.f135139g.f398914d = jSONObject.optString("setKey");
            this.f135139g.f398915e = jSONObject.optString("iconUrl");
            this.f135139g.f398917g = jSONObject.optString("desc");
            o6 o6Var = (o6) bv4.n0.c(o6.class);
            if (o6Var != null) {
                Context contextC = c();
                kotlin.jvm.internal.o.f(contextC, "getContext(...)");
                fa0 ipSet = this.f135139g;
                kotlin.jvm.internal.o.g(ipSet, "ipSet");
                com.tencent.mm.sdk.platformtools.m2.j(((com.tencent.mm.feature.emoji.r3) o6Var).f62610d, "showEmojiIPPageShareBottomSheet", null);
                ((rd5.t0) rd5.t0.f344539d).B(new com.tencent.mm.feature.emoji.k3(contextC, 1001, 1000, ipSet));
            }
            this.f134947f.b();
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("emoticonIPPageShare", "missing arguments. no json object provided", null);
            this.f134947f.a("missing arguments.");
        }
    }
}
