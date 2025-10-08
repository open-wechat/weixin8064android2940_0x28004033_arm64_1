package com.tencent.mm.ui.contact;

import android.view.ViewGroup;

/* loaded from: classes7.dex */
public class da implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f193740d;

    public da(SelectContactUI selectContactUI) {
        this.f193740d = selectContactUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SelectContactUI selectContactUI = this.f193740d;
        int height = selectContactUI.f193619p0.getHeight();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) selectContactUI.f193522e.getLayoutParams();
        marginLayoutParams.bottomMargin = height;
        selectContactUI.f193522e.setLayoutParams(marginLayoutParams);
    }
}
