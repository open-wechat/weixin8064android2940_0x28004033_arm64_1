package pi3;

import vj.k6;

/* loaded from: classes3.dex */
public final class m2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f327616d;

    public m2(q2 q2Var) {
        this.f327616d = q2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        qq4.q qVar;
        qe0.o oVar = (qe0.o) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "FUNC_CROP >> " + oVar.f335922b, null);
        if (!oVar.f335922b || (qVar = this.f327616d.f327655p) == null) {
            return;
        }
        new qq4.a((qq4.n) qVar).a(k6.CROP_PHOTO);
    }
}
