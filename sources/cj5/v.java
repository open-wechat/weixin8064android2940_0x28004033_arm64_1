package cj5;

import java.util.Arrays;

/* loaded from: classes12.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final sj5.b f24366a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f24367b;

    /* renamed from: c, reason: collision with root package name */
    public final jj5.g f24368c;

    public v(sj5.b classId, byte[] bArr, jj5.g gVar, int i16, kotlin.jvm.internal.i iVar) {
        bArr = (i16 & 2) != 0 ? null : bArr;
        gVar = (i16 & 4) != 0 ? null : gVar;
        kotlin.jvm.internal.o.g(classId, "classId");
        this.f24366a = classId;
        this.f24367b = bArr;
        this.f24368c = gVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.jvm.internal.o.b(this.f24366a, vVar.f24366a) && kotlin.jvm.internal.o.b(this.f24367b, vVar.f24367b) && kotlin.jvm.internal.o.b(this.f24368c, vVar.f24368c);
    }

    public int hashCode() {
        int iHashCode = this.f24366a.hashCode() * 31;
        byte[] bArr = this.f24367b;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        jj5.g gVar = this.f24368c;
        return iHashCode2 + (gVar != null ? gVar.hashCode() : 0);
    }

    public String toString() {
        return "Request(classId=" + this.f24366a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f24367b) + ", outerClass=" + this.f24368c + ')';
    }
}
