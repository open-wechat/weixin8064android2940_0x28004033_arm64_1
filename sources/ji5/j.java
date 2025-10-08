package ji5;

import java.util.NoSuchElementException;
import ph5.x0;

/* loaded from: classes8.dex */
public final class j extends x0 {

    /* renamed from: d, reason: collision with root package name */
    public final int f280345d;

    /* renamed from: e, reason: collision with root package name */
    public final int f280346e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f280347f;

    /* renamed from: g, reason: collision with root package name */
    public int f280348g;

    public j(int i16, int i17, int i18) {
        this.f280345d = i18;
        this.f280346e = i17;
        boolean z16 = true;
        if (i18 <= 0 ? i16 < i17 : i16 > i17) {
            z16 = false;
        }
        this.f280347f = z16;
        this.f280348g = z16 ? i16 : i17;
    }

    @Override // ph5.x0
    public int b() {
        int i16 = this.f280348g;
        if (i16 != this.f280346e) {
            this.f280348g = this.f280345d + i16;
        } else {
            if (!this.f280347f) {
                throw new NoSuchElementException();
            }
            this.f280347f = false;
        }
        return i16;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f280347f;
    }
}
