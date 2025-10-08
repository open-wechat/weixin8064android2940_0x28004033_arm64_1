package r75;

import java.util.concurrent.FutureTask;

/* loaded from: classes11.dex */
public final class d1 extends FutureTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f343023d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(Runnable runnable, Runnable runnable2) {
        super(runnable, null);
        this.f343023d = runnable2;
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public boolean cancel(boolean z16) {
        e1.f343027d.removeCallbacks(this.f343023d);
        return true;
    }
}
