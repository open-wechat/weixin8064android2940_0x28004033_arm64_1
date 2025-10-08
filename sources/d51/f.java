package d51;

import ah0.v;
import com.tencent.mm.plugin.appbrand.widget.input.g1;
import com.tencent.mm.plugin.appbrand.widget.input.j2;

/* loaded from: classes6.dex */
public final class f implements j2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f208185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f208186e;

    public f(i iVar, g1 g1Var) {
        this.f208185d = iVar;
        this.f208186e = g1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void a(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void d(int i16) {
        this.f208185d.f208194h = i16;
        v.V(new e(this.f208186e, i16));
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public int getHeight() {
        return this.f208185d.f208194h;
    }
}
