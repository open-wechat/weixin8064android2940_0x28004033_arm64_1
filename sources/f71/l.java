package f71;

import android.os.ConditionVariable;

/* loaded from: classes8.dex */
public class l extends Thread {

    /* renamed from: d */
    public final /* synthetic */ ConditionVariable f226209d;

    /* renamed from: e */
    public final /* synthetic */ m f226210e;

    public l(m mVar, ConditionVariable conditionVariable) {
        this.f226210e = mVar;
        this.f226209d = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        synchronized (this.f226210e) {
            this.f226209d.open();
            m.a(this.f226210e);
        }
    }
}
