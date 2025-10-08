package com.tencent.mm.plugin.appbrand.jsapi.msgchannel;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.n0;
import com.tencent.mm.plugin.appbrand.message.WxaAppMsgChannel;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONStringer;

/* loaded from: classes6.dex */
public class g extends n0 {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "onReceiveCacheMsgChannelBatch";

    public g() {
        ib1.e.a(NAME);
    }

    public void x(l lVar, ArrayList arrayList) {
        m2.j("MicroMsg.OnReceiveCacheMsgChannelBatchJsApiEvent", "dispatch msg channel to web \uff0c msgChannelList size:%d", Integer.valueOf(arrayList.size()));
        HashMap map = new HashMap();
        JSONStringer jSONStringer = new JSONStringer();
        try {
            jSONStringer.array();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                WxaAppMsgChannel wxaAppMsgChannel = (WxaAppMsgChannel) it.next();
                jSONStringer.object();
                jSONStringer.key("sendTime");
                jSONStringer.value(wxaAppMsgChannel.f81051m);
                jSONStringer.key("msgId");
                jSONStringer.value(wxaAppMsgChannel.f81045d);
                jSONStringer.key("msgType");
                jSONStringer.value(wxaAppMsgChannel.f81049h);
                jSONStringer.key("msgContent");
                jSONStringer.value(wxaAppMsgChannel.f81050i);
                jSONStringer.endObject();
            }
            jSONStringer.endArray();
        } catch (JSONException e16) {
            m2.n("MicroMsg.OnReceiveCacheMsgChannelBatchJsApiEvent", e16, "dispatch", new Object[0]);
        }
        map.put("cacheList", jSONStringer.toString());
        u(lVar);
        m2.j("MicroMsg.OnReceiveCacheMsgChannelBatchJsApiEvent", "dispatch wxa msg channel", null);
        t(map);
        m();
    }
}
