package com.tencent.mm.plugin.choosemsgfile.ui;

import android.view.MenuItem;
import bv4.n0;
import gg5.t0;
import tw4.t4;

/* loaded from: classes6.dex */
public class l implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f90244d;

    public l(m mVar) {
        this.f90244d = mVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        m mVar = this.f90244d;
        if (itemId == 0) {
            t0.j(mVar.f90245a.f90198f);
            oc0.r rVar = (oc0.r) n0.c(oc0.r.class);
            ChooseMsgFileShowUI chooseMsgFileShowUI = mVar.f90245a;
            String str = chooseMsgFileShowUI.f90197e;
            String str2 = chooseMsgFileShowUI.f90200h;
            String str3 = chooseMsgFileShowUI.f90198f;
            ((nc0.u) rVar).getClass();
            com.tencent.mm.xwebutil.i.f(chooseMsgFileShowUI, str, str2, str3, 0L, "", false);
            return;
        }
        if (itemId == 1) {
            t0.i(mVar.f90245a.f90198f);
            bs.v vVar = (bs.v) n0.c(bs.v.class);
            ChooseMsgFileShowUI chooseMsgFileShowUI2 = mVar.f90245a;
            String str4 = chooseMsgFileShowUI2.f90197e;
            String str5 = chooseMsgFileShowUI2.f90198f;
            ((as.a) vVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.f.o(chooseMsgFileShowUI2, str4, str5, 8);
            return;
        }
        if (itemId == 2) {
            mVar.f90245a.f90203n.B(false);
            return;
        }
        if (itemId == 3) {
            mVar.f90245a.f90203n.B(true);
        } else {
            if (itemId != 4) {
                return;
            }
            n70.b0 b0Var = (n70.b0) n0.c(n70.b0.class);
            ChooseMsgFileShowUI chooseMsgFileShowUI3 = mVar.f90245a;
            ((m70.g) b0Var).da(chooseMsgFileShowUI3, chooseMsgFileShowUI3.f90197e, new k(this));
        }
    }
}
