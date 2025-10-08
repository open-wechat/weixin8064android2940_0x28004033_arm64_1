package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.autogen.events.FinderGamePostEvent;

/* loaded from: classes3.dex */
public final class x4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final x4 f104876d = new x4();

    @Override // java.lang.Runnable
    public final void run() {
        FinderGamePostEvent finderGamePostEvent = new FinderGamePostEvent();
        finderGamePostEvent.f51625g.f213266a = true;
        finderGamePostEvent.e();
    }
}
