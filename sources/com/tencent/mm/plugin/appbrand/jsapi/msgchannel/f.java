package com.tencent.mm.plugin.appbrand.jsapi.msgchannel;

import ca1.h1;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.message.WxaAppMsgChannelList;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
final class f implements k0 {
    private f() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        ArrayList arrayList;
        IPCString iPCString = (IPCString) obj;
        try {
            m2.j("MicroMsg.AppBrandOnReceiveCacheMsgChannelBatchIPCPull", "ipc PullOnReceiveCacheMsgChannelBatchTask Task, src:%s", iPCString.toString());
            h1 h1Var = h1.INSTANCE;
            String string = iPCString.toString();
            synchronized (h1Var) {
                arrayList = (ArrayList) h1Var.f21155d.remove(string);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandOnReceiveCacheMsgChannelBatchIPCPull", e16, "ipc PullOnReceiveCacheMsgChannelBatchTask task", new Object[0]);
        }
        if (arrayList == null) {
            m2.e("MicroMsg.AppBrandOnReceiveCacheMsgChannelBatchIPCPull", "msgChannels is null", null);
            return new WxaAppMsgChannelList();
        }
        WxaAppMsgChannelList wxaAppMsgChannelList = new WxaAppMsgChannelList();
        wxaAppMsgChannelList.f81052d = arrayList;
        return wxaAppMsgChannelList;
    }
}
