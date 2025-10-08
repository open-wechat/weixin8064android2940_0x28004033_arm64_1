package com.tencent.mm.plugin.choosemsgfile.ui;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public class j implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f90242d;

    public j(m mVar) {
        this.f90242d = mVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        m mVar = this.f90242d;
        g4Var.f(0, mVar.f90245a.getString(R.string.f48634i24));
        g4Var.f(3, mVar.f90245a.getString(R.string.cfd));
        g4Var.f(1, mVar.f90245a.getString(R.string.f46868b74));
        g4Var.f(4, mVar.f90245a.getString(R.string.f47104c60));
    }
}
