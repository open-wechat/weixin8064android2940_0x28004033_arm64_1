package com.tencent.mm.plugin.wallet.pwd.ui;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public class x implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f169094d;

    public x(z zVar) {
        this.f169094d = zVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        z zVar = this.f169094d;
        g4Var.d(1, zVar.f169110d.getContext().getResources().getColor(R.color.f35373ac), zVar.f169110d.getString(R.string.ktq));
    }
}
