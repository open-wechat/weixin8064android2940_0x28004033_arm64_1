package com.tencent.wechat.iam.biz;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import wq4.s5;
import wq4.t5;

/* loaded from: classes13.dex */
class ZIDL_pjvjmq0eK {

    /* renamed from: a */
    public final ConcurrentHashMap f202992a = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_BX(Object obj, byte[][] bArr) throws JSONException {
        ArrayList<s5> arrayListMmpbListUnSerializeFromBasic = ZidlUtil.mmpbListUnSerializeFromBasic(s5.f409610g, bArr);
        di5.l lVar = ((av.i) ((b0) obj)).f9429a;
        if (arrayListMmpbListUnSerializeFromBasic == null) {
            e0 e0Var = av.k.f9438a;
            m2.s("BizProfileDraftDataUtil", "getBizProfileDraftAppMsgIdTask msg null", null);
            lVar.invoke("");
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (s5 s5Var : arrayListMmpbListUnSerializeFromBasic) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appMsgId", s5Var.f409611d);
            jSONObject.put(AppMeasurement.Param.TIMESTAMP, s5Var.f409612e);
            e0 e0Var2 = av.k.f9438a;
            jSONArray.put(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("appMsgIds", jSONArray);
        e0 e0Var3 = av.k.f9438a;
        jSONObject2.toString();
        String string = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        lVar.invoke(string);
    }

    private void ZIDL_DX(Object obj, byte[][] bArr) {
        ArrayList arrayListMmpbListUnSerializeFromBasic = ZidlUtil.mmpbListUnSerializeFromBasic(t5.f410500f, bArr);
        ((t0) t0.f344539d).B(new com.tencent.mm.plugin.profile.ui.tab.g(((com.tencent.mm.plugin.profile.ui.tab.h) ((a0) obj)).f145230a, arrayListMmpbListUnSerializeFromBasic));
    }

    private void ZIDL_EX(Object obj, byte[][] bArr) {
        s.e.a(obj);
        ZidlUtil.mmpbListUnSerializeFromBasic(t5.f410500f, bArr);
        throw null;
    }

    private void ZIDL_FX(Object obj, boolean z16) {
        ((z) obj).complete(z16);
    }

    private void ZIDL_GX(Object obj, String str) {
        ((t0) t0.f344539d).B(new com.tencent.mm.plugin.profile.ui.tab.i(((com.tencent.mm.plugin.profile.ui.tab.j) ((c0) obj)).f145247a, str));
    }

    private void ZIDL_JI(byte[][] bArr) {
        this.f202992a.size();
        for (Map.Entry entry : this.f202992a.entrySet()) {
            d0 d0Var = (d0) entry.getValue();
            ArrayList arrayListMmpbListUnSerializeFromBasic = ZidlUtil.mmpbListUnSerializeFromBasic(t5.f410500f, bArr);
            ((t0) t0.f344539d).B(new com.tencent.mm.plugin.profile.ui.tab.k(((com.tencent.mm.plugin.profile.ui.tab.l) d0Var).f145260a, arrayListMmpbListUnSerializeFromBasic));
        }
    }

    public native void ZIDL_A(long j16, byte[][] bArr);

    public native void ZIDL_BV(long j16, Object obj);

    public native void ZIDL_C(long j16, int i16);

    public native void ZIDL_DV(long j16, Object obj);

    public native void ZIDL_EV(long j16, Object obj);

    public native void ZIDL_FV(long j16, Object obj, int i16, int i17);

    public native void ZIDL_GV(long j16, Object obj, int i16, int i17);

    public native void ZIDL_H(long j16);

    public native void ZIDL_I(long j16);

    public native void ZIDL_pjvjmq0eC(Object obj, String str, String str2);
}
