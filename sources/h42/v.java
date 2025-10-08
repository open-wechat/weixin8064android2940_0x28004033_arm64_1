package h42;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class v extends s {

    /* renamed from: o, reason: collision with root package name */
    public long f258979o;

    /* renamed from: p, reason: collision with root package name */
    public int f258980p;

    /* renamed from: q, reason: collision with root package name */
    public int f258981q;

    /* renamed from: r, reason: collision with root package name */
    public List f258982r;

    /* renamed from: s, reason: collision with root package name */
    public List f258983s;

    /* renamed from: t, reason: collision with root package name */
    public LinkedList f258984t;

    public v(int i16) {
        super(i16);
        this.f258979o = -1L;
        this.f258980p = -1;
        this.f258981q = -1;
    }

    public final List f() {
        return this.f258982r;
    }

    public final long g() {
        return this.f258979o;
    }

    public final int h() {
        return this.f258980p;
    }

    public final int i() {
        return this.f258981q;
    }

    public final List j() {
        return this.f258983s;
    }

    public final LinkedList k() {
        return this.f258984t;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("ScrollEvent(type=");
        sb6.append(this.f258965d);
        sb6.append(", ");
        sb6.append(this.f258966e);
        sb6.append(", ");
        sb6.append(this.f258967f);
        sb6.append(", ");
        sb6.append(this.f258968g);
        sb6.append(", ");
        sb6.append(this.f258969h);
        sb6.append(", itemCount=");
        sb6.append(this.f258970i);
        sb6.append(", newState=");
        sb6.append(this.f258971j);
        sb6.append(") idleAcrossFeedList=");
        List list = this.f258982r;
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        return sb6.toString();
    }
}
