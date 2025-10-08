package ai5;

import java.io.File;
import java.util.List;

/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final File f3704a;

    /* renamed from: b, reason: collision with root package name */
    public final List f3705b;

    public d(File root, List segments) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(segments, "segments");
        this.f3704a = root;
        this.f3705b = segments;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f3704a, dVar.f3704a) && kotlin.jvm.internal.o.b(this.f3705b, dVar.f3705b);
    }

    public int hashCode() {
        return (this.f3704a.hashCode() * 31) + this.f3705b.hashCode();
    }

    public String toString() {
        return "FilePathComponents(root=" + this.f3704a + ", segments=" + this.f3705b + ')';
    }
}
