package com.tencent.mm.ui;

import android.widget.CompoundButton;

/* loaded from: classes.dex */
public class bb implements CompoundButton.OnCheckedChangeListener {
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        if (z16) {
            nt0.n8.b().q().w(4105, Boolean.TRUE);
        } else {
            nt0.n8.b().q().w(4105, Boolean.FALSE);
        }
    }
}
