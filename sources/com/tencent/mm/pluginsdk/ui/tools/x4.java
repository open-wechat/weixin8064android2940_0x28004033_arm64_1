package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes6.dex */
public class x4 implements ra1.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MiniQBReaderUI f181506a;

    public x4(y4 y4Var, MiniQBReaderUI miniQBReaderUI) {
        this.f181506a = miniQBReaderUI;
    }

    @Override // ra1.u0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "onHidden, reset openMaterialReporter", null);
        this.f181506a.N = null;
    }
}
