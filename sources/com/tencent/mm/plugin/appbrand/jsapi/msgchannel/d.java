package com.tencent.mm.plugin.appbrand.jsapi.msgchannel;

import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.message.WxaAppMsgChannelList;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f77435d;

    public d(e eVar) {
        this.f77435d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList;
        WxaAppMsgChannelList wxaAppMsgChannelList = (WxaAppMsgChannelList) l.b(z9.f182649a, new IPCString(this.f77435d.f77436d.f70470m), f.class);
        if (wxaAppMsgChannelList == null || (arrayList = wxaAppMsgChannelList.f81052d) == null || arrayList.size() < 0) {
            m2.e("MicroMsg.AppBrandOnReceiveCacheMsgChannelBatchIPCPull", "fetchWxaAppMsgChannelListSync cache is empty.", null);
        } else {
            m2.j("MicroMsg.AppBrandOnReceiveCacheMsgChannelBatchIPCPull", "fetchWxaAppMsgChannelListSync appId:%s, cache list:%d", this.f77435d.f77436d.f70470m, Integer.valueOf(wxaAppMsgChannelList.f81052d.size()));
            new g().x((c0) this.f77435d.f77436d.f70473p, wxaAppMsgChannelList.f81052d);
        }
    }
}
