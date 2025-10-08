package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.tencent.mm.R;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class ChoicePreference extends Preference {
    public RadioGroup K;
    public final HashMap L;
    public String M;
    public int N;
    public CharSequence[] P;
    public CharSequence[] Q;
    public q0 R;

    public ChoicePreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        RadioGroup radioGroup = this.K;
        if (radioGroup != null) {
            radioGroup.check(this.N);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.bzc, viewGroup2);
        this.K = (RadioGroup) viewG.findViewById(R.id.gtt);
        int i16 = 0;
        while (true) {
            CharSequence[] charSequenceArr = this.Q;
            if (i16 >= charSequenceArr.length) {
                this.K.setOnCheckedChangeListener(new f(this));
                return viewG;
            }
            e eVar = (e) this.L.get(charSequenceArr[i16]);
            if (eVar != null) {
                int i17 = eVar.f186207b;
                CharSequence charSequence = eVar.f186206a;
                if (i16 == 0) {
                    RadioButton radioButton = (RadioButton) layoutInflater.inflate(R.layout.by7, (ViewGroup) null);
                    radioButton.setText(charSequence);
                    radioButton.setId(i17);
                    this.K.addView(radioButton);
                } else if (i16 == this.Q.length - 1) {
                    RadioButton radioButton2 = (RadioButton) layoutInflater.inflate(R.layout.by9, (ViewGroup) null);
                    radioButton2.setText(charSequence);
                    radioButton2.setId(i17);
                    this.K.addView(radioButton2);
                } else {
                    RadioButton radioButton3 = (RadioButton) layoutInflater.inflate(R.layout.by8, (ViewGroup) null);
                    radioButton3.setText(charSequence);
                    radioButton3.setId(i17);
                    this.K.addView(radioButton3);
                }
            }
            i16++;
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void L(q0 q0Var) {
        this.R = q0Var;
    }

    public void T(String str) {
        this.M = str;
        e eVar = (e) this.L.get(str);
        if (eVar == null) {
            this.N = -1;
        } else {
            this.N = eVar.f186207b;
        }
    }

    public ChoicePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChoicePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        HashMap map = new HashMap();
        this.L = map;
        this.N = -1;
        int i17 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.f261576f, i16, 0);
        this.P = typedArrayObtainStyledAttributes.getTextArray(0);
        this.Q = typedArrayObtainStyledAttributes.getTextArray(1);
        typedArrayObtainStyledAttributes.recycle();
        if (this.P == null) {
            this.P = new CharSequence[0];
        }
        if (this.Q == null) {
            this.Q = new CharSequence[0];
        }
        nh5.a.g("entries count different", this.P.length == this.Q.length);
        map.clear();
        while (true) {
            CharSequence[] charSequenceArr = this.Q;
            if (i17 >= charSequenceArr.length) {
                return;
            }
            CharSequence charSequence = charSequenceArr[i17];
            map.put(charSequence, new e(charSequence, this.P[i17], 1048576 + i17));
            i17++;
        }
    }
}
