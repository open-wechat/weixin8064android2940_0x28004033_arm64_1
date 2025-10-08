package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class u3 implements i40.f0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f192771a;

    /* renamed from: b */
    public final /* synthetic */ nx4.c f192772b;

    public u3(com.tencent.mm.ui.widget.dialog.r3 r3Var, nx4.c cVar) {
        this.f192771a = r3Var;
        this.f192772b = cVar;
    }

    @Override // i40.f0
    public void fail() {
        tw4.u7.makeText(this.f192772b.g(), R.string.ggb, 0).show();
        this.f192771a.cancel();
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1293L, 32L, 1L);
        this.f192771a.cancel();
    }
}
