package com.tencent.mm.ui.widget.cedit.edit;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;

/* loaded from: classes10.dex */
public class AdaptEditText extends AppCompatEditText {
    public AdaptEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public boolean hasFocus() {
        return true;
    }

    public AdaptEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }

    public AdaptEditText(Context context) {
        super(context, null);
    }
}
