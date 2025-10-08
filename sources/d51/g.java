package d51;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.pluginsdk.ui.k0;

/* loaded from: classes6.dex */
public final class g implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f208187a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t8 f208188b;

    public g(i iVar, t8 t8Var) {
        this.f208187a = iVar;
        this.f208188b = t8Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        this.f208187a.f208193g.x(str, this.f208188b);
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        this.f208187a.f208193g.x("[DELETE_EMOTION]", this.f208188b);
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
        this.f208187a.f208193g.x("[DONE_EMOTION]", this.f208188b);
    }
}
