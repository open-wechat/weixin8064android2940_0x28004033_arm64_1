package hl1;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2;

/* loaded from: classes6.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gl1.b f263149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gl1.a f263150e;

    public c(gl1.b bVar, gl1.a aVar) {
        this.f263149d = bVar;
        this.f263150e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p2 p2Var = p2.f89035a;
        gl1.b bVar = this.f263149d;
        il1.d.a(p2Var.c(bVar.f254256a, bVar.f254257b), new b(bVar, this.f263150e));
    }
}
