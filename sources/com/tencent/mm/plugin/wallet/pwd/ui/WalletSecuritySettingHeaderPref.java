package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.oj;

/* loaded from: classes10.dex */
public class WalletSecuritySettingHeaderPref extends Preference {
    public final MMActivity K;
    public TextView L;
    public TextView M;
    public TextView N;
    public ImageView P;
    public String Q;
    public String R;
    public String S;
    public View.OnClickListener T;
    public View.OnClickListener U;

    public WalletSecuritySettingHeaderPref(Context context) {
        this(context, null);
        this.K = (MMActivity) context;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2;
        super.F(view);
        TextView textView = (TextView) view.findViewById(R.id.j8i);
        this.L = textView;
        oj.o0(textView.getPaint(), 0.8f);
        this.M = (TextView) view.findViewById(R.id.cu2);
        this.N = (TextView) view.findViewById(R.id.cwp);
        this.P = (ImageView) view.findViewById(R.id.pey);
        T();
        TextView textView2 = this.N;
        if (textView2 != null && (onClickListener2 = this.T) != null) {
            textView2.setOnClickListener(onClickListener2);
        }
        ImageView imageView = this.P;
        if (imageView == null || (onClickListener = this.U) == null) {
            return;
        }
        imageView.setOnClickListener(onClickListener);
    }

    public final void T() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        if (!x8.K0(this.Q) && (textView4 = this.L) != null) {
            textView4.setText(this.Q);
            this.L.setVisibility(0);
        }
        if (!x8.K0(this.R) && (textView3 = this.M) != null) {
            textView3.setText(this.R);
            this.M.setVisibility(0);
        }
        if (!x8.K0(this.S) && (textView2 = this.N) != null) {
            textView2.setText(this.S);
            this.N.setVisibility(0);
        }
        if (!x8.K0(this.S) || (textView = this.N) == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public WalletSecuritySettingHeaderPref(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.K = (MMActivity) context;
    }

    public WalletSecuritySettingHeaderPref(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.T = null;
        this.U = null;
        this.K = (MMActivity) context;
        this.G = R.layout.d87;
    }
}
