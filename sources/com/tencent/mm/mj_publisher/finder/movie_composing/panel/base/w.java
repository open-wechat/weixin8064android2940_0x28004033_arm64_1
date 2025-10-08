package com.tencent.mm.mj_publisher.finder.movie_composing.panel.base;

/* loaded from: classes6.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f65176d;

    public w(di5.a aVar) {
        this.f65176d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.a aVar = this.f65176d;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
