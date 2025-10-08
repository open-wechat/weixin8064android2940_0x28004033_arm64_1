package hb3;

import kotlin.jvm.internal.o;
import wq4.j05;

/* loaded from: classes4.dex */
public final class b extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final j05 f260460b;

    public b(j05 previewDataObj) {
        o.g(previewDataObj, "previewDataObj");
        this.f260460b = previewDataObj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && o.b(this.f260460b, ((b) obj).f260460b);
    }

    public int hashCode() {
        return this.f260460b.hashCode();
    }

    public String toString() {
        return "InitAction(previewDataObj=" + this.f260460b + ')';
    }
}
