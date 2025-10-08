package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class x0 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f193282a;

    public x0(w0 w0Var) {
        this.f193282a = w0Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AutoPlay", "onExitForeground: ", null);
        this.f193282a.J(true);
    }
}
