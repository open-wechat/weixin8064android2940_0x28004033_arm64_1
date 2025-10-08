package de5;

/* loaded from: classes15.dex */
public abstract class i implements Runnable, e {
    public abstract void c();

    @Override // java.lang.Runnable
    public final void run() {
        b(this);
        try {
            c();
        } finally {
            a(this);
        }
    }
}
