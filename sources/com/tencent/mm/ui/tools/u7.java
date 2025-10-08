package com.tencent.mm.ui.tools;

/* loaded from: classes9.dex */
public class u7 implements h8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ShareImgUI f197447a;

    public u7(ShareImgUI shareImgUI) {
        this.f197447a = shareImgUI;
    }

    public void a(boolean z16) {
        ShareImgUI shareImgUI = this.f197447a;
        com.tencent.mm.sdk.platformtools.q3 q3Var = shareImgUI.f196922u;
        q3Var.sendMessage(q3Var.obtainMessage(z16 ? shareImgUI.f196921t : shareImgUI.f196920s));
    }
}
