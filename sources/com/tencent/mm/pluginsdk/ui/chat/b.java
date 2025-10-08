package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.az;

/* loaded from: classes7.dex */
public class b implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppGrid f179885d;

    public b(AppGrid appGrid) {
        this.f179885d = appGrid;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        AppGrid appGrid = this.f179885d;
        f fVar = appGrid.f179627d;
        int iA = ((m) fVar).a((appGrid.f179632i * appGrid.f179630g) + i16);
        appGrid.f179634n.getItem(i16);
        final m mVar = (m) fVar;
        if (iA == 0) {
            AppPanel appPanel = mVar.f180092a;
            if (!appPanel.A.f179833c.f180351a) {
                Context context = appPanel.f179648n;
                co.a.makeText(context, context.getString(R.string.b4r), 0).show();
            } else if (AppPanel.a(appPanel)) {
                AppPanel.b(appPanel);
            } else {
                j4 j4Var = appPanel.f179647m;
                if (j4Var == null || j4Var.a() == null || !((hx4.r) appPanel.f179647m.a().f315255c.a(hx4.r.class)).t()) {
                    ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                    if (pp4.u.h(appPanel.f179648n, "android.permission.CAMERA")) {
                        AppPanel.c(appPanel, true);
                    } else {
                        AppPanel.c(appPanel, false);
                    }
                } else {
                    ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
                    az.f125793a.c(appPanel.f179647m.a().g(), appPanel.f179647m.a().r(), 2, new di5.a() { // from class: com.tencent.mm.pluginsdk.ui.chat.m$$a
                        @Override // di5.a
                        public final Object invoke() {
                            m mVar2 = mVar;
                            mVar2.getClass();
                            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                            AppPanel appPanel2 = mVar2.f180092a;
                            ((g70.f) jVar).getClass();
                            if (pp4.u.h(appPanel2.f179648n, "android.permission.CAMERA")) {
                                AppPanel.c(appPanel2, true);
                                return null;
                            }
                            AppPanel.c(appPanel2, false);
                            return null;
                        }
                    });
                }
            }
        } else {
            mVar.getClass();
        }
        return true;
    }
}
