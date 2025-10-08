package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes.dex */
public final class p3 implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f110871d;

    public p3(r3 r3Var) {
        this.f110871d = r3Var;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        r3 r3Var = this.f110871d;
        com.tencent.mm.sdk.platformtools.m2.j(r3Var.f110907d, "onKeyboardHeightChanged, height:" + i16 + ", isResized:" + z16, null);
        r3Var.f110909f.setValue(new o3(i16 > 0, i16));
    }
}
