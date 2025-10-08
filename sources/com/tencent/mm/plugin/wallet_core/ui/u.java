package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes7.dex */
public class u extends Preference {
    public u(l lVar, Context context) {
        super(context);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        if (this.f186182f != null) {
            view.setOnClickListener(new t(this));
        }
    }
}
