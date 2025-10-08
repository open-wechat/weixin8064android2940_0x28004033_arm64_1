package com.tencent.mm.ui;

import android.widget.CompoundButton;

/* loaded from: classes.dex */
public class ab implements CompoundButton.OnCheckedChangeListener {
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        nt0.n8.b().q().w(16385, Boolean.valueOf(!z16));
    }
}
