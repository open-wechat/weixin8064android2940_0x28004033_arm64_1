package com.tencent.mm.plugin.wallet_core.utils;

import android.view.View;
import android.widget.CompoundButton;

/* loaded from: classes4.dex */
public class k1 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f170879a;

    public k1(View view) {
        this.f170879a = view;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        View view = this.f170879a;
        if (view != null) {
            view.setEnabled(z16);
        }
    }
}
