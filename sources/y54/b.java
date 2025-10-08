package y54;

import b64.f;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes4.dex */
public final class b extends pb3.a implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final List f430100d;

    public b(List infoList) {
        o.g(infoList, "infoList");
        this.f430100d = infoList;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        b other = (b) obj;
        o.g(other, "other");
        return o.b(v(), other.v());
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        b other = (b) obj;
        o.g(other, "other");
        return 0;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return 0;
    }

    public String toString() {
        List list = this.f430100d;
        f fVar = (f) n0.X(list);
        StringBuilder sb6 = new StringBuilder("MultipleCardFeedItem[");
        sb6.append(hashCode());
        sb6.append("], infoList size=");
        sb6.append(list.size());
        sb6.append(", info username:");
        sb6.append(fVar != null ? fVar.field_UserName : null);
        sb6.append(", first status=");
        sb6.append(fVar != null ? fVar.toString() : null);
        return sb6.toString();
    }

    @Override // pb3.d
    public String v() {
        return n0.e0(this.f430100d, null, null, null, 0, null, a.f430099d, 31, null);
    }
}
