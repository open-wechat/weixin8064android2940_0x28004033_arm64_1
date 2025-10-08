package com.tencent.mm.plugin.finder.view;

import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes.dex */
public final class fm implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ View f124206d;

    /* renamed from: e */
    public final /* synthetic */ om f124207e;

    /* renamed from: f */
    public final /* synthetic */ MMEditText f124208f;

    public fm(View view, om omVar, MMEditText mMEditText) {
        this.f124206d = view;
        this.f124207e = omVar;
        this.f124208f = mMEditText;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 6 || !((Button) this.f124206d.findViewById(R.id.b2z)).isEnabled()) {
            return false;
        }
        ((em) this.f124207e.f124769e).d(Integer.parseInt(this.f124208f.getText().toString()));
        return false;
    }
}
