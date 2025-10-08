package rh;

import vi.j;

/* loaded from: classes11.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f345930d;

    public g(int i16) {
        this.f345930d = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("onTrimMemory: ");
        int i16 = this.f345930d;
        sb6.append(i16);
        j.b("Matrix.TrimMemoryNotifier", sb6.toString(), new Object[0]);
        i iVar = i.f345935c;
        i.a(iVar, i.f345933a, i16);
        i.a(iVar, i.f345934b, i16);
    }
}
