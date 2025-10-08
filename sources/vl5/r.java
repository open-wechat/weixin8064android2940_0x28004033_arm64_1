package vl5;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class r extends ql5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f384537e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(z zVar) {
        super("OkHttp %s ping", zVar.f384554g);
        this.f384537e = zVar;
    }

    @Override // ql5.b
    public void a() {
        z zVar;
        boolean z16;
        synchronized (this.f384537e) {
            zVar = this.f384537e;
            long j16 = zVar.f384562r;
            long j17 = zVar.f384561q;
            if (j16 < j17) {
                z16 = true;
            } else {
                zVar.f384561q = j17 + 1;
                z16 = false;
            }
        }
        if (z16) {
            zVar.b();
            return;
        }
        try {
            zVar.A.j(false, 1, 0);
        } catch (IOException unused) {
            zVar.b();
        }
    }
}
