package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;
import tw4.i;

/* loaded from: classes6.dex */
public class CustomScrollView extends ScrollView {

    /* renamed from: d, reason: collision with root package name */
    public i f185632d;

    public CustomScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public void onScrollChanged(int i16, int i17, int i18, int i19) {
        super.onScrollChanged(i16, i17, i18, i19);
        i iVar = this.f185632d;
        if (iVar != null) {
            iVar.a(this, i16, i17, i18, i19);
        }
    }

    public void setOnScrollChangeListener(i iVar) {
        this.f185632d = iVar;
    }

    public CustomScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
