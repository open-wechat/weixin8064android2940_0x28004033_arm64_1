package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes5.dex */
public final class z2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final z2 f100263d = new z2();

    @Override // java.lang.Runnable
    public final void run() {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_RED_DOT_EXPIRED_COUNT_INT_SYNC, 0);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_RED_DOT_EXPIRED_LAST_TIME_LONG_SYNC, 0L);
    }
}
