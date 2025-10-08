package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.hj0;
import wq4.jp1;

/* loaded from: classes4.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ j3 f187225d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(j3 j3Var) {
        super(3);
        this.f187225d = j3Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        String string;
        FinderObject finderObject = (FinderObject) obj;
        int iIntValue = ((Number) obj2).intValue();
        View playView = (View) obj3;
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        kotlin.jvm.internal.o.g(playView, "playView");
        StringBuilder sb6 = new StringBuilder("stopAutoPlay: liveId=");
        jp1 liveInfo = finderObject.getLiveInfo();
        sb6.append(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
        sb6.append(", feedId=");
        sb6.append(ah0.v.t(finderObject.getId()));
        com.tencent.mm.sdk.platformtools.m2.j("ChattingFinderLiveNotifyComponent", sb6.toString(), null);
        bv4.m mVarC = bv4.n0.c(pp2.i9.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.i9 i9Var = (pp2.i9) mVarC;
        long id6 = finderObject.getId();
        jp1 liveInfo2 = finderObject.getLiveInfo();
        long j16 = liveInfo2 != null ? liveInfo2.getLong(0) : 0L;
        String username = finderObject.getUsername();
        String nickname = finderObject.getNickname();
        String str = "";
        String str2 = nickname == null ? "" : nickname;
        ((n40.n) ((o40.j) bv4.n0.c(o40.j.class))).getClass();
        yc2.m1 m1Var = yc2.m1.f434097d;
        j3 j3Var = this.f187225d;
        JSONObject jSONObject = j3Var.f187566m;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("auto_time", iIntValue);
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        pp2.i9.uh(i9Var, id6, j16, username, str2, 15L, "temp_7", 0, wk5.i0.r(string2, ",", ";", false), null, 256, null);
        Object parent = playView.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            Boolean bool = Boolean.FALSE;
            view.setTag(R.id.rus, bool);
            Object tag = view.getTag(R.id.rut);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            int iIntValue2 = (num != null ? num.intValue() : 0) + iIntValue;
            if (kotlin.jvm.internal.o.b(view.getTag(R.id.rur), bool)) {
                view.setTag(R.id.rut, 0);
                hj0 hj0Var = new hj0();
                hj0Var.set(0, Long.valueOf(finderObject.getId()));
                hj0Var.set(1, finderObject.getUsername());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("feedActionType", 37);
                jSONObject2.put("strValue", j3Var.f187567n);
                jSONObject2.put("AutoPlayDuration", iIntValue2);
                hj0Var.set(3, jSONObject2.toString());
                JSONObject jSONObject3 = j3Var.f187566m;
                if (jSONObject3 != null && (string = jSONObject3.getString("reportcontent")) != null) {
                    str = string;
                }
                hj0Var.set(10, str);
                ((j00.m) ((m00.h0) bv4.n0.c(m00.h0.class))).da(null, 18054, hj0Var);
            } else {
                view.setTag(R.id.rut, Integer.valueOf(iIntValue2));
            }
        }
        return oh5.f0.f319900a;
    }
}
