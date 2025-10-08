package com.tencent.mm.ui.chatting;

import android.view.ViewTreeObserver;

/* loaded from: classes7.dex */
public class ad implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f186738d;

    public ad(TextPreviewUI textPreviewUI) {
        this.f186738d = textPreviewUI;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        TextPreviewUI textPreviewUI = this.f186738d;
        textPreviewUI.f186690e.getViewTreeObserver().removeOnPreDrawListener(this);
        if (textPreviewUI.f186690e.getLineCount() != 1) {
            return false;
        }
        textPreviewUI.f186690e.setGravity(1);
        return false;
    }
}
