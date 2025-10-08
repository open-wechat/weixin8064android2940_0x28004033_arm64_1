package tw2;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.feature.finder.live.v4;
import ei0.v0;
import qb2.nc;
import s00.x0;

@cv4.b(dependencies = {j20.x.class})
/* loaded from: classes8.dex */
public final class y extends bv4.w implements q0 {

    /* renamed from: d, reason: collision with root package name */
    public m0 f367522d;

    /* renamed from: e, reason: collision with root package name */
    public int f367523e;

    /* renamed from: f, reason: collision with root package name */
    public int f367524f;

    public final void aa(boolean z16) {
        lf0.g gVar = new lf0.g();
        gVar.h(ProviderConstants.API_PATH, "setCustomCaptureGLSyncMode");
        lf0.g gVar2 = new lf0.g();
        gVar2.o("mode", z16 ? 1 : 0);
        gVar.h("params", gVar2);
        x0 x0Var = (x0) bv4.n0.c(x0.class);
        String string = gVar.toString();
        ((v4) x0Var).getClass();
        v0 v0Var = nc.f334685c;
        if (v0Var != null) {
            v0Var.y(string);
        }
    }
}
