package j1;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class j4 implements Iterable, ei5.a {

    /* renamed from: e */
    public int f275680e;

    /* renamed from: g */
    public int f275682g;

    /* renamed from: h */
    public int f275683h;

    /* renamed from: i */
    public boolean f275684i;

    /* renamed from: m */
    public int f275685m;

    /* renamed from: d */
    public int[] f275679d = new int[0];

    /* renamed from: f */
    public Object[] f275681f = new Object[0];

    /* renamed from: n */
    public ArrayList f275686n = new ArrayList();

    public final int d(d anchor) {
        kotlin.jvm.internal.o.g(anchor, "anchor");
        if (!(!this.f275684i)) {
            e1.c("Use active SlotWriter to determine anchor location instead".toString());
            throw null;
        }
        if (anchor.a()) {
            return anchor.f275579a;
        }
        throw new IllegalArgumentException("Anchor refers to a group that was removed".toString());
    }

    public final boolean e(int i16, d anchor) {
        kotlin.jvm.internal.o.g(anchor, "anchor");
        if (!(!this.f275684i)) {
            e1.c("Writer is active".toString());
            throw null;
        }
        if (!(i16 >= 0 && i16 < this.f275680e)) {
            e1.c("Invalid group index".toString());
            throw null;
        }
        if (j(anchor)) {
            int iB = k4.b(this.f275679d, i16) + i16;
            int i17 = anchor.f275579a;
            if (i16 <= i17 && i17 < iB) {
                return true;
            }
        }
        return false;
    }

    public final i4 g() {
        if (this.f275684i) {
            throw new IllegalStateException("Cannot read while a writer is pending".toString());
        }
        this.f275683h++;
        return new i4(this);
    }

    public final n4 h() {
        if (!(!this.f275684i)) {
            e1.c("Cannot start a writer when another writer is pending".toString());
            throw null;
        }
        if (!(this.f275683h <= 0)) {
            e1.c("Cannot start a writer when a reader is pending".toString());
            throw null;
        }
        this.f275684i = true;
        this.f275685m++;
        return new n4(this);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new f2(this, 0, this.f275680e);
    }

    public final boolean j(d anchor) {
        kotlin.jvm.internal.o.g(anchor, "anchor");
        if (!anchor.a()) {
            return false;
        }
        int iK = k4.k(this.f275686n, anchor.f275579a, this.f275680e);
        return iK >= 0 && kotlin.jvm.internal.o.b(this.f275686n.get(iK), anchor);
    }
}
