package com.tencent.mm.plugin.game.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class c3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameDownloadView f132638d;

    public c3(GameDownloadView gameDownloadView) {
        this.f132638d = gameDownloadView;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = GameDownloadView.f132331i;
        GameDownloadView gameDownloadView = this.f132638d;
        gameDownloadView.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new e3(gameDownloadView));
    }
}
