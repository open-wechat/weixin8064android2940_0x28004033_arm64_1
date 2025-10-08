package ki3;

import vj.b8;
import vj.k6;

/* loaded from: classes3.dex */
public final class t1 implements b8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b2 f290279a;

    public t1(b2 b2Var) {
        this.f290279a = b2Var;
    }

    @Override // vj.b8
    public void a(k6 features) {
        kotlin.jvm.internal.o.g(features, "features");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoPluginLayout", "[onSelectedFeature] features:%s", features.name());
        if (features == k6.DEFAULT) {
            ui3.z.p(this.f290279a.f289953e, ui3.y.O1, null, 2, null);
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
