package a85;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final n f1597a;

    /* renamed from: b, reason: collision with root package name */
    public final o f1598b;

    /* renamed from: c, reason: collision with root package name */
    public final q f1599c;

    public b(n codecProvider, o configProvider, q dataCallbackProxy) {
        kotlin.jvm.internal.o.g(codecProvider, "codecProvider");
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        kotlin.jvm.internal.o.g(dataCallbackProxy, "dataCallbackProxy");
        this.f1597a = codecProvider;
        this.f1598b = configProvider;
        this.f1599c = dataCallbackProxy;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f1597a, bVar.f1597a) && kotlin.jvm.internal.o.b(this.f1598b, bVar.f1598b) && kotlin.jvm.internal.o.b(this.f1599c, bVar.f1599c);
    }

    public int hashCode() {
        return (((this.f1597a.hashCode() * 31) + this.f1598b.hashCode()) * 31) + this.f1599c.hashCode();
    }

    public String toString() {
        return "CodecContext(codecProvider=" + this.f1597a + ", configProvider=" + this.f1598b + ", dataCallbackProxy=" + this.f1599c + ')';
    }
}
