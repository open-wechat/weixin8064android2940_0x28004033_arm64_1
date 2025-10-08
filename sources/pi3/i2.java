package pi3;

import vj.k6;

/* loaded from: classes3.dex */
public final class i2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f327598d;

    public i2(q2 q2Var) {
        this.f327598d = q2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        qe0.z0 z0Var = ((qe0.y0) obj).f335985a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "observeMosaicState >> type: " + z0Var, null);
        int iOrdinal = z0Var.ordinal();
        k6 k6Var = k6.MOSAIC;
        q2 q2Var = this.f327598d;
        if (iOrdinal == 1) {
            qq4.q qVar = q2Var.f327655p;
            if (qVar != null) {
                new qq4.a((qq4.n) qVar).a(k6Var);
            }
            qq4.q qVar2 = q2Var.f327655p;
            if (qVar2 != null) {
                new qq4.a((qq4.n) qVar2).b(k6Var, 0, Boolean.TRUE);
            }
            yi3.h hVar = yi3.h.f437076a;
            yi3.h.c(hVar, "KEY_CLICK_MOSAIC_COUNT_INT", 0, 2, null);
            hVar.b(8);
            return;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                q2Var.F();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "unSelect all mosaic", null);
                return;
            } else {
                qq4.q qVar3 = q2Var.f327655p;
                if (qVar3 != null) {
                    new qq4.a((qq4.n) qVar3).b(k6Var, -3, null);
                    return;
                }
                return;
            }
        }
        qq4.q qVar4 = q2Var.f327655p;
        if (qVar4 != null) {
            new qq4.a((qq4.n) qVar4).a(k6Var);
        }
        qq4.q qVar5 = q2Var.f327655p;
        if (qVar5 != null) {
            new qq4.a((qq4.n) qVar5).b(k6Var, 1, Boolean.TRUE);
        }
        yi3.h hVar2 = yi3.h.f437076a;
        yi3.h.c(hVar2, "KEY_CLICK_BRUSH_COUNT_INT", 0, 2, null);
        hVar2.b(9);
    }
}
