package ll3;

import kotlin.jvm.internal.o;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class d extends pb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f298700d;

    /* renamed from: e, reason: collision with root package name */
    public final int f298701e;

    /* renamed from: f, reason: collision with root package name */
    public final ad5 f298702f;

    /* renamed from: g, reason: collision with root package name */
    public String f298703g;

    public d(int i16, int i17, ad5 item, String value) {
        o.g(item, "item");
        o.g(value, "value");
        this.f298700d = i16;
        this.f298701e = i17;
        this.f298702f = item;
        this.f298703g = value;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        d other = (d) obj;
        o.g(other, "other");
        return this.f298700d == other.f298700d && o.b(this.f298702f, other.f298702f) && o.b(this.f298703g, other.f298703g);
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        d other = (d) obj;
        o.g(other, "other");
        int i16 = o.i(this.f298701e, other.f298701e);
        return i16 == 0 ? o.i(this.f298700d, other.f298700d) : i16;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return this.f298701e;
    }

    @Override // pb3.d
    public String v() {
        return this.f298702f.f394669d + '-' + this.f298701e;
    }
}
