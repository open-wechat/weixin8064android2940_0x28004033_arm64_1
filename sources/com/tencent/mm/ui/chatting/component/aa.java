package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class aa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rm.c f186979d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f186980e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fa f186981f;

    public aa(fa faVar, rm.c cVar, int i16) {
        this.f186981f = faVar;
        this.f186979d = cVar;
        this.f186980e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f186981f.f187376a.f188186q.add(new qa(this.f186979d, 1, 0, this.f186980e + 1));
    }
}
