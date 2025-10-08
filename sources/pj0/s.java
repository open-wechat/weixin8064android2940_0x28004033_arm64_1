package pj0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class s implements p {

    /* renamed from: a */
    public final /* synthetic */ t f327764a;

    public s(t tVar) {
        this.f327764a = tVar;
    }

    @Override // pj0.p
    public void a(d dVar, u status) {
        r task = (r) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        StringBuilder sb6 = new StringBuilder("[onLoaderFin] name=");
        t tVar = this.f327764a;
        sb6.append(tVar.f327765a);
        sb6.append(" status=");
        sb6.append(status);
        m2.j("Loader.SingleTaskExecutor", sb6.toString(), null);
        tVar.f327768d = false;
        tVar.c();
    }
}
