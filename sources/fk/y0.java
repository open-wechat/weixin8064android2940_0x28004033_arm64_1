package fk;

import com.eclipsesource.mmv8.Releasable;

/* loaded from: classes8.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f230173d;

    public y0(q0 q0Var, Object obj) {
        this.f230173d = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((Releasable) this.f230173d).release();
    }
}
