package rs;

import bv4.n0;
import dt.o1;
import kotlin.jvm.internal.o;
import qs.g;
import xn4.h;

/* loaded from: classes7.dex */
public final class b extends pb3.a {

    /* renamed from: d */
    public final int f348869d;

    /* renamed from: e */
    public final h f348870e;

    /* renamed from: f */
    public String f348871f;

    /* renamed from: g */
    public String f348872g;

    /* renamed from: h */
    public CharSequence f348873h;

    /* renamed from: i */
    public String f348874i;

    public b(int i16, h recordDataItem) {
        o.g(recordDataItem, "recordDataItem");
        this.f348869d = i16;
        this.f348870e = recordDataItem;
        this.f348871f = "";
        this.f348872g = "";
        this.f348873h = "";
        this.f348874i = "";
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        b other = (b) obj;
        o.g(other, "other");
        return this.f348870e.compareContent(other.f348870e);
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        b other = (b) obj;
        o.g(other, "other");
        return o.i(this.f348869d, other.f348869d);
    }

    @Override // pb3.a, c75.c
    public int h() {
        ((ts.e) ((g) n0.c(g.class))).getClass();
        h recordDataItem = this.f348870e;
        o.g(recordDataItem, "recordDataItem");
        return o1.f215895a.b(recordDataItem);
    }

    @Override // pb3.d
    public String v() {
        return String.valueOf(this.f348869d);
    }
}
