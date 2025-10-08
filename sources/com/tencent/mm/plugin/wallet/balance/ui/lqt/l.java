package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Context;
import com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout;

/* loaded from: classes13.dex */
public final class l extends MMVideoFrameLayout {
    public a A;

    /* renamed from: t */
    public di5.p f168224t;

    /* renamed from: u */
    public di5.a f168225u;

    /* renamed from: v */
    public di5.p f168226v;

    /* renamed from: w */
    public di5.p f168227w;

    /* renamed from: x */
    public di5.a f168228x;

    /* renamed from: y */
    public di5.a f168229y;

    /* renamed from: z */
    public di5.a f168230z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f168226v = new k(this);
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void d(String str) {
        di5.a aVar = this.f168230z;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void e() {
        di5.a aVar = this.f168228x;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final long getCurrentPos() {
        return getPlayer().getCurrentPositionMs();
    }

    public final a getDelegate() {
        return this.A;
    }

    public final di5.a getOnFirstFrameRendered() {
        return this.f168225u;
    }

    public final di5.p getOnProgressChange() {
        return this.f168226v;
    }

    public final di5.p getOnStateChange() {
        return this.f168227w;
    }

    public final di5.a getOnVideoBufferingStart() {
        return this.f168230z;
    }

    public final di5.a getOnVideoComplete() {
        return this.f168228x;
    }

    public final di5.a getOnVideoError() {
        return this.f168229y;
    }

    public final di5.p getOnVideoSizeChange() {
        return this.f168224t;
    }

    public final int getPlayerState() {
        return getPlayer().getState();
    }

    public final long getTotalLength() {
        return getPlayer().getDurationMs();
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void i(j63.o mp5, int i16, int i17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        super.i(mp5, i16, i17);
        di5.a aVar = this.f168229y;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void j(String invokeSource, int i16) {
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        super.j(invokeSource, i16);
        di5.a aVar = this.f168225u;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void l(j63.o mp5, long j16, long j17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        di5.p pVar = this.f168226v;
        if (pVar != null) {
            pVar.invoke(Long.valueOf(j16), Long.valueOf(j17));
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void n(int i16, int i17) {
        di5.p pVar = this.f168224t;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(i16), Integer.valueOf(i17));
        }
    }

    public final void setDelegate(a aVar) {
        this.A = aVar;
    }

    public final void setOnFirstFrameRendered(di5.a aVar) {
        this.f168225u = aVar;
    }

    public final void setOnProgressChange(di5.p pVar) {
        this.f168226v = pVar;
    }

    public final void setOnStateChange(di5.p pVar) {
        this.f168227w = pVar;
    }

    public final void setOnVideoBufferingStart(di5.a aVar) {
        this.f168230z = aVar;
    }

    public final void setOnVideoComplete(di5.a aVar) {
        this.f168228x = aVar;
    }

    public final void setOnVideoError(di5.a aVar) {
        this.f168229y = aVar;
    }

    public final void setOnVideoSizeChange(di5.p pVar) {
        this.f168224t = pVar;
    }
}
