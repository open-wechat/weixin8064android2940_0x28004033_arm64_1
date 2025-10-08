package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class r5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMTextInputUI f197388d;

    public r5(MMTextInputUI mMTextInputUI) {
        this.f197388d = mMTextInputUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        MMTextInputUI mMTextInputUI = this.f197388d;
        mMTextInputUI.hideVKB();
        mMTextInputUI.setResult(0);
        mMTextInputUI.finish();
    }
}
