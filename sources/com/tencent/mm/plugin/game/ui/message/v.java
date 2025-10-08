package com.tencent.mm.plugin.game.ui.message;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InteractiveMsgMRecycleView f133195d;

    public v(InteractiveMsgMRecycleView interactiveMsgMRecycleView) {
        this.f133195d = interactiveMsgMRecycleView;
    }

    @Override // java.lang.Runnable
    public void run() {
        InteractiveMsgMRecycleView interactiveMsgMRecycleView = this.f133195d;
        if (x8.L0(interactiveMsgMRecycleView.f133061i2)) {
            interactiveMsgMRecycleView.q1();
        } else {
            new au2.a(interactiveMsgMRecycleView.f133061i2).j().s(new u(this));
        }
    }
}
