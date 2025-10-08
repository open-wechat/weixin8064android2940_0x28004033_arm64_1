package com.tencent.mm.plugin.remittance.ui;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class s7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMEditText f148642d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeImageView f148643e;

    public s7(MMEditText mMEditText, WeImageView weImageView) {
        this.f148642d = mMEditText;
        this.f148643e = weImageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MMEditText mMEditText = this.f148642d;
        mMEditText.requestFocus();
        WeImageView weImageView = this.f148643e;
        if (weImageView.isShown()) {
            ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            if (mMEditText.getLineCount() <= 1 && layoutParams2.gravity != 16) {
                layoutParams2.gravity = 16;
                weImageView.setLayoutParams(layoutParams2);
            } else {
                if (mMEditText.getLineCount() <= 1 || layoutParams2.gravity <= 0) {
                    return;
                }
                layoutParams2.gravity = 0;
                weImageView.setLayoutParams(layoutParams2);
            }
        }
    }
}
