package to2;

import java.util.LinkedList;
import java.util.List;
import wq4.r22;

/* loaded from: classes9.dex */
public final class l2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f366286a;

    /* renamed from: b, reason: collision with root package name */
    public List f366287b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public int f366288c;

    /* renamed from: d, reason: collision with root package name */
    public int f366289d;

    /* renamed from: e, reason: collision with root package name */
    public long f366290e;

    /* renamed from: f, reason: collision with root package name */
    public n2 f366291f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f366292g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f366293h;

    /* renamed from: i, reason: collision with root package name */
    public int f366294i;

    /* renamed from: j, reason: collision with root package name */
    public r22 f366295j;

    public l2(int i16) {
        this.f366286a = i16;
        new LinkedList();
        this.f366291f = n2.f366308d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l2) && this.f366286a == ((l2) obj).f366286a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f366286a);
    }

    public String toString() {
        return "Cache(tabType=" + this.f366286a + ')';
    }
}
