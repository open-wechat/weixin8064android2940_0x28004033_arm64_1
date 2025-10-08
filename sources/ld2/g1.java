package ld2;

import wq4.lo1;
import wq4.uo1;
import wq4.wc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class g1 implements Comparable {

    /* renamed from: d */
    public final xa1 f297629d;

    /* renamed from: e */
    public h1 f297630e;

    /* renamed from: f */
    public long f297631f;

    /* renamed from: g */
    public wc1 f297632g;

    /* renamed from: h */
    public String f297633h;

    /* renamed from: i */
    public int f297634i;

    /* renamed from: m */
    public int f297635m;

    /* renamed from: n */
    public String f297636n;

    /* renamed from: o */
    public final boolean f297637o;

    /* renamed from: p */
    public final boolean f297638p;

    /* renamed from: q */
    public boolean f297639q;

    /* renamed from: r */
    public String f297640r;

    /* renamed from: s */
    public String f297641s;

    /* renamed from: t */
    public final boolean f297642t;

    /* renamed from: u */
    public final uo1 f297643u;

    /* renamed from: v */
    public boolean f297644v;

    /* renamed from: w */
    public final lo1 f297645w;

    /* renamed from: x */
    public final String f297646x;

    /* JADX WARN: Removed duplicated region for block: B:156:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public g1(wq4.xa1 r14) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ld2.g1.<init>(wq4.xa1):void");
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        g1 other = (g1) obj;
        kotlin.jvm.internal.o.g(other, "other");
        h1 h1Var = this.f297630e;
        h1 h1Var2 = other.f297630e;
        return h1Var != h1Var2 ? h1Var.compareTo(h1Var2) : kotlin.jvm.internal.o.j(this.f297631f, other.f297631f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g1) && kotlin.jvm.internal.o.b(this.f297629d, ((g1) obj).f297629d);
    }

    public int hashCode() {
        return this.f297629d.hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("giftId = " + this.f297640r);
        sb6.append(", ");
        sb6.append("giftType = " + this.f297630e);
        sb6.append(", ");
        sb6.append("queueMsgId = " + this.f297631f);
        sb6.append(", ");
        sb6.append("comboId = " + this.f297633h);
        sb6.append(", ");
        sb6.append("comboSumCount = " + this.f297634i);
        sb6.append(", ");
        sb6.append("rewardCount = " + this.f297635m);
        sb6.append(", ");
        sb6.append("targetUserName = " + this.f297641s);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
