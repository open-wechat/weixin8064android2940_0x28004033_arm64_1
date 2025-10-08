package wo3;

import so3.w;

/* loaded from: classes6.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f394119d;

    public e(f fVar) {
        this.f394119d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f394119d.f394123d;
        if (gVar != null) {
            ((w) gVar).a();
        }
    }
}
