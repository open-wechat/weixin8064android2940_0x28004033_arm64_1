package androidx.fragment.app;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public abstract class i2 {

    /* renamed from: b */
    public int f7021b;

    /* renamed from: c */
    public int f7022c;

    /* renamed from: d */
    public int f7023d;

    /* renamed from: e */
    public int f7024e;

    /* renamed from: f */
    public int f7025f;

    /* renamed from: g */
    public boolean f7026g;

    /* renamed from: i */
    public String f7028i;

    /* renamed from: j */
    public int f7029j;

    /* renamed from: k */
    public CharSequence f7030k;

    /* renamed from: l */
    public int f7031l;

    /* renamed from: m */
    public CharSequence f7032m;

    /* renamed from: n */
    public ArrayList f7033n;

    /* renamed from: o */
    public ArrayList f7034o;

    /* renamed from: a */
    public final ArrayList f7020a = new ArrayList();

    /* renamed from: h */
    public boolean f7027h = true;

    /* renamed from: p */
    public boolean f7035p = false;

    public i2(u0 u0Var, ClassLoader classLoader) {
    }

    public void b(h2 h2Var) {
        this.f7020a.add(h2Var);
        h2Var.f7006c = this.f7021b;
        h2Var.f7007d = this.f7022c;
        h2Var.f7008e = this.f7023d;
        h2Var.f7009f = this.f7024e;
    }

    public i2 c(String str) {
        if (!this.f7027h) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f7026g = true;
        this.f7028i = str;
        return this;
    }

    public abstract int d();

    public abstract int e();

    public abstract void f();

    public abstract void g();

    public abstract void h(int i16, Fragment fragment, String str, int i17);

    public abstract i2 i(Fragment fragment);

    public abstract i2 j(Fragment fragment);

    public i2 k(int i16, Fragment fragment, String str) {
        if (i16 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        h(i16, fragment, str, 2);
        return this;
    }

    public i2 l(int i16, int i17, int i18, int i19) {
        this.f7021b = i16;
        this.f7022c = i17;
        this.f7023d = i18;
        this.f7024e = i19;
        return this;
    }

    public abstract i2 m(Fragment fragment, androidx.lifecycle.n nVar);

    public abstract i2 n(Fragment fragment);
}
