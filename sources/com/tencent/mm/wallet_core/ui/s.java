package com.tencent.mm.wallet_core.ui;

import android.view.View;
import tw4.d5;

/* loaded from: classes7.dex */
public class s extends z1 {

    /* renamed from: d */
    public final /* synthetic */ w f200867d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(w wVar) {
        super(false);
        this.f200867d = wVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        w wVar = this.f200867d;
        d5 d5Var = wVar.f200895h;
        if (d5Var == null || !d5Var.isShowing()) {
            return;
        }
        wVar.f200895h.dismiss();
    }
}
