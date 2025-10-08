package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class InputPreference extends Preference {
    public EditText K;
    public Button L;
    public final View.OnClickListener M;
    public final TextView.OnEditorActionListener N;

    public InputPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        EditText editText = (EditText) view.findViewById(R.id.d98);
        this.K = editText;
        editText.setHint((CharSequence) null);
        this.K.setOnEditorActionListener(this.N);
        Button button = (Button) view.findViewById(R.id.b2z);
        this.L = button;
        button.setText((CharSequence) null);
        this.L.setOnClickListener(this.M);
    }

    public InputPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.M = new u(this);
        this.N = new v(this);
    }
}
