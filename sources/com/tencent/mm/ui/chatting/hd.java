package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class hd implements r55.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f189596a;

    public hd(TextPreviewUI textPreviewUI) {
        this.f189596a = textPreviewUI;
    }

    @Override // r55.p
    public void a(CharSequence charSequence) {
        TextPreviewUI textPreviewUI = this.f189596a;
        textPreviewUI.f186697o = charSequence;
        if (textPreviewUI.F) {
            textPreviewUI.f186690e.setMovementMethod(null);
        }
    }
}
