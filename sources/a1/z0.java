package a1;

import j1.p4;
import j1.r4;
import j1.u2;

/* loaded from: classes12.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public int f344a;

    /* renamed from: b, reason: collision with root package name */
    public int f345b;

    /* renamed from: c, reason: collision with root package name */
    public final u2 f346c;

    /* renamed from: d, reason: collision with root package name */
    public final u2 f347d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f348e;

    /* renamed from: f, reason: collision with root package name */
    public Object f349f;

    public z0(int i16, int i17) {
        this.f344a = i16;
        this.f345b = i17;
        this.f346c = r4.c(Integer.valueOf(i16), null, 2, null);
        this.f347d = r4.c(Integer.valueOf(this.f345b), null, 2, null);
    }

    public final void a(int i16, int i17) {
        if (!(((float) i16) >= 0.0f)) {
            throw new IllegalArgumentException(("Index should be non-negative (" + i16 + ')').toString());
        }
        if (!(i16 == this.f344a)) {
            this.f344a = i16;
            ((p4) this.f346c).setValue(Integer.valueOf(i16));
        }
        if (i17 != this.f345b) {
            this.f345b = i17;
            ((p4) this.f347d).setValue(Integer.valueOf(i17));
        }
    }
}
