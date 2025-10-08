package com.tencent.mm.minigame;

import com.tencent.shadow.core.common.AppEventListener;

/* loaded from: classes8.dex */
public final class n implements AppEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f65055a;

    public n(com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        this.f65055a = c0Var;
    }

    @Override // com.tencent.shadow.core.common.AppEventListener
    public final void onAppEvent(String str, String str2, String str3) {
        kotlin.jvm.internal.o.d(str);
        kotlin.jvm.internal.o.d(str2);
        kotlin.jvm.internal.o.d(str3);
        u uVar = new u(str, str2, str3);
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f65055a;
        c0Var.getClass();
        uVar.p(c0Var);
        uVar.m();
    }
}
