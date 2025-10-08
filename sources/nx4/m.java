package nx4;

/* loaded from: classes7.dex */
public abstract class m implements Runnable {
    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        ThreadLocal threadLocal = g.f315281a;
        ThreadLocal threadLocal2 = g.f315281a;
        threadLocal2.set(Boolean.TRUE);
        a();
        threadLocal2.set(Boolean.FALSE);
    }
}
