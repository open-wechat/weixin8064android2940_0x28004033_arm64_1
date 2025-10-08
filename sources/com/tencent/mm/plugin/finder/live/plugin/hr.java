package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class hr implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f106908d;

    public hr(nr nrVar) {
        this.f106908d = nrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f106908d.f107628w1 = false;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "search panel dismissed", null);
    }
}
