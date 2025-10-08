package com.tencent.mm.plugin.finder.service;

import com.tencent.mm.R;
import org.libpag.PAGView;

/* loaded from: classes9.dex */
public final class h3 implements com.tencent.mm.ui.widget.dialog.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f118626a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l3 f118627b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f118628c;

    public h3(com.tencent.mm.ui.widget.dialog.o3 o3Var, l3 l3Var, int i16) {
        this.f118626a = o3Var;
        this.f118627b = l3Var;
        this.f118628c = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        PAGView pAGView = (PAGView) this.f118626a.f198538g.findViewById(R.id.f41676gw0);
        if (pAGView != null) {
            pAGView.stop();
        }
        l3 l3Var = this.f118627b;
        l3Var.Ka(false, this.f118628c, l3Var.f118692y ? 1 : 2);
    }
}
