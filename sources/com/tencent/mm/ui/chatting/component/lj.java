package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public final class lj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TranslateControllerView f187751d;

    public lj(TranslateControllerView translateControllerView) {
        this.f187751d = translateControllerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TranslateControllerView translateControllerView = this.f187751d;
        com.tencent.mm.sdk.platformtools.m2.j(translateControllerView.f186940e, "showLanguage: postDelayed", null);
        translateControllerView.b(translateControllerView.f186941f, translateControllerView.targetLanTvOriginWidth);
    }
}
