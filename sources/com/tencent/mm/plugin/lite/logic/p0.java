package com.tencent.mm.plugin.lite.logic;

import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;

/* loaded from: classes6.dex */
public class p0 extends com.tencent.mm.sdk.event.n {
    public p0() {
        super(0);
    }

    public static void b(p0 p0Var, GetA8KeyRedirectEvent getA8KeyRedirectEvent) {
        Runnable runnable;
        p0Var.getClass();
        if (getA8KeyRedirectEvent == null || (runnable = getA8KeyRedirectEvent.f181874d) == null) {
            return;
        }
        getA8KeyRedirectEvent.f51722h.f212600a = 2;
        runnable.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0187 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ec  */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r32) throws org.json.JSONException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 713
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.logic.p0.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }
}
