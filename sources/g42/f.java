package g42;

import android.util.Size;
import b74.s;
import dm.n;
import java.util.LinkedList;
import oe2.s4;
import wq4.q04;
import xm2.ha;

/* loaded from: classes2.dex */
public final class f extends h42.a {
    public boolean A;
    public int B;
    public Size C;

    /* renamed from: d, reason: collision with root package name */
    public final int f236016d;

    /* renamed from: e, reason: collision with root package name */
    public ha f236017e;

    /* renamed from: f, reason: collision with root package name */
    public q04 f236018f;

    /* renamed from: g, reason: collision with root package name */
    public s4 f236019g;

    /* renamed from: h, reason: collision with root package name */
    public int f236020h;

    /* renamed from: i, reason: collision with root package name */
    public int f236021i;

    /* renamed from: j, reason: collision with root package name */
    public long f236022j;

    /* renamed from: k, reason: collision with root package name */
    public final String f236023k = "";

    /* renamed from: l, reason: collision with root package name */
    public LinkedList f236024l;

    /* renamed from: m, reason: collision with root package name */
    public int f236025m;

    /* renamed from: n, reason: collision with root package name */
    public int f236026n;

    /* renamed from: o, reason: collision with root package name */
    public int f236027o;

    /* renamed from: p, reason: collision with root package name */
    public n f236028p;

    /* renamed from: q, reason: collision with root package name */
    public dm.g f236029q;

    /* renamed from: r, reason: collision with root package name */
    public int f236030r;

    /* renamed from: s, reason: collision with root package name */
    public int f236031s;

    /* renamed from: t, reason: collision with root package name */
    public long f236032t;

    /* renamed from: u, reason: collision with root package name */
    public s f236033u;

    /* renamed from: v, reason: collision with root package name */
    public b74.a f236034v;

    /* renamed from: w, reason: collision with root package name */
    public aq2.a f236035w;

    /* renamed from: x, reason: collision with root package name */
    public int f236036x;

    /* renamed from: y, reason: collision with root package name */
    public int f236037y;

    /* renamed from: z, reason: collision with root package name */
    public int f236038z;

    public f(int i16) {
        this.f236016d = i16;
    }

    public final int b() {
        return this.f236026n;
    }

    public final long c() {
        return this.f236022j;
    }

    public final q04 d() {
        return this.f236018f;
    }

    public final int e() {
        return this.f236020h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f236016d == ((f) obj).f236016d;
    }

    public final int f() {
        return this.f236027o;
    }

    public final int g() {
        return this.f236021i;
    }

    public final int h() {
        return this.f236016d;
    }

    public int hashCode() {
        return Integer.hashCode(this.f236016d);
    }

    public String toString() {
        String string;
        StringBuilder sb6 = new StringBuilder("(type=");
        sb6.append(this.f236016d);
        sb6.append(", mediaObject=");
        sb6.append(this.f236018f);
        sb6.append(", mediaId=");
        q04 q04Var = this.f236018f;
        if (q04Var == null || (string = q04Var.getString(9)) == null) {
            string = "";
        }
        sb6.append(string);
        sb6.append(", offset=");
        sb6.append(this.f236020h);
        sb6.append(", total=");
        sb6.append(this.f236021i);
        sb6.append(", feedId=");
        sb6.append(this.f236022j);
        sb6.append(", objectNonceId='");
        sb6.append(this.f236023k);
        sb6.append("' mediaListSize=");
        LinkedList linkedList = this.f236024l;
        sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
        sb6.append(')');
        return sb6.toString();
    }
}
