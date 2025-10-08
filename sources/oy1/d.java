package oy1;

import rg0.j1;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f323085d;

    public d(e eVar, int i16) {
        this.f323085d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        j1.d().g(new n(this.f323085d));
    }
}
