package com.tencent.mm.sdk.event;

/* loaded from: classes9.dex */
public class f implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IEvent f181888d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f181889e;

    public f(d dVar, IEvent iEvent) {
        this.f181889e = dVar;
        this.f181888d = iEvent;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return this.f181888d.getClass().getName();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f181889e.d(this.f181888d, false);
    }
}
