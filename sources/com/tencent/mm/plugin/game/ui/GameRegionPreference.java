package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes9.dex */
public class GameRegionPreference extends Preference {
    public p5 K;

    public GameRegionPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        p5 p5Var;
        super.F(view);
        TextView textView = (TextView) view.findViewById(R.id.ls9);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.nh8);
        if (textView == null || checkBox == null || (p5Var = this.K) == null) {
            return;
        }
        textView.setText(com.tencent.mm.plugin.game.model.f.i(p5Var));
        checkBox.setChecked(this.K.f133266e);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.bhh, viewGroup2);
        return viewG;
    }

    public GameRegionPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = R.layout.byv;
    }
}
