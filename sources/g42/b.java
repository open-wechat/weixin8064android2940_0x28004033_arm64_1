package g42;

import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f236008a;

    public b(Boolean bool) {
        this.f236008a = bool;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && o.b(this.f236008a, ((b) obj).f236008a);
    }

    public int hashCode() {
        Boolean bool = this.f236008a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        return "FinderFeedFlowAdExtra(isHiddenAdsTag=" + this.f236008a + ')';
    }
}
