package b1;

import j1.p4;
import j1.r4;
import j1.u2;

/* loaded from: classes12.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public int f10587a;

    /* renamed from: b, reason: collision with root package name */
    public int f10588b;

    /* renamed from: c, reason: collision with root package name */
    public final u2 f10589c;

    /* renamed from: d, reason: collision with root package name */
    public final u2 f10590d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f10591e;

    /* renamed from: f, reason: collision with root package name */
    public Object f10592f;

    public a1(int i16, int i17) {
        this.f10587a = i16;
        this.f10588b = i17;
        this.f10589c = r4.c(Integer.valueOf(i16), null, 2, null);
        this.f10590d = r4.c(Integer.valueOf(this.f10588b), null, 2, null);
    }

    public final void a(int i16, int i17) {
        if (!(((float) i16) >= 0.0f)) {
            throw new IllegalArgumentException(("Index should be non-negative (" + i16 + ')').toString());
        }
        if (!(i16 == this.f10587a)) {
            this.f10587a = i16;
            ((p4) this.f10589c).setValue(Integer.valueOf(i16));
        }
        if (i17 != this.f10588b) {
            this.f10588b = i17;
            ((p4) this.f10590d).setValue(Integer.valueOf(i17));
        }
    }
}
