package fj2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class f0 implements wi2.r {

    /* renamed from: a */
    public final /* synthetic */ g0 f229731a;

    public f0(g0 g0Var) {
        this.f229731a = g0Var;
    }

    @Override // wi2.r
    public void a(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        g0 g0Var = this.f229731a;
        m2.e(g0Var.f229743h, "[onFormatChange] mediaId=".concat(mediaId), null);
        Iterator it = g0Var.f229742g.iterator();
        while (it.hasNext()) {
            ((wi2.r) it.next()).a(mediaId);
        }
        g0Var.a(mediaId, false, "onFormatChange");
        dl2.w wVar = dl2.w.f214876a;
        w6.h(dl2.w.c(wVar, mediaId, false, false, false, 14, null).D0());
        wVar.n(mediaId, 0L, 0L, -2);
    }

    @Override // wi2.r
    public void b(String mediaId, dj2.m task) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        g0 g0Var = this.f229731a;
        m2.e(g0Var.f229743h, "[onReject] mediaId=".concat(mediaId), null);
        Iterator it = g0Var.f229742g.iterator();
        while (it.hasNext()) {
            ((wi2.r) it.next()).b(mediaId, task);
        }
    }

    @Override // wi2.r
    public void c(String mediaId, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        g0 g0Var = this.f229731a;
        Iterator it = g0Var.f229742g.iterator();
        while (it.hasNext()) {
            ((wi2.r) it.next()).c(mediaId, task, i16, i17);
        }
        g0Var.h();
    }

    @Override // wi2.r
    public void d(String mediaId, String msg, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(task, "task");
        g0 g0Var = this.f229731a;
        Iterator it = g0Var.f229742g.iterator();
        while (it.hasNext()) {
            ((wi2.r) it.next()).d(mediaId, msg, task, i16, i17);
        }
        g0Var.h();
    }

    @Override // wi2.r
    public void e(String mediaId, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        Iterator it = this.f229731a.f229742g.iterator();
        while (it.hasNext()) {
            ((wi2.r) it.next()).e(mediaId, task, i16, i17);
        }
    }

    @Override // wi2.r
    public void f(String mediaId, int i16, int i17, String fileFormat, String codingFormat, dj2.m task) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(fileFormat, "fileFormat");
        kotlin.jvm.internal.o.g(codingFormat, "codingFormat");
        kotlin.jvm.internal.o.g(task, "task");
        Iterator it = this.f229731a.f229742g.iterator();
        while (it.hasNext()) {
            ((wi2.r) it.next()).f(mediaId, i16, i17, fileFormat, codingFormat, task);
        }
    }

    @Override // wi2.r
    public void g(String mediaId, int i16, long j16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        Iterator it = this.f229731a.f229742g.iterator();
        while (it.hasNext()) {
            ((wi2.r) it.next()).g(mediaId, i16, j16);
        }
    }

    @Override // wi2.r
    public void h(String mediaId, boolean z16, int i16, dj2.m task, long j16, int i17, int i18) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        dl2.w wVar = dl2.w.f214876a;
        if (!dl2.w.c(wVar, mediaId, false, false, false, 14, null).field_moovReady && z16) {
            wVar.k(mediaId, task.k());
        }
        g0 g0Var = this.f229731a;
        Iterator it = g0Var.f229742g.iterator();
        while (it.hasNext()) {
            ((wi2.r) it.next()).h(mediaId, z16, i16, task, j16, i17, i18);
        }
        g0Var.h();
    }
}
