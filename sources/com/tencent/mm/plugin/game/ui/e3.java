package com.tencent.mm.plugin.game.ui;

import android.widget.Button;
import com.tencent.mm.plugin.game.widget.TextProgressBar;

/* loaded from: classes9.dex */
public class e3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GameDownloadView f132933d;

    public e3(GameDownloadView gameDownloadView) {
        this.f132933d = gameDownloadView;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameDownloadView gameDownloadView = this.f132933d;
        s sVar = gameDownloadView.f132334f;
        TextProgressBar textProgressBar = gameDownloadView.f132333e;
        Button button = gameDownloadView.f132332d;
        com.tencent.mm.plugin.game.model.c0 c0Var = gameDownloadView.f132335g;
        sVar.b(textProgressBar, button, c0Var.f131812a, c0Var);
    }
}
