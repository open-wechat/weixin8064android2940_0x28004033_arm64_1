package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.oj;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class WalletBalancePrivacyMMHeaderPreference extends Preference {
    public String K;
    public final Map L;

    public WalletBalancePrivacyMMHeaderPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.L = new HashMap();
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        TextView textView = (TextView) view.findViewById(R.id.acr);
        if (!x8.K0(this.K)) {
            textView.setText(this.K);
        }
        oj.o0(textView.getPaint(), 0.8f);
    }

    public WalletBalancePrivacyMMHeaderPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = new HashMap();
    }

    public WalletBalancePrivacyMMHeaderPreference(Context context) {
        super(context);
        this.L = new HashMap();
    }
}
