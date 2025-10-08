package com.tencent.mm.ui.base.preference;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes9.dex */
public class CheckBoxPreference extends Preference {
    public boolean K;
    public MMSwitchBtn L;
    public TextView M;
    public int N;
    public String P;
    public int Q;
    public View R;
    public View.OnClickListener S;
    public TextView T;
    public d U;
    public final boolean V;

    public CheckBoxPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        M(8);
        this.R = view;
        this.T = (TextView) view.findViewById(R.id.summary);
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) view.findViewById(com.tencent.mm.R.id.btf);
        this.L = mMSwitchBtn;
        mMSwitchBtn.setRemoveAnimateEndPost(this.V);
        this.L.setSwitchListener(new c(this));
        this.L.setCheck(this.K);
        this.M = (TextView) view.findViewById(com.tencent.mm.R.id.o_v);
        X(this.P, this.N);
        Y(this.Q);
        a0();
        d dVar = this.U;
        if (dVar != null) {
            dVar.a(view);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(com.tencent.mm.R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(this.f186180d, T(), viewGroup2);
        this.R = viewG;
        View.OnClickListener onClickListener = this.S;
        if (onClickListener != null) {
            viewG.setOnClickListener(onClickListener);
        }
        return this.R;
    }

    public int T() {
        return com.tencent.mm.R.layout.f45318c13;
    }

    public boolean V() {
        MMSwitchBtn mMSwitchBtn = this.L;
        return mMSwitchBtn != null ? mMSwitchBtn.f197967x : this.K;
    }

    public void W(boolean z16) {
        this.K = z16;
    }

    public void X(String str, int i16) {
        this.N = i16;
        this.P = str;
        TextView textView = this.M;
        if (textView != null) {
            if (i16 > 0) {
                textView.setBackgroundResource(i16);
            }
            if (TextUtils.isEmpty(this.P)) {
                return;
            }
            this.M.setText(this.P);
        }
    }

    public void Y(int i16) {
        this.Q = i16;
        TextView textView = this.M;
        if (textView != null) {
            textView.setVisibility(i16);
        }
    }

    public void Z(boolean z16) {
        MMSwitchBtn mMSwitchBtn = this.L;
        if (mMSwitchBtn != null) {
            this.K = z16;
            mMSwitchBtn.setCheck(z16);
        }
    }

    public final void a0() {
        if (this.L == null || this.R == null) {
            return;
        }
        if (D()) {
            this.L.setEnabled(true);
            ((TextView) this.R.findViewById(R.id.title)).setTextColor(this.R.getResources().getColor(com.tencent.mm.R.color.a0c));
        } else {
            this.L.setEnabled(false);
            ((TextView) this.R.findViewById(R.id.title)).setTextColor(this.R.getResources().getColor(com.tencent.mm.R.color.f35727k4));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public String w() {
        return V() ? "1" : "0";
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public int x() {
        return 1;
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = false;
        this.N = -1;
        this.P = "";
        this.Q = 8;
        this.V = false;
        this.G = com.tencent.mm.R.layout.byv;
        this.V = context.obtainStyledAttributes(attributeSet, s55.a.f352100b).getBoolean(0, false);
    }
}
