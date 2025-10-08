package p92;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f325824a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f325825b;

    public c(String title, boolean z16, int i16, i iVar) {
        z16 = (i16 & 2) != 0 ? false : z16;
        o.g(title, "title");
        this.f325824a = title;
        this.f325825b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f325824a, cVar.f325824a) && this.f325825b == cVar.f325825b;
    }

    public int hashCode() {
        return (this.f325824a.hashCode() * 31) + Boolean.hashCode(this.f325825b);
    }

    public String toString() {
        return "MicConditionInfo(title=" + this.f325824a + ", checked=" + this.f325825b + ')';
    }
}
