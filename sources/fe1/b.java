package fe1;

import com.tencent.mm.plugin.appbrand.widget.input.h3;
import com.tencent.mm.plugin.appbrand.widget.input.p3;
import com.tencent.mm.pluginsdk.ui.k0;

/* loaded from: classes12.dex */
public final class b implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f227996a;

    public b(u uVar) {
        this.f227996a = uVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        p3 p3Var = ((h3) this.f227996a).f86215a.f86406g;
        if (p3Var != null) {
            p3Var.a(str);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        p3 p3Var = ((h3) this.f227996a).f86215a.f86406g;
        if (p3Var != null) {
            p3Var.a("[DELETE_EMOTION]");
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
