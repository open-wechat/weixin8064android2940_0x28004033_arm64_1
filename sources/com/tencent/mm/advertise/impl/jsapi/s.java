package com.tencent.mm.advertise.impl.jsapi;

import com.tencent.mm.advertise.util.MagicAdPushMsg;
import l23.a0;
import l23.x;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class s implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f50530d;

    public s(t tVar) {
        this.f50530d = tVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        MBJsApiGetAdPushMsg$AdPushMsgListWrapper mBJsApiGetAdPushMsg$AdPushMsgListWrapper = (MBJsApiGetAdPushMsg$AdPushMsgListWrapper) obj;
        JSONArray jSONArray = new JSONArray();
        boolean z16 = mBJsApiGetAdPushMsg$AdPushMsgListWrapper.f50517e;
        t tVar = this.f50530d;
        if (!z16) {
            tVar.r().invoke(tVar.i(x.f295369c));
            return;
        }
        for (MagicAdPushMsg magicAdPushMsg : mBJsApiGetAdPushMsg$AdPushMsgListWrapper.f50516d) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("opcode", magicAdPushMsg.f50535d);
            jSONObject.put("aid", magicAdPushMsg.f50536e);
            jSONObject.put("slotid", magicAdPushMsg.f50537f);
            jSONObject.put("op_time", magicAdPushMsg.f50538g);
            jSONObject.put("traceid", magicAdPushMsg.f50539h);
            jSONArray.put(jSONObject);
        }
        di5.l lVarR = tVar.r();
        a0 a0Var = new a0();
        a0Var.put("msgData", jSONArray);
        tVar.m(a0Var);
        lVarR.invoke(a0Var);
    }
}
