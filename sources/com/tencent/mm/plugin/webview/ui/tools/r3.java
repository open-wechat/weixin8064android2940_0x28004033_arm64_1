package com.tencent.mm.plugin.webview.ui.tools;

import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import java.util.List;

/* loaded from: classes6.dex */
public final class r3 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ w3 f176648d;

    /* renamed from: e */
    public final /* synthetic */ int f176649e;

    /* renamed from: f */
    public final /* synthetic */ List f176650f;

    /* renamed from: g */
    public final /* synthetic */ List f176651g;

    public r3(w3 w3Var, int i16, List list, List list2) {
        this.f176648d = w3Var;
        this.f176649e = i16;
        this.f176650f = list;
        this.f176651g = list2;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        int i16;
        w3 w3Var = this.f176648d;
        a6 a6VarF = w3Var.f();
        if (!(a6VarF != null && a6VarF.d()) && (i16 = this.f176649e) >= 0) {
            List list = this.f176650f;
            if (i16 >= list.size()) {
                return;
            }
            if (i16 == 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(480L, 0L, 1L, false);
            }
            g4Var.clear();
            List<yt.a> list2 = ((yt.b) list.get(i16)).f439239b;
            if (true ^ list2.isEmpty()) {
                for (yt.a aVar : list2) {
                    int i17 = aVar.f439225b;
                    if (i17 != 0) {
                        boolean z16 = aVar.f439233j;
                        String str = aVar.f439226c;
                        boolean z17 = aVar.f439230g;
                        int i18 = aVar.f439227d;
                        Integer num = aVar.f439229f;
                        if (!z16 || i18 == 0 || num == null) {
                            Drawable drawable = aVar.f439228e;
                            if (drawable != null) {
                                g4Var.r(i17, str, "", drawable, num != null ? num.intValue() : 0, z17);
                            } else if (i18 != 0) {
                                if (num != null) {
                                    g4Var.j(i17, str, i18, num.intValue(), z17);
                                } else {
                                    g4Var.l(i17, str, i18, z17);
                                }
                            }
                        } else {
                            g4Var.k(i17, str, i18, num.intValue(), z16, false);
                        }
                    }
                }
            }
            a6 a6VarF2 = w3Var.f();
            if (a6VarF2 != null) {
                a6VarF2.t(w3Var.f176818b, g4Var);
            }
            w3Var.getClass();
            int size = g4Var.size();
            for (int i19 = 0; i19 < size; i19++) {
                MenuItem item = g4Var.getItem(i19);
                kotlin.jvm.internal.o.e(item, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
                ((tw4.h4) item).G = new u3(this.f176651g, w3Var);
            }
        }
    }
}
