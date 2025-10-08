package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.autogen.mmdata.rpt.FinderStreamTrackStruct;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class a90 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f105945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f105946e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a90(String str, int i16) {
        super(0);
        this.f105945d = str;
        this.f105946e = i16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        String str;
        String strM0 = wk5.n0.m0(this.f105945d, ".flv?", "no flv!");
        new sp2.h();
        FinderStreamTrackStruct finderStreamTrackStruct = new FinderStreamTrackStruct();
        finderStreamTrackStruct.f55033d = 8;
        finderStreamTrackStruct.f55034e = 10002L;
        finderStreamTrackStruct.f55035f = finderStreamTrackStruct.b("actionName", "finderlive_switchstream", true);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ver", com.tencent.mm.sdk.platformtools.z.f182622g);
        jSONObject.put("ver_init", vj0.a.f383343c);
        String str2 = String.format("%08x", Arrays.copyOf(new Object[]{Integer.valueOf(tq4.lf.f366626g)}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        jSONObject.put("CLIENT_VERSION", str2);
        jSONObject.put("tag", com.tencent.mm.sdk.platformtools.z.f182616a);
        jSONObject.put("rev", com.tencent.mm.sdk.platformtools.z.f182620e);
        jSONObject.put("switchUrl", strM0);
        jSONObject.put("switchRet", this.f105946e);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderStreamTrackStruct.f55036g = finderStreamTrackStruct.b("actionExt", wk5.i0.r(string, ",", ";", false), true);
        finderStreamTrackStruct.f55042m = nt0.kc.a();
        finderStreamTrackStruct.f55037h = 0;
        JSONObject jSONObject2 = new JSONObject();
        String strA = com.tencent.mm.sdk.platformtools.z.a();
        jSONObject2.put("result", strA != null ? wk5.i0.r(strA, "\n", ";", false) : null);
        String string2 = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        finderStreamTrackStruct.f55038i = finderStreamTrackStruct.b("resultExt", wk5.i0.r(string2, ",", ";", false), true);
        finderStreamTrackStruct.f55039j = 0;
        finderStreamTrackStruct.f55041l = 0L;
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
        if (bVarV2 == null || (str = bVarV2.field_nickname) == null) {
            str = "";
        }
        finderStreamTrackStruct.f55040k = finderStreamTrackStruct.b("snn", str, true);
        com.tencent.mm.sdk.platformtools.m2.j(sp2.h.f357894b, "report value " + finderStreamTrackStruct.n(), null);
        finderStreamTrackStruct.k();
        return oh5.f0.f319900a;
    }
}
