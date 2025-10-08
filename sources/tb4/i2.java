package tb4;

import vj.b8;
import vj.k6;

/* loaded from: classes3.dex */
public final class i2 implements b8 {

    /* renamed from: a */
    public final /* synthetic */ l2 f363134a;

    public i2(l2 l2Var) {
        this.f363134a = l2Var;
    }

    @Override // vj.b8
    public void a(k6 features) {
        kotlin.jvm.internal.o.g(features, "features");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiPhotoEditContainerPlugin", "[onSelectedFeature] features:%s", features.name());
        if (features == k6.DEFAULT) {
            ui3.z.p(this.f363134a.f289929d, ui3.y.O1, null, 2, null);
        }
    }

    @Override // vj.b8
    public void b(k6 features, int i16, Object obj) {
        kotlin.jvm.internal.o.g(features, "features");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiPhotoEditContainerPlugin", "[onSelectedDetailFeature] features:%s index:%s", features.name(), Integer.valueOf(i16));
    }

    @Override // vj.b8
    public void c(boolean z16) {
    }
}
