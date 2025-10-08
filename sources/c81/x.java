package c81;

/* loaded from: classes6.dex */
public final class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f20810d;

    public x(a0 a0Var) {
        this.f20810d = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            a0 a0Var = this.f20810d;
            if (a0Var.f20655b.isEmpty()) {
                a0Var.f20654a = true;
                return;
            } else {
                Object objPollFirst = a0Var.f20655b.pollFirst();
                kotlin.jvm.internal.o.d(objPollFirst);
                ((di5.a) objPollFirst).invoke();
            }
        }
    }
}
