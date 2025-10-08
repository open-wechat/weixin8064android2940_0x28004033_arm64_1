package com.tencent.mm.plugin.webview.ui.tools.newjsapi.gamelife;

/* loaded from: classes9.dex */
public final class z implements dw2.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176077a;

    public z(com.tencent.mm.ipcinvoker.r rVar) {
        this.f176077a = rVar;
    }

    @Override // dw2.d0
    public final void a(String str) {
        boolean z16 = str == null || str.length() == 0;
        com.tencent.mm.ipcinvoker.r rVar = this.f176077a;
        if (z16) {
            if (rVar != null) {
                rVar.a(new GetGamelifeSessionIdData("", "get sessionId fail", false));
            }
        } else if (rVar != null) {
            kotlin.jvm.internal.o.d(str);
            rVar.a(new GetGamelifeSessionIdData(str, "get sessionId ok", true));
        }
    }
}
