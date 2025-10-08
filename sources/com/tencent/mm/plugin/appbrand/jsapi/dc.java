package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.autogen.events.RtosWatchSaveQuickReplyEvent;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/dc;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class dc implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        RtosWatchSaveQuickReplyEvent rtosWatchSaveQuickReplyEvent = new RtosWatchSaveQuickReplyEvent();
        rtosWatchSaveQuickReplyEvent.f52064g.f213081a = iPCString != null ? iPCString.toString() : null;
        rtosWatchSaveQuickReplyEvent.e();
        return new IPCString(rtosWatchSaveQuickReplyEvent.f52065h.f213188a);
    }
}
