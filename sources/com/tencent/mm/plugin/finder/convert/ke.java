package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.autogen.events.FeedDeleteEvent;

/* loaded from: classes2.dex */
public final class ke implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xe f98188d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f98189e;

    public ke(xe xeVar, long j16) {
        this.f98188d = xeVar;
        this.f98189e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f98188d.V;
        StringBuilder sb6 = new StringBuilder("deleteLiveFeed send FeedDeleteEvent feedId: ");
        long j16 = this.f98189e;
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.e(str, sb6.toString(), null);
        FeedDeleteEvent feedDeleteEvent = new FeedDeleteEvent();
        dl.ea eaVar = feedDeleteEvent.f51594g;
        eaVar.f212690a = j16;
        eaVar.f212692c = true;
        feedDeleteEvent.e();
    }
}
