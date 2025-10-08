package com.tencent.mm.autogen.events;

import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes12.dex */
public final class FavNoteSaveEvent extends IEvent {
    public FavNoteSaveEvent() {
        this(null);
    }

    public FavNoteSaveEvent(Runnable runnable) {
        this.f181875e = false;
        this.f181874d = runnable;
    }
}
