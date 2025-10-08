package fj2;

/* loaded from: classes12.dex */
public final class e implements wi2.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f229715a;

    public e(f fVar) {
        this.f229715a = fVar;
    }

    @Override // wi2.r
    public void a(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
    }

    @Override // wi2.r
    public void b(String mediaId, dj2.m task) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
    }

    @Override // wi2.r
    public void c(String mediaId, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        f.r0(this.f229715a, i16, i17);
    }

    @Override // wi2.r
    public void d(String mediaId, String msg, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(task, "task");
        f.r0(this.f229715a, i16, i17);
    }

    @Override // wi2.r
    public void e(String mediaId, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        f fVar = this.f229715a;
        fVar.getClass();
        if (i17 + i16 <= 0) {
            return;
        }
        ah0.v.V(new b(fVar));
    }

    @Override // wi2.r
    public void f(String mediaId, int i16, int i17, String fileFormat, String codingFormat, dj2.m task) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(fileFormat, "fileFormat");
        kotlin.jvm.internal.o.g(codingFormat, "codingFormat");
        kotlin.jvm.internal.o.g(task, "task");
    }

    @Override // wi2.r
    public void g(String mediaId, int i16, long j16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
    }

    @Override // wi2.r
    public void h(String mediaId, boolean z16, int i16, dj2.m task, long j16, int i17, int i18) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        f fVar = this.f229715a;
        fVar.getClass();
        ah0.v.V(new d(fVar));
        f.r0(fVar, i17, i18);
    }
}
