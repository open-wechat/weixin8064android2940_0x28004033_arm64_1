package ql5;

/* loaded from: classes14.dex */
public abstract class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f338033d;

    public b(String str, Object... objArr) {
        this.f338033d = e.j(str, objArr);
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f338033d);
        try {
            a();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
