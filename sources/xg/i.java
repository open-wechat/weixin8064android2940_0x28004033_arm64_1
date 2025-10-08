package xg;

import dh.t0;
import yg.b3;

/* loaded from: classes11.dex */
public class i implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f423287a;

    public i(t tVar, u uVar) {
        this.f423287a = uVar;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        b3 b3Var = (b3) obj;
        u uVar = this.f423287a;
        uVar.c("batt_temp_sampling");
        uVar.g(b3Var.f436301c + "(mls)\t" + b3Var.f436299a + "(itv)");
        uVar.h("max", String.valueOf(b3Var.f436304f));
        uVar.h("min", String.valueOf(b3Var.f436305g));
        uVar.h("avg", String.valueOf(b3Var.f436306h));
        uVar.h("cnt", String.valueOf(b3Var.f436300b));
    }
}
