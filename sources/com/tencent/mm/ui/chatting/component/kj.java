package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public final class kj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TranslateControllerView f187673d;

    public kj(TranslateControllerView translateControllerView) {
        this.f187673d = translateControllerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TranslateControllerView translateControllerView = this.f187673d;
        com.tencent.mm.sdk.platformtools.m2.j(translateControllerView.f186940e, "hideLanguage: postDelayed", null);
        translateControllerView.b(translateControllerView.f186941f, 0);
    }
}
