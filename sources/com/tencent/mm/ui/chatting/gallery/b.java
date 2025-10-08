package com.tencent.mm.ui.chatting.gallery;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public final class b implements tw4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f188799a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityPullDownCloseLayout f188800b;

    public b(AtomicInteger atomicInteger, ActivityPullDownCloseLayout activityPullDownCloseLayout) {
        this.f188799a = atomicInteger;
        this.f188800b = activityPullDownCloseLayout;
    }

    @Override // tw4.d
    public final void onComplete(boolean z16) {
        if (!z16 && this.f188799a.getAndIncrement() < 1) {
            tw4.f.c(this.f188800b.f188576g, a.f188784a);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActivityPullDownCloseLayout", "convertTranslucent drawComplete : " + z16, null);
    }
}
