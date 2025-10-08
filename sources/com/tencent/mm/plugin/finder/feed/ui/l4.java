package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes.dex */
public final class l4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGalleryUI f104497d;

    public l4(FinderGalleryUI finderGalleryUI) {
        this.f104497d = finderGalleryUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            g4Var.a(1001, R.string.f46378u4);
            g4Var.a(1002, R.string.f46386uc);
        }
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        FinderGalleryUI finderGalleryUI = this.f104497d;
        AppCompatActivity context = finderGalleryUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        fk2.f3.Ma(f3Var, 0, "post_acionsheet_camera", "", jzVar != null ? jzVar.J3() : null, null, 16, null);
        bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        fk2.f3 f3Var2 = (fk2.f3) mVarC2;
        AppCompatActivity context2 = finderGalleryUI.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
        fk2.f3.Ma(f3Var2, 0, "post_actionsheet_album", "", jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
    }
}
