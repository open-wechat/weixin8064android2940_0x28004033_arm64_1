package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public class HardDeviceChattingItemView extends LinearLayout implements r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f186654d;

    public HardDeviceChattingItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        if (this.f186654d) {
            return;
        }
        this.f186654d = true;
    }
}
