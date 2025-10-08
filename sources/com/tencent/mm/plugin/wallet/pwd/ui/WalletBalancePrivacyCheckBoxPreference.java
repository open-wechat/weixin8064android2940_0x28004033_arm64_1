package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes9.dex */
public class WalletBalancePrivacyCheckBoxPreference extends CheckBoxPreference {
    public boolean W;
    public MMSwitchBtn X;
    public View Y;

    public WalletBalancePrivacyCheckBoxPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.CheckBoxPreference, com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        M(8);
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) view.findViewById(R.id.btf);
        this.X = mMSwitchBtn;
        mMSwitchBtn.setSwitchListener(new c(this));
        this.X.setCheck(this.W);
        if (D()) {
            return;
        }
        this.X.setEnabled(false);
        ((TextView) view.findViewById(android.R.id.title)).setTextColor(view.getResources().getColor(R.color.f35727k4));
        ((TextView) view.findViewById(android.R.id.summary)).setTextColor(view.getResources().getColor(R.color.f35727k4));
    }

    @Override // com.tencent.mm.ui.base.preference.CheckBoxPreference, com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        this.Y = viewG;
        return viewG;
    }

    @Override // com.tencent.mm.ui.base.preference.CheckBoxPreference
    public int T() {
        return R.layout.f44277jl;
    }

    @Override // com.tencent.mm.ui.base.preference.CheckBoxPreference
    public boolean V() {
        MMSwitchBtn mMSwitchBtn = this.X;
        return mMSwitchBtn != null ? mMSwitchBtn.f197967x : this.W;
    }

    @Override // com.tencent.mm.ui.base.preference.CheckBoxPreference
    public void W(boolean z16) {
        this.W = z16;
    }

    @Override // com.tencent.mm.ui.base.preference.CheckBoxPreference
    public void X(String str, int i16) {
    }

    @Override // com.tencent.mm.ui.base.preference.CheckBoxPreference
    public void Y(int i16) {
    }

    @Override // com.tencent.mm.ui.base.preference.CheckBoxPreference
    public void Z(boolean z16) {
        MMSwitchBtn mMSwitchBtn = this.X;
        if (mMSwitchBtn != null) {
            this.W = z16;
            mMSwitchBtn.setCheck(z16);
        }
    }

    public WalletBalancePrivacyCheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WalletBalancePrivacyCheckBoxPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.W = false;
        this.G = R.layout.f44277jl;
    }
}
