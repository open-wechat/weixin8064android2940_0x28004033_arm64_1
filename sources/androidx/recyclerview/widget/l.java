package androidx.recyclerview.widget;

/* loaded from: classes14.dex */
public class l implements o1 {

    /* renamed from: a, reason: collision with root package name */
    public final o1 f7813a;

    /* renamed from: b, reason: collision with root package name */
    public int f7814b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f7815c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f7816d = -1;

    /* renamed from: e, reason: collision with root package name */
    public Object f7817e = null;

    public l(o1 o1Var) {
        this.f7813a = o1Var;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        int i18;
        if (this.f7814b == 3) {
            int i19 = this.f7815c;
            int i26 = this.f7816d;
            if (i16 <= i19 + i26 && (i18 = i16 + i17) >= i19 && this.f7817e == obj) {
                this.f7815c = Math.min(i16, i19);
                this.f7816d = Math.max(i26 + i19, i18) - this.f7815c;
                return;
            }
        }
        e();
        this.f7815c = i16;
        this.f7816d = i17;
        this.f7817e = obj;
        this.f7814b = 3;
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        int i18;
        if (this.f7814b == 1 && i16 >= (i18 = this.f7815c)) {
            int i19 = this.f7816d;
            if (i16 <= i18 + i19) {
                this.f7816d = i19 + i17;
                this.f7815c = Math.min(i16, i18);
                return;
            }
        }
        e();
        this.f7815c = i16;
        this.f7816d = i17;
        this.f7814b = 1;
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        int i18;
        if (this.f7814b == 2 && (i18 = this.f7815c) >= i16 && i18 <= i16 + i17) {
            this.f7816d += i17;
            this.f7815c = i16;
        } else {
            e();
            this.f7815c = i16;
            this.f7816d = i17;
            this.f7814b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        e();
        this.f7813a.d(i16, i17);
    }

    public void e() {
        int i16 = this.f7814b;
        if (i16 == 0) {
            return;
        }
        o1 o1Var = this.f7813a;
        if (i16 == 1) {
            o1Var.b(this.f7815c, this.f7816d);
        } else if (i16 == 2) {
            o1Var.c(this.f7815c, this.f7816d);
        } else if (i16 == 3) {
            o1Var.a(this.f7815c, this.f7816d, this.f7817e);
        }
        this.f7817e = null;
        this.f7814b = 0;
    }
}
