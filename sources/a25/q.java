package a25;

import android.util.SparseArray;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f846a;

    /* renamed from: c, reason: collision with root package name */
    public i f848c;

    /* renamed from: b, reason: collision with root package name */
    public boolean f847b = true;

    /* renamed from: d, reason: collision with root package name */
    public final h53.r f849d = new h53.r(new p(this));

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f850e = new SparseArray();

    public q(boolean z16) {
        this.f846a = z16;
    }

    public final o a(int i16) {
        return (o) this.f850e.get(i16);
    }
}
