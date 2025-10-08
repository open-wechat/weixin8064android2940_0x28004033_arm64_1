package androidx.fragment.app;

/* loaded from: classes12.dex */
public final class h2 {

    /* renamed from: a */
    public int f7004a;

    /* renamed from: b */
    public Fragment f7005b;

    /* renamed from: c */
    public int f7006c;

    /* renamed from: d */
    public int f7007d;

    /* renamed from: e */
    public int f7008e;

    /* renamed from: f */
    public int f7009f;

    /* renamed from: g */
    public androidx.lifecycle.n f7010g;

    /* renamed from: h */
    public androidx.lifecycle.n f7011h;

    public h2(int i16, Fragment fragment) {
        this.f7004a = i16;
        this.f7005b = fragment;
        androidx.lifecycle.n nVar = androidx.lifecycle.n.RESUMED;
        this.f7010g = nVar;
        this.f7011h = nVar;
    }

    public h2(int i16, Fragment fragment, androidx.lifecycle.n nVar) {
        this.f7004a = i16;
        this.f7005b = fragment;
        this.f7010g = fragment.mMaxState;
        this.f7011h = nVar;
    }
}
