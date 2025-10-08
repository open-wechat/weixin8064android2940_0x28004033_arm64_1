package ap2;

/* loaded from: classes5.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public String f8556a;

    /* renamed from: b, reason: collision with root package name */
    public final s f8557b;

    /* renamed from: c, reason: collision with root package name */
    public int f8558c;

    public r(String choice, s settingItem, int i16) {
        kotlin.jvm.internal.o.g(choice, "choice");
        kotlin.jvm.internal.o.g(settingItem, "settingItem");
        this.f8556a = choice;
        this.f8557b = settingItem;
        this.f8558c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.o.b(this.f8556a, rVar.f8556a) && kotlin.jvm.internal.o.b(this.f8557b, rVar.f8557b) && this.f8558c == rVar.f8558c;
    }

    public int hashCode() {
        return (((this.f8556a.hashCode() * 31) + this.f8557b.hashCode()) * 31) + Integer.hashCode(this.f8558c);
    }

    public String toString() {
        return "VoteItem(choice=" + this.f8556a + ", settingItem=" + this.f8557b + ", itemType=" + this.f8558c + ')';
    }
}
