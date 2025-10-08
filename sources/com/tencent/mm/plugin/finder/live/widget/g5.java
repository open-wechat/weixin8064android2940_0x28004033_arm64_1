package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class g5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j5 f111877d;

    public g5(j5 j5Var) {
        this.f111877d = j5Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        j5 j5Var = this.f111877d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = j5Var.f112170r;
        if (i1Var != null) {
            i1Var.o(null);
        }
        g4Var.clear();
        ViewGroup viewGroup = j5Var.f112159d;
        g4Var.d(0, viewGroup.getContext().getResources().getColor(R.color.f36152wd), ((zd2.d4) j5Var.f112161f.P0(zd2.d4.class)).C == 5 ? viewGroup.getContext().getResources().getString(R.string.dmy) : viewGroup.getContext().getResources().getString(R.string.f47498dn1));
    }
}
