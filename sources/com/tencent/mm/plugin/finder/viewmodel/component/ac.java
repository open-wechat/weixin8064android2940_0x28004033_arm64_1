package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class ac implements wi2.r {

    /* renamed from: a, reason: collision with root package name */
    public final zk5.w f125739a = zk5.z.a(0, null, null, 7, null);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xc f125740b;

    public ac(xc xcVar) {
        this.f125740b = xcVar;
    }

    @Override // wi2.r
    public void a(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlinx.coroutines.l.d(this.f125740b.getLifecycleScope(), null, null, new xb(this, mediaId, null), 3, null);
    }

    @Override // wi2.r
    public void b(String mediaId, dj2.m task) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        kotlinx.coroutines.l.d(this.f125740b.getLifecycleScope(), null, null, new yb(this, mediaId, null), 3, null);
    }

    @Override // wi2.r
    public void c(String mediaId, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        kotlinx.coroutines.l.d(this.f125740b.getLifecycleScope(), null, null, new vb(this, mediaId, null), 3, null);
    }

    @Override // wi2.r
    public void d(String mediaId, String msg, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(task, "task");
        kotlinx.coroutines.l.d(this.f125740b.getLifecycleScope(), null, null, new wb(this, mediaId, null), 3, null);
    }

    @Override // wi2.r
    public void e(String mediaId, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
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
        kotlinx.coroutines.l.d(this.f125740b.getLifecycleScope(), null, null, new zb(this, mediaId, null), 3, null);
    }
}
