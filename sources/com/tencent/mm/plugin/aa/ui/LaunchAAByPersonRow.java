package com.tencent.mm.plugin.aa.ui;

import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes.dex */
public class LaunchAAByPersonRow extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public WalletFormView f68319d;

    public LaunchAAByPersonRow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public final void a() {
        View.inflate(getContext(), R.layout.bnk, this);
        this.f68319d = (WalletFormView) findViewById(R.id.hth);
    }

    public WalletFormView getAmountEditView() {
        return this.f68319d;
    }

    public double getMoneyAmount() {
        String string = this.f68319d.getText().toString();
        if (x8.K0(string) || "".equals(string)) {
            return 0.0d;
        }
        return x8.F(string, 0.0d);
    }

    public String getUsername() {
        return null;
    }

    public void setAmountTextChangeWatcher(TextWatcher textWatcher) {
        if (textWatcher != null) {
            this.f68319d.b(textWatcher);
        }
    }

    public LaunchAAByPersonRow(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }
}
