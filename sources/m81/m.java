package m81;

import af.m0;
import com.tencent.mm.plugin.appbrand.pip.y;

/* loaded from: classes8.dex */
public class m implements m0 {

    /* renamed from: a */
    public final /* synthetic */ n f303325a;

    public m(n nVar) {
        this.f303325a = nVar;
    }

    @Override // af.m0
    public void a() {
    }

    @Override // af.m0
    public void d(boolean z16) {
        n nVar = this.f303325a;
        l61.m mVar = nVar.f303326a;
        if (mVar != null) {
            ((y) mVar).e(nVar, z16);
        } else {
            nVar.f303327b = z16 ? 2 : 3;
        }
    }

    @Override // af.m0
    public void f() {
        n nVar = this.f303325a;
        l61.m mVar = nVar.f303326a;
        if (mVar != null) {
            ((y) mVar).f(nVar);
        } else {
            nVar.f303327b = 7;
        }
    }

    @Override // af.m0
    public void i() {
        n nVar = this.f303325a;
        l61.m mVar = nVar.f303326a;
        if (mVar != null) {
            ((y) mVar).c(nVar);
        } else {
            nVar.f303327b = 0;
        }
    }

    @Override // af.m0
    public void l() {
        n nVar = this.f303325a;
        l61.m mVar = nVar.f303326a;
        if (mVar != null) {
            ((y) mVar).b(nVar);
        } else {
            nVar.f303327b = 1;
        }
    }

    @Override // af.m0
    public void onPause() {
        n nVar = this.f303325a;
        l61.m mVar = nVar.f303326a;
        if (mVar != null) {
            ((y) mVar).d(nVar);
        } else {
            nVar.f303327b = 4;
        }
    }

    @Override // af.m0
    public void onStop() {
        n nVar = this.f303325a;
        l61.m mVar = nVar.f303326a;
        if (mVar != null) {
            ((y) mVar).d(nVar);
        } else {
            nVar.f303327b = 4;
        }
    }
}
