package com.tencent.mm.ui.contact;

import android.view.View;

/* loaded from: classes.dex */
public class p2 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactRemarkInfoModUI f194141d;

    public p2(ContactRemarkInfoModUI contactRemarkInfoModUI) {
        this.f194141d = contactRemarkInfoModUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        if (z16) {
            this.f194141d.L = true;
        }
    }
}
