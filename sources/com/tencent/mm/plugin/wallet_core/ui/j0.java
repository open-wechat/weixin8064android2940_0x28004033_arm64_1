package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class j0 implements a4 {

    /* renamed from: a */
    public final /* synthetic */ k0 f170319a;

    public j0(k0 k0Var) {
        this.f170319a = k0Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.a4
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f170319a.R;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
