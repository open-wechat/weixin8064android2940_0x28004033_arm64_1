package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;

/* loaded from: classes3.dex */
public class MMKeyboardUperView extends ScrollView {

    /* renamed from: d, reason: collision with root package name */
    public View f69169d;

    public MMKeyboardUperView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }

    public void setupUperView(View view) {
        this.f69169d = view;
    }

    public MMKeyboardUperView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
