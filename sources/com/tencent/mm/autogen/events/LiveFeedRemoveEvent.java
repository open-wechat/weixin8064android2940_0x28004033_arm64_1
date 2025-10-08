package com.tencent.mm.autogen.events;

import com.tencent.mm.sdk.event.IEvent;
import dl.xi;

/* loaded from: classes2.dex */
public final class LiveFeedRemoveEvent extends IEvent {

    /* renamed from: g, reason: collision with root package name */
    public final xi f51820g;

    public LiveFeedRemoveEvent() {
        this(null);
    }

    public LiveFeedRemoveEvent(Runnable runnable) {
        this.f51820g = new xi();
        this.f181875e = false;
        this.f181874d = runnable;
    }
}
