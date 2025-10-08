package com.tencent.mm.plugin.finder.live.widget;

import android.view.MenuItem;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class io implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ so f112109d;

    public io(so soVar) {
        this.f112109d = soVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String strL;
        b32.s1 s1VarB;
        String str;
        int itemId = menuItem.getItemId();
        so soVar = this.f112109d;
        if (itemId == 1) {
            MMActivity mMActivityA3 = soVar.A3();
            if (mMActivityA3 != null) {
                j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                x52.nl nlVar = x52.nl.f420402a;
                if (((Number) ((o32.g) ((oh5.n) x52.nl.N5).getValue()).p()).intValue() == 0) {
                    strL = vj0.b.L();
                } else {
                    ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
                    strL = com.tencent.mm.plugin.finder.assist.j9.f96809j;
                }
                String str2 = "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
                ((i70.e) oVar).getClass();
                com.tencent.mm.pluginsdk.ui.tools.g7.k(mMActivityA3, strL, str2, CdnLogic.kMediaTypeBeatificFile);
            }
            soVar.Q3(1);
            return;
        }
        if (itemId == 2) {
            MMActivity mMActivityA32 = soVar.A3();
            if (mMActivityA32 != null) {
                ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
                com.tencent.mm.pluginsdk.ui.tools.g7.c(mMActivityA32, 10010, 1, 28, 1, false, null);
            }
            soVar.Q3(2);
            return;
        }
        if (itemId != 3 || (s1VarB = b32.h.f11556a.b(np2.c.e(soVar.B3()))) == null || (str = s1VarB.field_avatarUrl) == null) {
            return;
        }
        if (!(str.length() > 0)) {
            str = null;
        }
        if (str != null) {
            if (com.tencent.mm.vfs.w6.k(soVar.P3())) {
                com.tencent.mm.vfs.w6.h(soVar.P3());
            }
            so.O3(soVar, str);
            soVar.Q3(9);
        }
    }
}
