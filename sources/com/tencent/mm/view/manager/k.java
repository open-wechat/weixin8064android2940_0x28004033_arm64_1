package com.tencent.mm.view.manager;

/* loaded from: classes10.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f200315d;

    public k(d dVar) {
        this.f200315d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f200315d.f200288n.requestLayout();
    }
}
