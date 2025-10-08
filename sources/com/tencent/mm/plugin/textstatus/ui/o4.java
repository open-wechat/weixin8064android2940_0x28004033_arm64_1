package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes7.dex */
public final class o4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCommentTransparentActivity f164212d;

    public o4(TextStatusCommentTransparentActivity textStatusCommentTransparentActivity) {
        this.f164212d = textStatusCommentTransparentActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        super/*com.tencent.mm.ui.MMActivity*/.onBackPressed();
    }
}
