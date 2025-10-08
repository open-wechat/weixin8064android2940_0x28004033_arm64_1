package com.tencent.mm.ui.chatting;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class w7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingUI f193269d;

    public w7(ChattingUI chattingUI) {
        this.f193269d = chattingUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChattingUI chattingUI = this.f193269d;
        String string = chattingUI.getString(R.string.hba);
        ChattingUI chattingUI2 = this.f193269d;
        tw4.e1.z(chattingUI, string, "", chattingUI2.getString(R.string.hbb), chattingUI2.getString(R.string.f46319sg), new u7(this), new v7(this));
    }
}
