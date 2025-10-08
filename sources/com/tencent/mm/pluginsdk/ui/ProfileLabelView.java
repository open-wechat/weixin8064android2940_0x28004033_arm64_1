package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class ProfileLabelView extends ProfileItemView {
    public ProfileLabelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ProfileItemView
    public void a() {
        setClickable(true);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ProfileItemView
    public int getLayout() {
        return R.layout.caz;
    }

    public ProfileLabelView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
