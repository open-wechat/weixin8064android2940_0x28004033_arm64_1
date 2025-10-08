package com.tencent.mm.ui.chatting;

import com.tencent.mm.plugin.gif.MMAnimateView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f190248d;

    public v2(w2 w2Var) {
        this.f190248d = w2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w2 w2Var = this.f190248d;
        MMAnimateView mMAnimateView = w2Var.f193262f;
        if (mMAnimateView != null) {
            mMAnimateView.clearAnimation();
            ChattingAnimFrame chattingAnimFrame = w2Var.f193263g;
            MMAnimateView mMAnimateView2 = w2Var.f193262f;
            if (mMAnimateView2 == null) {
                chattingAnimFrame.getClass();
                return;
            }
            List list = chattingAnimFrame.f186564e;
            if (list != null) {
                int i16 = chattingAnimFrame.f186565f - 1;
                chattingAnimFrame.f186565f = i16;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "remove view counter--: [%s]. %s", Integer.valueOf(i16), mMAnimateView2);
                mMAnimateView2.t();
                mMAnimateView2.clearAnimation();
                chattingAnimFrame.f186563d.removeView(mMAnimateView2);
                ((ArrayList) list).remove(mMAnimateView2);
                if (chattingAnimFrame.f186565f <= 0) {
                    chattingAnimFrame.f186565f = 0;
                }
            }
        }
    }
}
