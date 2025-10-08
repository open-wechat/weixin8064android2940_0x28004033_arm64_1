package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.content.Context;
import android.view.MenuItem;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;

/* loaded from: classes.dex */
public final class hu implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ku f112006d;

    public hu(ku kuVar) {
        this.f112006d = kuVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        ku kuVar = this.f112006d;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            Context context = kuVar.f111732d;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((i70.e) oVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.c((Activity) context, 10019, 1, 28, 1, false, null);
            return;
        }
        j70.o oVar2 = (j70.o) bv4.n0.c(j70.o.class);
        Context context2 = kuVar.f111732d;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
        ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
        String str = com.tencent.mm.plugin.finder.assist.j9.f96809j;
        String str2 = "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
        ((i70.e) oVar2).getClass();
        com.tencent.mm.pluginsdk.ui.tools.g7.k((Activity) context2, str, str2, 10020);
    }
}
