package androidx.lifecycle;

/* loaded from: classes11.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f7294d;

    public d0(g0 g0Var) {
        this.f7294d = g0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        synchronized (this.f7294d.mDataLock) {
            obj = this.f7294d.mPendingData;
            this.f7294d.mPendingData = g0.NOT_SET;
        }
        this.f7294d.setValue(obj);
    }
}
