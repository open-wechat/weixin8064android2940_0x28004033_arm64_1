package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.base.preference.Preference;
import wq4.g86;
import wq4.z76;

/* loaded from: classes7.dex */
public class c0 extends Preference {
    public final /* synthetic */ g86 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(x xVar, Context context, g86 g86Var) {
        super(context);
        this.K = g86Var;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27779, 1, ((z76) this.K.f399719d.get(0)).f415806f, 0, 0);
        if (this.f186182f != null) {
            view.setOnClickListener(new b0(this));
        }
    }
}
