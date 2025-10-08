package t8;

import java.io.IOException;

/* loaded from: classes15.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ IOException f362202d;

    /* renamed from: e */
    public final /* synthetic */ u f362203e;

    public p(u uVar, IOException iOException) {
        this.f362203e = uVar;
        this.f362202d = iOException;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f362203e.f362231h.onLoadError(this.f362202d);
    }
}
