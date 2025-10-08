package sf2;

/* loaded from: classes2.dex */
public final class p extends c75.w implements com.tencent.mm.plugin.finder.feed.model.internal.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final long f355512d;

    /* renamed from: e, reason: collision with root package name */
    public final String f355513e;

    /* renamed from: f, reason: collision with root package name */
    public int f355514f;

    public p(long j16, String objectNonceId, int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 4) != 0 ? 0 : i16;
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        this.f355512d = j16;
        this.f355513e = objectNonceId;
        this.f355514f = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return -4;
    }
}
