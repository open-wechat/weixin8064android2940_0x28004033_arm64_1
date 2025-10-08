package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.view.MenuItem;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mars.cdn.CdnLogic;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class f1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f111739d;

    public f1(i1 i1Var) {
        this.f111739d = i1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        int itemId = menuItem.getItemId();
        i1 i1Var = this.f111739d;
        if (itemId == 1) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            Activity activity = i1Var.f112032d;
            ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
            String str = com.tencent.mm.plugin.finder.assist.j9.f96809j;
            String str2 = "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
            ((i70.e) oVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.k(activity, str, str2, CdnLogic.kMediaTypeBeatificFile);
            i1Var.a(1);
            return;
        }
        if (itemId == 2) {
            j70.o oVar2 = (j70.o) bv4.n0.c(j70.o.class);
            Activity activity2 = i1Var.f112032d;
            ((i70.e) oVar2).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.c(activity2, 10010, 1, 28, 1, false, null);
            i1Var.a(2);
            return;
        }
        if (itemId != 3) {
            return;
        }
        if (i1Var.f112040o.length() > 0) {
            xd2.g.f422657a.a(i1Var.f112041p);
            String str3 = i1Var.f112040o;
            i1Var.b(str3, str3, i1Var.f112041p);
            i1Var.a(9);
        }
    }
}
