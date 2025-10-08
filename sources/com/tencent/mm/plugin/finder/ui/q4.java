package com.tencent.mm.plugin.finder.ui;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class q4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderCropAvatarUI f121994d;

    public q4(FinderCropAvatarUI finderCropAvatarUI) {
        this.f121994d = finderCropAvatarUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        int iD1;
        int iD12;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderCropAvatarUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderCropAvatarUI finderCropAvatarUI = this.f121994d;
        com.tencent.mm.sdk.platformtools.x3.i(finderCropAvatarUI.D, 300L);
        y10.n0 n0Var = new y10.n0();
        int i16 = finderCropAvatarUI.f120874w;
        boolean z16 = true;
        if (i16 == 1) {
            n0Var.f428722g = ((Number) ((oh5.n) a20.f119088k).getValue()).intValue();
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("FinderHeadCompressPicLevel");
            if (strD != null && strD.length() != 0) {
                z16 = false;
            }
            if (z16) {
                iD12 = 90;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("FinderConfig", "FinderHeadCompressPicLevel=" + strD, null);
                kotlin.jvm.internal.o.d(strD);
                iD12 = com.tencent.mm.sdk.platformtools.x8.D1(wk5.n0.q0(strD).toString(), 0);
            }
            n0Var.f428721f = iD12;
            n0Var.f428720e = a20.f119103l;
            n0Var.f428719d = a20.f119118m;
        } else if (i16 == 2) {
            a20 a20Var = a20.f118939a;
            String strD2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("FinderProfileBgImgCompressPicLevel");
            if (strD2 != null && strD2.length() != 0) {
                z16 = false;
            }
            if (z16) {
                iD1 = 70;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("FinderConfig", "FinderProfileBgImgCompressPicLevel=" + strD2, null);
                kotlin.jvm.internal.o.d(strD2);
                iD1 = com.tencent.mm.sdk.platformtools.x8.D1(wk5.n0.q0(strD2).toString(), 0);
            }
            n0Var.f428721f = iD1;
            n0Var.f428720e = a20Var.s();
            n0Var.f428719d = a20Var.r();
        }
        n0Var.a(com.tencent.mm.plugin.finder.assist.j9.f96809j);
        String str = finderCropAvatarUI.f120870s;
        if (str == null) {
            str = "default_finder_crop_photo.tmp";
        }
        n0Var.f428717b = str;
        String str2 = n0Var.f428716a + n0Var.f428717b;
        vc5.g.c(finderCropAvatarUI.f120868q, "resultPath=" + str2 + " size: " + (com.tencent.mm.vfs.w6.l(finderCropAvatarUI.f120869r) / 1024));
        WxMediaCropLayout wxMediaCropLayout = finderCropAvatarUI.f120871t;
        if (wxMediaCropLayout == null) {
            kotlin.jvm.internal.o.o("roundCropLayout");
            throw null;
        }
        pt2.s0 currentCropInfo = wxMediaCropLayout.getCurrentCropInfo();
        ((x10.y) ((y10.q0) bv4.n0.c(y10.q0.class))).getClass();
        lt2.h hVar = new lt2.h(n0Var);
        String str3 = finderCropAvatarUI.f120869r;
        kotlin.jvm.internal.o.d(str3);
        Matrix matrix = currentCropInfo.f330687d;
        Matrix matrix2 = currentCropInfo.f330686c;
        matrix.set(matrix2);
        Rect rect = currentCropInfo.f330689f;
        matrix.postTranslate(0.0f, -rect.top);
        Objects.toString(matrix2);
        Objects.toString(matrix);
        Objects.toString(rect);
        y10.p0.a(hVar, str3, 1, matrix, currentCropInfo.f330689f, currentCropInfo.f330692i, currentCropInfo.f330691h, 0, false, new p4(finderCropAvatarUI, str2), 128, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderCropAvatarUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
