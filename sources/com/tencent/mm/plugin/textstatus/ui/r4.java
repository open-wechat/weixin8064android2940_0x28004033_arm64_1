package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes7.dex */
public final class r4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCommentTransparentActivity f164292d;

    public r4(TextStatusCommentTransparentActivity textStatusCommentTransparentActivity) {
        this.f164292d = textStatusCommentTransparentActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        super/*com.tencent.mm.ui.MMActivity*/.onSwipeBack();
    }
}
