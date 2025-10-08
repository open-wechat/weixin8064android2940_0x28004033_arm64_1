package com.tencent.mm.plugin.topstory.ui.home;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.report.service.KVCommCrossProcessReceiver;

@ve0.a
/* loaded from: classes6.dex */
class a1 implements com.tencent.mm.ipcinvoker.i<IPCString, IPCString> {
    private a1() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        KVCommCrossProcessReceiver.f148795d = -1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "PushResetMaxCacheItemCountLimitTask, MaxCacheItemCountLimit = %s", Integer.valueOf(KVCommCrossProcessReceiver.f148795d));
        if (rVar != null) {
            rVar.a(new IPCString());
        }
    }
}
