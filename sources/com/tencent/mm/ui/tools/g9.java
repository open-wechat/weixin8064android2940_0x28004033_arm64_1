package com.tencent.mm.ui.tools;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class g9 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197141d;

    public g9(ShowImageUI showImageUI) {
        this.f197141d = showImageUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.add(0, 2, 0, this.f197141d.getString(R.string.nay));
    }
}
