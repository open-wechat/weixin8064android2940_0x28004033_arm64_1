package com.tencent.mm.plugin.aa.ui;

import android.widget.CompoundButton;

/* loaded from: classes7.dex */
public class n1 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AASelectContactUI f68535a;

    public n1(AASelectContactUI aASelectContactUI) {
        this.f68535a = aASelectContactUI;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        int i16 = AASelectContactUI.W;
        this.f68535a.t7();
    }
}
