package d95;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final m f209318a;

    /* renamed from: b, reason: collision with root package name */
    public final n f209319b;

    /* renamed from: c, reason: collision with root package name */
    public final p f209320c;

    public b(m codecProvider, n configProvider, p dataCallbackProxy) {
        kotlin.jvm.internal.o.g(codecProvider, "codecProvider");
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        kotlin.jvm.internal.o.g(dataCallbackProxy, "dataCallbackProxy");
        this.f209318a = codecProvider;
        this.f209319b = configProvider;
        this.f209320c = dataCallbackProxy;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f209318a, bVar.f209318a) && kotlin.jvm.internal.o.b(this.f209319b, bVar.f209319b) && kotlin.jvm.internal.o.b(this.f209320c, bVar.f209320c);
    }

    public int hashCode() {
        return (((this.f209318a.hashCode() * 31) + this.f209319b.hashCode()) * 31) + this.f209320c.hashCode();
    }

    public String toString() {
        return "CodecContext(codecProvider=" + this.f209318a + ", configProvider=" + this.f209319b + ", dataCallbackProxy=" + this.f209320c + ')';
    }
}
