package i83;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import ui3.y;
import ui3.z;
import vj.b8;
import vj.k6;

/* loaded from: classes3.dex */
public final class c implements b8 {

    /* renamed from: a */
    public final /* synthetic */ g f268298a;

    public c(g gVar) {
        this.f268298a = gVar;
    }

    @Override // vj.b8
    public void a(k6 features) {
        o.g(features, "features");
        m2.j("MicroMsg.MultiTalkEditPhotoContainerPlugin", "[onSelectedFeature] features:%s", features.name());
        if (features == k6.DEFAULT) {
            z.p(this.f268298a.f268303e, y.O1, null, 2, null);
        }
    }

    @Override // vj.b8
    public void b(k6 features, int i16, Object obj) {
        o.g(features, "features");
        m2.j("MicroMsg.MultiTalkEditPhotoContainerPlugin", "[onSelectedDetailFeature] features:%s index:%s", features.name(), Integer.valueOf(i16));
    }

    @Override // vj.b8
    public void c(boolean z16) {
    }
}
