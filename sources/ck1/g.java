package ck1;

import com.tencent.mm.plugin.brandservice.ui.BizSearchDetailPageUI;

/* loaded from: classes12.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizSearchDetailPageUI f24470d;

    public g(BizSearchDetailPageUI bizSearchDetailPageUI) {
        this.f24470d = bizSearchDetailPageUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BizSearchDetailPageUI bizSearchDetailPageUI = this.f24470d;
        bizSearchDetailPageUI.f88539f.a(bizSearchDetailPageUI.f88541h, bizSearchDetailPageUI.f88542i);
        bizSearchDetailPageUI.f88542i = 0;
    }
}
