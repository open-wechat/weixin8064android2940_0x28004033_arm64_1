package com.tencent.mm.sdk.event;

/* loaded from: classes9.dex */
public abstract class n implements zq.p {
    private final int priority;

    public n(int i16) {
        this.priority = i16;
    }

    public abstract boolean callback(IEvent iEvent);

    int getPriority() {
        return this.priority;
    }
}
