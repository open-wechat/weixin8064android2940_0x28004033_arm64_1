package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCInteger;

/* loaded from: classes.dex */
public final class x5 implements pp2.m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176511a;

    public x5(com.tencent.mm.ipcinvoker.r rVar) {
        this.f176511a = rVar;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        Integer num = (Integer) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderLiveGetTicket", "onCallback#successCallback, state: " + num, null);
        com.tencent.mm.ipcinvoker.r rVar = this.f176511a;
        if (rVar != null) {
            kotlin.jvm.internal.o.d(num);
            rVar.a(new IPCInteger(num.intValue()));
        }
    }
}
