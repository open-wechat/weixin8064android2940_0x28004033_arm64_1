package fu2;

/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public boolean f233650a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f233651b;

    public d(boolean z16, boolean z17, boolean z18) {
        this.f233650a = z17;
        this.f233651b = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        dVar.getClass();
        return this.f233650a == dVar.f233650a && this.f233651b == dVar.f233651b;
    }

    public int hashCode() {
        return (((Boolean.hashCode(true) * 31) + Boolean.hashCode(this.f233650a)) * 31) + Boolean.hashCode(this.f233651b);
    }

    public String toString() {
        return "MyRoomFooterDataWrapper(isShowFooter=true, isExpanded=" + this.f233650a + ", hasUnreadMsg=" + this.f233651b + ')';
    }
}
