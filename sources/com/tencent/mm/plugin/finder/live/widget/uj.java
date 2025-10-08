package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class uj {

    /* renamed from: a, reason: collision with root package name */
    public final MMPAGView f113318a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.ul f113319b;

    public uj(MMPAGView giftPlayView, com.tencent.mm.plugin.finder.live.plugin.ul plugin) {
        kotlin.jvm.internal.o.g(giftPlayView, "giftPlayView");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f113318a = giftPlayView;
        this.f113319b = plugin;
    }

    public final void a() {
        ei0.v0 v0VarY0 = this.f113319b.Y0();
        if (v0VarY0 != null) {
            v0VarY0.B0();
        }
        MMPAGView mMPAGView = this.f113318a;
        mMPAGView.setVisibility(8);
        mMPAGView.n();
        mMPAGView.setAlpha(1.0f);
        if (md2.k4.f304092a.A1()) {
            return;
        }
        mMPAGView.setClickable(true);
    }

    public final void b(boolean z16, z52.h giftInfo, String customText, String str) {
        kotlin.jvm.internal.o.g(giftInfo, "giftInfo");
        kotlin.jvm.internal.o.g(customText, "customText");
        this.f113318a.post(new rj(this, customText, giftInfo, z16, str));
    }
}
