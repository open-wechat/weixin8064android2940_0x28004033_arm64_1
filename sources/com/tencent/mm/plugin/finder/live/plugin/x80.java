package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.live.core.view.LiveVideoView;

/* loaded from: classes3.dex */
public final class x80 {

    /* renamed from: a, reason: collision with root package name */
    public final xh0.w f108961a;

    /* renamed from: b, reason: collision with root package name */
    public final LiveVideoView f108962b;

    public x80(xh0.w wVar, LiveVideoView liveVideoView) {
        this.f108961a = wVar;
        this.f108962b = liveVideoView;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x80)) {
            return false;
        }
        x80 x80Var = (x80) obj;
        return kotlin.jvm.internal.o.b(this.f108961a, x80Var.f108961a) && kotlin.jvm.internal.o.b(this.f108962b, x80Var.f108962b);
    }

    public int hashCode() {
        xh0.w wVar = this.f108961a;
        int iHashCode = (wVar == null ? 0 : wVar.hashCode()) * 31;
        LiveVideoView liveVideoView = this.f108962b;
        return iHashCode + (liveVideoView != null ? liveVideoView.hashCode() : 0);
    }

    public String toString() {
        return "LivePlayerParams(player=" + this.f108961a + ", view=" + this.f108962b + ')';
    }
}
