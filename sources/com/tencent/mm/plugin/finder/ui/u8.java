package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import wq4.ac4;
import wq4.d24;

/* loaded from: classes.dex */
public final class u8 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShareProductUI f122148d;

    /* renamed from: e */
    public final /* synthetic */ d24 f122149e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f122150f;

    public u8(FinderLiveShareProductUI finderLiveShareProductUI, d24 d24Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f122148d = finderLiveShareProductUI;
        this.f122149e = d24Var;
        this.f122150f = i1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        FinderLiveShareProductUI finderLiveShareProductUI = this.f122148d;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            if (numValueOf != null && numValueOf.intValue() == 1) {
                finderLiveShareProductUI.setResult(1);
                finderLiveShareProductUI.finish();
            } else {
                d24 d24Var = this.f122149e;
                if (numValueOf != null && numValueOf.intValue() == 2) {
                    qp2.f fVarA = qp2.c.a(qp2.f.f338740d, this.f122148d, null, 0L, null, 14, null);
                    fVarA.a();
                    ac4 ac4Var = new ac4();
                    ac4Var.set(1, d24Var.getString(0));
                    ac4Var.set(2, Long.valueOf(com.tencent.mm.sdk.platformtools.d8.b(d24Var.getString(2))));
                    ac4Var.set(3, d24Var.getString(8));
                    ac4Var.set(5, d24Var.getString(27));
                    ma5.g gVarJ = ac4Var.d().j();
                    kotlin.jvm.internal.o.f(gVarJ, "run(...)");
                    ah0.v.S(gVarJ, new t8(fVarA, finderLiveShareProductUI));
                } else if (numValueOf != null && numValueOf.intValue() == 3) {
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    b32.a1 a1Var = b32.a1.f11528a;
                    AppCompatActivity context = finderLiveShareProductUI.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    String string = d24Var.getString(12);
                    String str = string == null ? "" : string;
                    String string2 = d24Var.getString(13);
                    a1Var.F(context, str, "", string2 == null ? "" : string2, "");
                }
            }
        }
        this.f122150f.t();
        finderLiveShareProductUI.finish();
    }
}
