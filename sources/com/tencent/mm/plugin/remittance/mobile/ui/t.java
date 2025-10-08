package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class t extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ v f147410d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar) {
        super(false);
        this.f147410d = vVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        x xVar = this.f147410d.f147421m;
        if (xVar != null) {
            ((l) xVar).onClick(view);
        }
    }
}
