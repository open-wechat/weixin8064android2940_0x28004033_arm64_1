package fj2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import sf2.d3;

/* loaded from: classes12.dex */
public final class y implements s64.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f229787a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dj2.m f229788b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d3 f229789c;

    public y(g0 g0Var, dj2.m mVar, d3 d3Var) {
        this.f229787a = g0Var;
        this.f229788b = mVar;
        this.f229789c = d3Var;
    }

    @Override // s64.v
    public void a(int i16, dm.n nVar) {
        g0 g0Var = this.f229787a;
        String str = g0Var.f229743h;
        StringBuilder sb6 = new StringBuilder("preload task on Start ");
        dj2.m mVar = this.f229788b;
        sb6.append(mVar);
        sb6.append(' ');
        sb6.append(i16);
        m2.j(str, sb6.toString(), null);
        if (i16 < 0 && ((dj2.m) g0Var.j("onPreloadCompleted", new x(g0Var, mVar))) != null) {
            g0Var.f229744i.d(mVar.Z1, "onPreloadCompleted start ret=" + i16 + " error", mVar, g0Var.f229739d.size(), g0Var.f229740e.size());
        }
        if (i16 == 0) {
            g0Var.f229744i.e(mVar.Z1, mVar, g0Var.f229739d.size(), g0Var.f229740e.size());
            fn2.y yVarXd = ((w6) n0.c(w6.class)).xd();
            String field_mediaId = mVar.field_mediaId;
            kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
            yVarXd.h(field_mediaId, mVar, this.f229789c);
        }
    }
}
