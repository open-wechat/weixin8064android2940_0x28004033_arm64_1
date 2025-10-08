package dj;

import org.json.JSONObject;
import wq4.v4;

/* loaded from: classes7.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f211876d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar) {
        super(1);
        this.f211876d = wVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject adsInfoJson = (JSONObject) obj;
        kotlin.jvm.internal.o.g(adsInfoJson, "adsInfoJson");
        com.tencent.mm.protobuf.e eVarFromJson = new v4().fromJson(adsInfoJson);
        kotlin.jvm.internal.o.e(eVarFromJson, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.AdsInfo");
        v4 v4Var = (v4) eVarFromJson;
        String string = v4Var.getString(5);
        kotlin.jvm.internal.o.f(string, "getAdPosid(...)");
        this.f211876d.ma(string, v4Var, 60L);
        return oh5.f0.f319900a;
    }
}
