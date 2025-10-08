package c62;

import android.view.View;
import f62.b;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements b {

    /* renamed from: d, reason: collision with root package name */
    public final String f19811d;

    /* renamed from: e, reason: collision with root package name */
    public final String f19812e;

    /* renamed from: f, reason: collision with root package name */
    public final long f19813f;

    /* renamed from: g, reason: collision with root package name */
    public final b f19814g;

    public a(String groupId, String groupName, long j16, b commentView) {
        o.g(groupId, "groupId");
        o.g(groupName, "groupName");
        o.g(commentView, "commentView");
        this.f19811d = groupId;
        this.f19812e = groupName;
        this.f19813f = j16;
        this.f19814g = commentView;
    }

    @Override // f62.b
    public View W() {
        return this.f19814g.W();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f19811d, aVar.f19811d) && o.b(this.f19812e, aVar.f19812e) && this.f19813f == aVar.f19813f && o.b(this.f19814g, aVar.f19814g);
    }

    public int hashCode() {
        return (((((this.f19811d.hashCode() * 31) + this.f19812e.hashCode()) * 31) + Long.hashCode(this.f19813f)) * 31) + this.f19814g.hashCode();
    }

    @Override // f62.b
    public void i(boolean z16) {
        this.f19814g.i(z16);
    }

    public String toString() {
        return "ViewPagerItemSelect(groupId=" + this.f19811d + ", groupName=" + this.f19812e + ", lastEnterTimeStamp=" + this.f19813f + ", commentView=" + this.f19814g + ')';
    }

    @Override // f62.b
    public void v(int i16) {
        this.f19814g.v(i16);
    }
}
