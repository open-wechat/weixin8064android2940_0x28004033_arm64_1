package q80;

import java.util.List;

/* loaded from: classes5.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f333617a;

    /* renamed from: b, reason: collision with root package name */
    public final int f333618b;

    public s0(List list, int i16) {
        this.f333617a = list;
        this.f333618b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return kotlin.jvm.internal.o.b(this.f333617a, s0Var.f333617a) && this.f333618b == s0Var.f333618b;
    }

    public int hashCode() {
        List list = this.f333617a;
        return ((list == null ? 0 : list.hashCode()) * 31) + Integer.hashCode(this.f333618b);
    }

    public String toString() {
        return "RingtoneUiState(ringtones=" + this.f333617a + ", uiState=" + this.f333618b + ')';
    }
}
