package i9;

import android.os.ConditionVariable;

/* loaded from: classes8.dex */
public class q extends Thread {

    /* renamed from: d */
    public final /* synthetic */ ConditionVariable f268460d;

    /* renamed from: e */
    public final /* synthetic */ r f268461e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, String str, ConditionVariable conditionVariable) {
        super(str);
        this.f268461e = rVar;
        this.f268460d = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        synchronized (this.f268461e) {
            this.f268460d.open();
            try {
                r.l(this.f268461e);
            } catch (a e16) {
                this.f268461e.f268468g = e16;
            }
            this.f268461e.f268463b.getClass();
        }
    }
}
