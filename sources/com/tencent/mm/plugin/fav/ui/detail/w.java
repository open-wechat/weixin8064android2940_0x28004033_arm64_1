package com.tencent.mm.plugin.fav.ui.detail;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import vz1.g4;
import wq4.zk0;

/* loaded from: classes13.dex */
public class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteFileDetailUI f95204d;

    public w(FavoriteFileDetailUI favoriteFileDetailUI) {
        this.f95204d = favoriteFileDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95204d;
        if (favoriteFileDetailUI.F.Q0()) {
            zk0 zk0Var = favoriteFileDetailUI.G;
            r4 r4Var = vz1.o1.f387406a;
            vz1.s1 s1VarB8 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(zk0Var.T);
            if (s1VarB8 != null && s1VarB8.field_status != 3) {
                s1VarB8.field_status = 2;
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().update(s1VarB8, "dataId");
                ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).I3(zk0Var.T);
            }
            vz1.s1 s1VarB82 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(vz1.o1.T(zk0Var.T));
            if (s1VarB82 != null && s1VarB82.field_status != 3) {
                s1VarB82.field_status = 2;
                ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().update(s1VarB82, "dataId");
                ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).I3(vz1.o1.T(zk0Var.T));
            }
            favoriteFileDetailUI.f95027p.setText(R.string.cb_);
        } else {
            vz1.d2 d2Var = favoriteFileDetailUI.F;
            r4 r4Var2 = vz1.o1.f387406a;
            if (d2Var.V0()) {
                Iterator it = d2Var.field_favProto.f410838f.iterator();
                while (it.hasNext()) {
                    zk0 zk0Var2 = (zk0) it.next();
                    vz1.s1 s1VarB83 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(zk0Var2.T);
                    if (s1VarB83 != null && s1VarB83.field_status != 3) {
                        s1VarB83.field_status = 2;
                        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().update(s1VarB83, "dataId");
                        ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).J3(zk0Var2.T);
                    }
                    vz1.s1 s1VarB84 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(vz1.o1.T(zk0Var2.T));
                    if (s1VarB84 != null && s1VarB84.field_status != 3) {
                        s1VarB84.field_status = 2;
                        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().update(s1VarB84, "dataId");
                        ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).J3(vz1.o1.T(zk0Var2.T));
                    }
                }
                vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(d2Var.field_localId);
                int i16 = d2VarV.field_itemStatus;
                if (i16 == 1) {
                    ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(3, d2VarV.field_localId);
                } else if (i16 == 4) {
                    ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(6, d2VarV.field_localId);
                } else if (i16 == 9) {
                    ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(11, d2VarV.field_localId);
                } else if (i16 == 12) {
                    ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(14, d2VarV.field_localId);
                } else if (i16 == 15) {
                    ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(16, d2VarV.field_localId);
                } else if (i16 == 17) {
                    ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().F2(18, d2VarV.field_localId);
                }
            } else {
                m2.e("MicroMsg.Fav.FavApiLogic", "pauseItemUpload, not uploading", null);
            }
            favoriteFileDetailUI.f95027p.setText(R.string.cba);
        }
        favoriteFileDetailUI.V6();
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
