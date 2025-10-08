package ji5;

import java.util.NoSuchElementException;
import ph5.y0;

/* loaded from: classes10.dex */
public final class m extends y0 {

    /* renamed from: d, reason: collision with root package name */
    public final long f280353d;

    /* renamed from: e, reason: collision with root package name */
    public final long f280354e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f280355f;

    /* renamed from: g, reason: collision with root package name */
    public long f280356g;

    public m(long j16, long j17, long j18) {
        this.f280353d = j18;
        this.f280354e = j17;
        boolean z16 = true;
        if (j18 <= 0 ? j16 < j17 : j16 > j17) {
            z16 = false;
        }
        this.f280355f = z16;
        this.f280356g = z16 ? j16 : j17;
    }

    @Override // ph5.y0
    public long b() {
        long j16 = this.f280356g;
        if (j16 != this.f280354e) {
            this.f280356g = this.f280353d + j16;
        } else {
            if (!this.f280355f) {
                throw new NoSuchElementException();
            }
            this.f280355f = false;
        }
        return j16;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f280355f;
    }
}
