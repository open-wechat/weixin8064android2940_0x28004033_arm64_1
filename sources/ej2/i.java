package ej2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import sf2.d3;

/* loaded from: classes12.dex */
public final class i implements wi2.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f221759a;

    public i(b0 b0Var) {
        this.f221759a = b0Var;
    }

    @Override // wi2.r
    public void a(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        b0 b0Var = this.f221759a;
        m2.e(b0Var.f221749g, "[onFormatChange] mediaId=".concat(mediaId), null);
        b0Var.a(mediaId, false, "onFormatChange");
        dl2.w wVar = dl2.w.f214876a;
        w6.h(dl2.w.c(wVar, mediaId, false, false, false, 14, null).D0());
        wVar.n(mediaId, 0L, 0L, -2);
    }

    @Override // wi2.r
    public void b(String mediaId, dj2.m task) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        m2.e(this.f221759a.f221749g, "[onReject] mediaId=".concat(mediaId), null);
    }

    @Override // wi2.r
    public void c(String mediaId, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        this.f221759a.e();
    }

    @Override // wi2.r
    public void d(String mediaId, String msg, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(task, "task");
        this.f221759a.e();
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
        dl2.w wVar = dl2.w.f214876a;
        d3 d3VarC = dl2.w.c(wVar, mediaId, false, false, false, 14, null);
        b0 b0Var = this.f221759a;
        b0Var.f221743a.getClass();
        if (!d3VarC.field_moovReady && z16) {
            wVar.k(mediaId, task.k());
        }
        b0Var.e();
    }
}
