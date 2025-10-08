package com.tencent.mm.plugin.textstatus.ui;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: classes7.dex */
public final class q6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164266d;

    public q6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f164266d = textStatusDoWhatActivityV2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewTreeObserver viewTreeObserver;
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164266d;
        ViewGroup viewGroup = textStatusDoWhatActivityV2.f163600h;
        if (!textStatusDoWhatActivityV2.T6().x() || viewGroup == null || (viewTreeObserver = viewGroup.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnPreDrawListener(new n5(viewGroup, textStatusDoWhatActivityV2));
    }
}
