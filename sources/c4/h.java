package c4;

/* loaded from: classes12.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public boolean f19471a;

    /* renamed from: b, reason: collision with root package name */
    public g f19472b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f19473c;

    public void a() {
        synchronized (this) {
            if (this.f19471a) {
                return;
            }
            this.f19471a = true;
            this.f19473c = true;
            g gVar = this.f19472b;
            if (gVar != null) {
                try {
                    gVar.onCancel();
                } catch (Throwable th6) {
                    synchronized (this) {
                        this.f19473c = false;
                        notifyAll();
                        throw th6;
                    }
                }
            }
            synchronized (this) {
                this.f19473c = false;
                notifyAll();
            }
        }
    }

    public void b(g gVar) {
        synchronized (this) {
            while (this.f19473c) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f19472b == gVar) {
                return;
            }
            this.f19472b = gVar;
            if (this.f19471a && gVar != null) {
                gVar.onCancel();
            }
        }
    }
}
