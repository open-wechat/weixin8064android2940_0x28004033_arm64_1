package qe0;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final d1 f335886a;

    /* renamed from: b, reason: collision with root package name */
    public final k f335887b;

    public i(d1 operateType, k stateData) {
        kotlin.jvm.internal.o.g(operateType, "operateType");
        kotlin.jvm.internal.o.g(stateData, "stateData");
        this.f335886a = operateType;
        this.f335887b = stateData;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f335886a == iVar.f335886a && kotlin.jvm.internal.o.b(this.f335887b, iVar.f335887b);
    }

    public int hashCode() {
        return (this.f335886a.hashCode() * 31) + this.f335887b.hashCode();
    }

    public String toString() {
        return "EditDataEvent(operateType=" + this.f335886a + ", stateData=" + this.f335887b + ')';
    }
}
