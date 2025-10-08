package jp0;

/* loaded from: classes12.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f281649d;

    public c(f fVar, double d16) {
        this.f281649d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f281649d.h().invalidate();
    }
}
