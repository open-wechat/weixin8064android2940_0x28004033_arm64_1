package fk;

import java.util.concurrent.Future;

/* loaded from: classes8.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f230053d;

    public n1(q1 q1Var) {
        this.f230053d = q1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Future future = this.f230053d.f230092c;
        if (future != null) {
            future.cancel(false);
        }
    }
}
