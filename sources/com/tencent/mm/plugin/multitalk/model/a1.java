package com.tencent.mm.plugin.multitalk.model;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.widget.BaseSmallView;

/* loaded from: classes13.dex */
public class a1 implements com.tencent.mm.plugin.voip.ui.e {

    /* renamed from: a */
    public final /* synthetic */ b1 f141073a;

    public a1(b1 b1Var) {
        this.f141073a = b1Var;
    }

    @Override // com.tencent.mm.plugin.voip.ui.e
    public boolean a() {
        b1 b1Var = this.f141073a;
        return b1Var.f141084f.y() || b1Var.f141084f.z();
    }

    @Override // com.tencent.mm.plugin.voip.ui.e
    public void b() {
        this.f141073a.f141084f.f141367r1 = false;
    }

    @Override // com.tencent.mm.plugin.voip.ui.e
    public void c(Intent intent, BaseSmallView baseSmallView) {
        b1 b1Var = this.f141073a;
        if (!b1Var.f141084f.z()) {
            baseSmallView.k(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h3d));
        } else {
            int i16 = b1Var.f141084f.f141377x;
            baseSmallView.l(String.format("%02d:%02d", Integer.valueOf(i16 / 60), Integer.valueOf(i16 % 60)));
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.e
    public void d() {
        String strE = o2.e(e3.sa().f141370t);
        boolean zB = e3.sa().B();
        b1 b1Var = this.f141073a;
        boolean z16 = b1Var.f141083e;
        if (zB && z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12917, strE, 2, 1);
        } else if (zB) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12917, strE, 2, 2);
        } else if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12917, strE, 1, 1);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12917, strE, 1, 2);
        }
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.h2d, 0).show();
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).m(43, b1Var.f141082d, false);
        v0 v0Var = b1Var.f141084f;
        z zVar = v0Var.C;
        if (zVar != null) {
            zVar.k2();
        }
        v0Var.c(true);
        v0Var.b();
    }
}
