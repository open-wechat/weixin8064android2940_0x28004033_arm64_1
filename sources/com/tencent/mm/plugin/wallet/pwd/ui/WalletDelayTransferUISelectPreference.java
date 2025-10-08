package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public class WalletDelayTransferUISelectPreference extends Preference {
    public View K;
    public boolean L;

    public WalletDelayTransferUISelectPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = R.layout.byv;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        M(8);
        TextView textView = (TextView) view.findViewById(android.R.id.title);
        String text = textView != null ? textView.getText() : "";
        if (this.L) {
            view.setContentDescription(((Object) text) + " " + ((Object) view.getContext().getText(R.string.kkw)));
        } else {
            view.setContentDescription(((Object) text) + " " + ((Object) view.getContext().getText(R.string.kkx)));
        }
        ((WeImageView) view.findViewById(R.id.nh8)).setVisibility(this.L ? 0 : 8);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        viewGroup2.setPadding(0, 0, 0, 0);
        ((ViewGroup) viewG.findViewById(R.id.f42954m43)).setPadding(0, 0, 0, 0);
        View.inflate(this.f186180d, R.layout.c0w, viewGroup2);
        this.K = viewG;
        return viewG;
    }

    public WalletDelayTransferUISelectPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public WalletDelayTransferUISelectPreference(Context context) {
        super(context);
    }
}
