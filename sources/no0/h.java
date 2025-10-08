package no0;

import com.tencent.maas.handlebox.model.MJHandleBoxItem;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final MJHandleBoxItem.MJRectCorner f312951a;

    /* renamed from: b, reason: collision with root package name */
    public final k f312952b;

    public h(MJHandleBoxItem.MJRectCorner corner, k option) {
        o.g(corner, "corner");
        o.g(option, "option");
        this.f312951a = corner;
        this.f312952b = option;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f312951a == hVar.f312951a && this.f312952b == hVar.f312952b;
    }

    public int hashCode() {
        return (this.f312951a.hashCode() * 31) + this.f312952b.hashCode();
    }

    public String toString() {
        return "MJRectCornerOptionMapping(corner=" + this.f312951a + ", option=" + this.f312952b + ')';
    }
}
