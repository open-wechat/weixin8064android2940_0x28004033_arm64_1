package r75;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f343013a;

    /* renamed from: b, reason: collision with root package name */
    public final int f343014b;

    public c(g gVar, String name, d type, long j16, int i16, int i17, kotlin.jvm.internal.i iVar) {
        name = (i17 & 1) != 0 ? "" : name;
        type = (i17 & 2) != 0 ? d.f343020d : type;
        j16 = (i17 & 4) != 0 ? System.nanoTime() : j16;
        i16 = (i17 & 8) != 0 ? -1 : i16;
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(type, "type");
        this.f343013a = j16;
        this.f343014b = i16;
    }
}
