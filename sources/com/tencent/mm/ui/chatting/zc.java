package com.tencent.mm.ui.chatting;

import android.text.SpannableString;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class zc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f193359d;

    public zc(TextPreviewUI textPreviewUI) {
        this.f193359d = textPreviewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextPreviewUI textPreviewUI = this.f193359d;
        eb ebVar = textPreviewUI.B;
        SpannableString spannableString = new SpannableString(textPreviewUI.f186692g);
        ebVar.a(spannableString, textPreviewUI.getContext().getResources().getColor(R.color.Brand_Alpha_0_3));
        textPreviewUI.f186690e.setText(spannableString);
    }
}
