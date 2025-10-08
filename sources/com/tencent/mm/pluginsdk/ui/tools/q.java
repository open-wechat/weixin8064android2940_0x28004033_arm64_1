package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import com.tencent.mm.R;
import qt2.a$$a;

/* loaded from: classes6.dex */
public class q implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ AppChooserUI f181388d;

    public q(AppChooserUI appChooserUI) {
        this.f181388d = appChooserUI;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 c2Var, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        AppChooserUI appChooserUI = this.f181388d;
        final com.tencent.mm.pluginsdk.ui.otherway.v vVar = (com.tencent.mm.pluginsdk.ui.otherway.v) appChooserUI.D.get(i16);
        ((kw.m) ((lw.h0) bv4.n0.c(lw.h0.class))).da(2, appChooserUI.A, vVar.f180592e.toString(), appChooserUI.H);
        if (!vVar.f180596i || vVar.f180591d == null) {
            if (vVar == appChooserUI.C) {
                if (!vVar.f180598n || vVar.f180597m) {
                    com.tencent.mm.pluginsdk.model.g3.q(appChooserUI.getContext(), null, null, null, Integer.toString(hashCode()), "OTHER_APP_OPEN", null);
                    return;
                }
                return;
            }
            return;
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(appChooserUI);
        r1Var.g(appChooserUI.getString(R.string.g_6));
        r1Var.a(true);
        r1Var.m(R.string.i4);
        r1Var.l(new com.tencent.mm.ui.widget.dialog.t1() { // from class: com.tencent.mm.pluginsdk.ui.tools.q$$a
            @Override // com.tencent.mm.ui.widget.dialog.t1
            public final void a(boolean z16, String str) {
                q qVar = this.f181389a;
                qVar.getClass();
                if (z16) {
                    String str2 = vVar.f180591d.activityInfo.packageName;
                    int i17 = AppChooserUI.f180896y0;
                    qVar.f181388d.O6(-1, str2, false);
                }
            }
        });
        r1Var.i(new a$$a());
        r1Var.o();
    }
}
