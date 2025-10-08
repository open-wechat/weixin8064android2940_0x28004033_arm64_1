package com.tencent.mm.plugin.wallet.pwd.ui;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public class r implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f169047d;

    public r(t tVar) {
        this.f169047d = tVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        t tVar = this.f169047d;
        g4Var.d(1, tVar.f169056d.getContext().getResources().getColor(R.color.f35373ac), tVar.f169056d.getString(R.string.ktq));
    }
}
