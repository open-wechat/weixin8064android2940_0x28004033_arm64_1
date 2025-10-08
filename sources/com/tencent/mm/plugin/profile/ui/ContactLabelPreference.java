package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMSingelLinePanel;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ContactLabelPreference extends Preference {
    public MMSingelLinePanel K;
    public TextView L;
    public final ArrayList M;

    public ContactLabelPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        ArrayList arrayList;
        this.L = (TextView) view.findViewById(R.id.obc);
        MMSingelLinePanel mMSingelLinePanel = (MMSingelLinePanel) view.findViewById(R.id.cee);
        this.K = mMSingelLinePanel;
        mMSingelLinePanel.setSingleLine(true);
        MMSingelLinePanel mMSingelLinePanel2 = this.K;
        mMSingelLinePanel2.f185983m = false;
        mMSingelLinePanel2.k(false);
        TextView textView = this.L;
        if (textView != null) {
            textView.setText((CharSequence) null);
        }
        if (this.K != null && (arrayList = this.M) != null && arrayList.size() > 0) {
            this.K.r(arrayList, arrayList);
        }
        super.F(view);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.bzm, viewGroup2);
        return viewG;
    }

    public ContactLabelPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.M = new ArrayList();
        this.G = R.layout.byv;
    }
}
