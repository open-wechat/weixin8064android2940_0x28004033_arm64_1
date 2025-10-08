package ki3;

import vj.b8;
import vj.k6;

/* loaded from: classes3.dex */
public final class k0 implements b8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f290107a;

    public k0(p0 p0Var) {
        this.f290107a = p0Var;
    }

    @Override // vj.b8
    public void a(k6 features) {
        kotlin.jvm.internal.o.g(features, "features");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoPluginLayout", "[onSelectedFeature] features:%s", features.name());
        if (features == k6.DEFAULT) {
            ui3.z.p(this.f290107a.f290177e, ui3.y.O1, null, 2, null);
        }
    }

    @Override // vj.b8
    public void b(k6 features, int i16, Object obj) {
        kotlin.jvm.internal.o.g(features, "features");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoPluginLayout", "[onSelectedDetailFeature] features:%s index:%s", features.name(), Integer.valueOf(i16));
    }

    @Override // vj.b8
    public void c(boolean z16) {
    }
}
