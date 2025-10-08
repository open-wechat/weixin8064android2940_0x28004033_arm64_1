package ca1;

import com.tencent.mm.plugin.appbrand.message.WxaAppMsgChannel;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import r53.a4;

/* loaded from: classes6.dex */
public enum h1 implements a4 {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public final HashMap f21155d = new HashMap();

    h1() {
    }

    @Override // r53.a4
    public com.tencent.mm.modelbase.q0 B6(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        ArrayList arrayList;
        if (str == null || !str.equals("wxaapp_msgchannel")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAppMsgChannelHandler", "subType is err, return", null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAppMsgChannelHandler", "consumeNewXml subType:%s", str);
        String strG = yy0.j1.g(p0Var.f66635a.f395287h);
        if (x8.K0(strG)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaAppMsgChannelHandler", "msg content is null", null);
            return null;
        }
        if (map.get(".sysmsg.wxaapp_msgchannel") == null) {
            return null;
        }
        String str2 = (String) map.get(".sysmsg.wxaapp_msgchannel.msg_id");
        String str3 = (String) map.get(".sysmsg.wxaapp_msgchannel.sender_openid");
        String str4 = (String) map.get(".sysmsg.wxaapp_msgchannel.receiver_openid");
        String str5 = (String) map.get(".sysmsg.wxaapp_msgchannel.appid");
        int iO = x8.O((String) map.get(".sysmsg.wxaapp_msgchannel.msg_type"), 0);
        String str6 = (String) map.get(".sysmsg.wxaapp_msgchannel.msg_content");
        long jU = x8.U((String) map.get(".sysmsg.wxaapp_msgchannel.send_time"), 0L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAppMsgChannelHandler", "handle addMsg.MsgId:%s", "" + p0Var.f66635a.f395294r);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAppMsgChannelHandler", "handle wxaapp_msgchannel xml:%s", strG);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAppMsgChannelHandler", "msgId:%s, senderOpenId:%s, receiverOpenId:%s, appId:%s, msgType:%d, msgContent:%s, sendTime:%d", str2, str3, str4, str5, Integer.valueOf(iO), str6, Long.valueOf(jU));
        WxaAppMsgChannel wxaAppMsgChannel = new WxaAppMsgChannel();
        wxaAppMsgChannel.f81045d = str2;
        wxaAppMsgChannel.f81046e = str3;
        wxaAppMsgChannel.f81047f = str4;
        wxaAppMsgChannel.f81048g = str5;
        wxaAppMsgChannel.f81049h = iO;
        wxaAppMsgChannel.f81050i = str6;
        wxaAppMsgChannel.f81051m = jU;
        if (com.tencent.mm.plugin.appbrand.task.s0.B().z(str5)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAppMsgChannelHandler", "send msg to runtime client", null);
            synchronized (this) {
                if (!this.f21155d.containsKey(str5) || (arrayList = (ArrayList) this.f21155d.remove(str5)) == null || arrayList.size() <= 0) {
                    com.tencent.mm.plugin.appbrand.ipc.j0.b(str5, wxaAppMsgChannel);
                } else {
                    arrayList.add(wxaAppMsgChannel);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAppMsgChannelHandler", "send list size:%d", Integer.valueOf(arrayList.size()));
                    com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().M(new com.tencent.mm.plugin.appbrand.jsapi.msgchannel.a(str5, arrayList));
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAppMsgChannelHandler", "add to cache", null);
            synchronized (this) {
                if (this.f21155d.containsKey(str5)) {
                    ArrayList arrayList2 = (ArrayList) this.f21155d.get(str5);
                    arrayList2.add(wxaAppMsgChannel);
                    if (arrayList2.size() > 500) {
                        arrayList2.remove(0);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAppMsgChannelHandler", "cache size :%d", Integer.valueOf(arrayList2.size()));
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(wxaAppMsgChannel);
                    this.f21155d.put(str5, arrayList3);
                }
            }
        }
        return null;
    }
}
