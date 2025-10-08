package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class or implements tn {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ks f107750a;

    public or(ks ksVar) {
        this.f107750a = ksVar;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.tn
    public void a(boolean z16, int i16, sn errType, String str, Long l16, int i17, String str2, String str3, rb2.v1 v1Var) {
        kotlin.jvm.internal.o.g(errType, "errType");
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveInputPluginDanmaku", "afterPostMsg\uff1a consume success, balance=" + l16 + ", productId=" + str, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveInputPluginDanmaku", "afterPostMsg\uff1a consume failed, errCode=" + i16 + ", errType=" + errType + ", errMsg=" + str3 + ", balance=" + l16 + ", productId=" + str, null);
        tw4.u7.makeText(this.f107750a.f107218d.f3734d.getContext(), R.string.j5w, 0).show();
    }
}
