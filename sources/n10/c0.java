package n10;

import com.tencent.mm.pluginsdk.ui.z2;
import vr.d2;

/* loaded from: classes3.dex */
public final class c0 implements z2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f308105a;

    public c0(i0 i0Var) {
        this.f308105a = i0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.z2
    public void a() {
        this.f308105a.f308121i = false;
        iw0.i iVar = ((l50.m) ((d2) bv4.n0.c(d2.class))).f295824d;
        if (iVar != null) {
            iVar.f();
        }
        iw0.i iVar2 = ((l50.m) ((d2) bv4.n0.c(d2.class))).f295824d;
        if (iVar2 != null) {
            iVar2.f273159f = 4;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.z2
    public void b() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.z2
    public void c(int i16) {
        iw0.i iVar = ((l50.m) ((d2) bv4.n0.c(d2.class))).f295824d;
        if (iVar != null) {
            iVar.h(i16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.z2
    public void d() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.z2
    public void e(int i16) {
        gw0.v vVar;
        iw0.i iVar = ((l50.m) ((d2) bv4.n0.c(d2.class))).f295824d;
        if (iVar == null || (vVar = iVar.f273166m) == null) {
            return;
        }
        vVar.g(i16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.z2
    public void f() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.z2
    public void g(int i16) {
        this.f308105a.f308121i = true;
        iw0.i iVar = ((l50.m) ((d2) bv4.n0.c(d2.class))).f295824d;
        if (iVar != null) {
            iVar.e(i16);
        }
    }
}
