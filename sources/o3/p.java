package o3;

/* loaded from: classes15.dex */
public class p extends q {

    /* renamed from: c, reason: collision with root package name */
    public float f316225c = 0.0f;

    public void f() {
        this.f316227b = 0;
        this.f316226a.clear();
        this.f316225c = 0.0f;
    }

    public void g(int i16) {
        int i17 = this.f316227b;
        if (i17 == 0 || this.f316225c != i16) {
            this.f316225c = i16;
            if (i17 == 1) {
                c();
            }
            b();
        }
    }
}
