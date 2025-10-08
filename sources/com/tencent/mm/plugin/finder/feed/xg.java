package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes3.dex */
public final class xg implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp2.m4 f105216d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pp2.m4 f105217e;

    public xg(pp2.m4 m4Var, pp2.m4 m4Var2) {
        this.f105216d = m4Var;
        this.f105217e = m4Var2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        int i16 = ah.f100399c;
        if (i16 == 0) {
            this.f105216d.a(Integer.valueOf(i16));
        } else {
            this.f105217e.a(Integer.valueOf(i16));
        }
        ah.f100398b = null;
    }
}
