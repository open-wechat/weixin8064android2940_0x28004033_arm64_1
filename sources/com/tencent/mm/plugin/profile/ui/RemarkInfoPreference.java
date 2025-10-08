package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes.dex */
public class RemarkInfoPreference extends Preference {
    public TextView K;
    public TextView L;
    public final MMActivity M;

    public RemarkInfoPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.M = (MMActivity) context;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        this.K = (TextView) view.findViewById(R.id.obc);
        this.L = (TextView) view.findViewById(R.id.ns9);
        ((ImageView) view.findViewById(R.id.h9o)).setVisibility(8);
        TextView textView = this.K;
        if (textView != null) {
            textView.setText((CharSequence) null);
        }
        TextView textView2 = this.L;
        if (textView2 != null) {
            textView2.setText((CharSequence) null);
        }
        super.F(view);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.bzx, viewGroup2);
        return viewG;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public CharSequence y() {
        return this.L.getText().toString();
    }

    public RemarkInfoPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = R.layout.byv;
        this.H = R.layout.f45315c10;
    }
}
