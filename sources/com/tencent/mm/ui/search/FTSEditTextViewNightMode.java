package com.tencent.mm.ui.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class FTSEditTextViewNightMode extends FTSEditTextView {
    public FTSEditTextViewNightMode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.ui.search.FTSEditTextView
    public void i(int i16) {
        LayoutInflater.from(getContext()).inflate(R.layout.f45172bc5, (ViewGroup) this, true);
    }

    public FTSEditTextViewNightMode(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
