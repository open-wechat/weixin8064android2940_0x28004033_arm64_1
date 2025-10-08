package cj2;

import com.tencent.mm.autogen.mmdata.rpt.FinderPreloadDataStruct;
import fk2.f3;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.po2;

/* loaded from: classes2.dex */
public final class o {

    /* renamed from: a */
    public static final o f24156a = new o();

    public final void a(n opType, d0 d0Var, int i16, b0 extInfo, po2 serverConfig, int i17, String clearSource) throws JSONException {
        String strName;
        kotlin.jvm.internal.o.g(opType, "opType");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        kotlin.jvm.internal.o.g(serverConfig, "serverConfig");
        kotlin.jvm.internal.o.g(clearSource, "clearSource");
        FinderPreloadDataStruct finderPreloadDataStruct = new FinderPreloadDataStruct();
        finderPreloadDataStruct.p(opType.name());
        if (d0Var == null || (strName = d0Var.name()) == null) {
            strName = "";
        }
        finderPreloadDataStruct.q(strName);
        finderPreloadDataStruct.f54790f = i16;
        finderPreloadDataStruct.f54791g = extInfo.f24035b;
        finderPreloadDataStruct.f54792h = finderPreloadDataStruct.b("entranceRedDotObjectId", ah0.v.t(extInfo.f24034a), true);
        finderPreloadDataStruct.f54793i = extInfo.f24036c;
        finderPreloadDataStruct.f54794j = extInfo.f24037d;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("new_follow_reddot_prefetch_interval", serverConfig.getInteger(20));
        jSONObject.put("new_friend_reddot_prefetch_interval", serverConfig.getInteger(21));
        jSONObject.put("new_hot_reddot_prefetch_interval", serverConfig.getInteger(22));
        jSONObject.put("follow_outter_prefetch_valid_time", serverConfig.getInteger(24));
        jSONObject.put("friend_outter_prefetch_valid_time", serverConfig.getInteger(25));
        jSONObject.put("hot_outter_prefetch_valid_time", serverConfig.getInteger(26));
        jSONObject.put("follow_no_reddot_prefetch_outter_interval", serverConfig.getInteger(4));
        jSONObject.put("friend_no_reddot_prefetch_outter_interval", serverConfig.getInteger(5));
        jSONObject.put("hot_no_reddot_prefetch_outter_interval", serverConfig.getInteger(6));
        jSONObject.put("follow_reddot_prefetch_inner_interval", serverConfig.getInteger(8));
        jSONObject.put("friend_reddot_prefetch_inner_interval", serverConfig.getInteger(9));
        jSONObject.put("hot_reddot_prefetch_inner_interval", serverConfig.getInteger(10));
        jSONObject.put("follow_no_reddot_prefetch_inner_interval", serverConfig.getInteger(12));
        jSONObject.put("friend_no_reddot_prefetch_inner_interval", serverConfig.getInteger(13));
        jSONObject.put("hot_no_reddot_prefetch_inner_interval", serverConfig.getInteger(14));
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderPreloadDataStruct.f54795k = finderPreloadDataStruct.b("serverConfig", wk5.i0.r(string, ",", ";", false), true);
        finderPreloadDataStruct.f54796l = i17;
        finderPreloadDataStruct.f54797m = finderPreloadDataStruct.b("clearCacheSource", clearSource, true);
        finderPreloadDataStruct.f54798n = 4L;
        finderPreloadDataStruct.k();
        ((f3) bv4.n0.c(f3.class)).Dg(finderPreloadDataStruct);
    }
}
