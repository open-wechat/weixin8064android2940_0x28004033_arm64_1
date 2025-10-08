package com.tencent.mm.ui.chatting.adapter;

/* loaded from: classes7.dex */
public final class i implements s53.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f186776d;

    public i(k kVar) {
        this.f186776d = kVar;
    }

    @Override // s53.z
    public final void T0(s53.e0 e0Var, s53.d0 d0Var) {
        String str;
        if (e0Var == null || d0Var == null || (str = d0Var.f351944a) == null) {
            return;
        }
        k kVar = this.f186776d;
        kVar.I.v();
        if (kotlin.jvm.internal.o.b(str, kVar.I.v())) {
            kVar.L0();
        }
    }
}
