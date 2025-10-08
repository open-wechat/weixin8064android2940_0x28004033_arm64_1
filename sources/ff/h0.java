package ff;

/* loaded from: classes8.dex */
public final class h0 extends af.f {

    /* renamed from: c, reason: collision with root package name */
    public static final f0 f228503c = new f0();

    /* renamed from: b, reason: collision with root package name */
    public final e0 f228504b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i0 pluginHandler) {
        super(pluginHandler);
        kotlin.jvm.internal.o.g(pluginHandler, "pluginHandler");
        this.f228504b = new e0(pluginHandler);
    }

    @Override // af.x
    public l61.e a() {
        return f228503c;
    }

    @Override // af.x
    public l61.k b() {
        return g0.f228501a;
    }

    @Override // af.x
    public l61.j c() {
        return this.f228504b;
    }
}
