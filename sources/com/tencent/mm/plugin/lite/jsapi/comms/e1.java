package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.map.sdk.comps.vis.VisualLayer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ String f135025d;

    /* renamed from: e */
    public final /* synthetic */ f1 f135026e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(String str, f1 f1Var) {
        super(2);
        this.f135025d = str;
        this.f135026e = f1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        f1 f1Var = this.f135026e;
        if (zBooleanValue) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(this.f135025d, iIntValue);
            f1Var.f134947f.d(jSONObject, false);
        } else {
            f1Var.f134947f.a(VisualLayer.OnLayerStatusChangedListener.LayerStatusMsg.MSG_ERR_INTERNAL_ERROR);
        }
        return oh5.f0.f319900a;
    }
}
