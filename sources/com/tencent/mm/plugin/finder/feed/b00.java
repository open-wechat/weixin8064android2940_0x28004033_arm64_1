package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class b00 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f100455d;

    public b00(di5.a aVar) {
        this.f100455d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.a aVar = this.f100455d;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
