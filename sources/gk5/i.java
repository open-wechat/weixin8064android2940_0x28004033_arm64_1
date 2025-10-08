package gk5;

import ti5.x1;

/* loaded from: classes14.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final pj5.g f247968a;

    /* renamed from: b, reason: collision with root package name */
    public final nj5.o f247969b;

    /* renamed from: c, reason: collision with root package name */
    public final pj5.a f247970c;

    /* renamed from: d, reason: collision with root package name */
    public final x1 f247971d;

    public i(pj5.g nameResolver, nj5.o classProto, pj5.a metadataVersion, x1 sourceElement) {
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(classProto, "classProto");
        kotlin.jvm.internal.o.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.o.g(sourceElement, "sourceElement");
        this.f247968a = nameResolver;
        this.f247969b = classProto;
        this.f247970c = metadataVersion;
        this.f247971d = sourceElement;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f247968a, iVar.f247968a) && kotlin.jvm.internal.o.b(this.f247969b, iVar.f247969b) && kotlin.jvm.internal.o.b(this.f247970c, iVar.f247970c) && kotlin.jvm.internal.o.b(this.f247971d, iVar.f247971d);
    }

    public int hashCode() {
        return (((((this.f247968a.hashCode() * 31) + this.f247969b.hashCode()) * 31) + this.f247970c.hashCode()) * 31) + this.f247971d.hashCode();
    }

    public String toString() {
        return "ClassData(nameResolver=" + this.f247968a + ", classProto=" + this.f247969b + ", metadataVersion=" + this.f247970c + ", sourceElement=" + this.f247971d + ')';
    }
}
