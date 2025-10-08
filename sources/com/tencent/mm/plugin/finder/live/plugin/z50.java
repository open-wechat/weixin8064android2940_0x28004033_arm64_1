package com.tencent.mm.plugin.finder.live.plugin;

import android.widget.TextView;

/* loaded from: classes3.dex */
public final class z50 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ a60 f109219d;

    public z50(a60 a60Var) {
        this.f109219d = a60Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        a60 a60Var = this.f109219d;
        int i16 = a60Var.f105934v;
        a60Var.getClass();
        if (i16 > 0) {
            TextView textView = a60Var.f105932t;
            textView.setVisibility(0);
            textView.setText(String.valueOf(a60Var.f105934v));
            a60Var.f105934v--;
            return true;
        }
        a60Var.getClass();
        com.tencent.mm.plugin.finder.assist.u8.c(com.tencent.mm.plugin.finder.assist.u8.f97112a, com.tencent.mm.plugin.finder.assist.y8.f97231w.f97187b, null, false, false, 14, null);
        ((kotlinx.coroutines.flow.g3) ((zd2.v0) a60Var.S0().a(zd2.v0.class)).f444237v5).i(Boolean.TRUE);
        qp2.f fVar = a60Var.f105933u;
        if (fVar != null) {
            fVar.a();
        }
        a60Var.f105932t.setVisibility(8);
        a60Var.f105931s.setVisibility(8);
        return false;
    }
}
