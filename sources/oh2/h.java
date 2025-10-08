package oh2;

import android.os.SystemClock;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import nt0.kc;
import pg2.z;
import qh2.s;
import qp2.x;
import rg0.j1;
import to2.q2;
import wq4.al2;

/* loaded from: classes9.dex */
public final class h extends c implements u0 {

    /* renamed from: o */
    public al2 f319609o;

    /* renamed from: p */
    public int f319610p;

    /* renamed from: q */
    public z f319611q;

    /* renamed from: r */
    public String f319612r = "12";

    /* renamed from: s */
    public final nh2.a f319613s = new nh2.a();

    @Override // oh2.c
    public void b() {
        al2 al2Var = this.f319609o;
        if (al2Var == null) {
            o.o("contextObj");
            throw null;
        }
        m2.j(this.f319591d, "fetchLiveSquareTabs, contextObj:" + al2Var, null);
        this.f319597m.c("doScene");
        s sVar = s.f337091a;
        m2.j("FinderNearbyLiveLoadingReporter", "tickTabCgiStart", null);
        s.f337099i = kc.c();
        this.f319611q = new z(al2Var, this.f319610p, null, null, null, null, 60, null);
        j1.d().a(4210, this);
        j1.d().g(this.f319611q);
    }

    @Override // oh2.c
    public void h() {
        String memoryCacheFlag = this.f319612r;
        nh2.a aVar = this.f319613s;
        aVar.getClass();
        o.g(memoryCacheFlag, "memoryCacheFlag");
        m2.j("PreloadCacheManager", "getPreloadSquareTabsCache memoryCacheFlag:".concat(memoryCacheFlag), null);
        q2 q2Var = aVar.f311503a;
        q2Var.getClass();
        x xVar = (x) q2Var.f366341g.get(memoryCacheFlag);
        boolean z16 = true;
        if (xVar != null && !d(xVar)) {
            this.f319594g = xVar;
            c(xVar, f.f319607d);
            z16 = false;
        }
        if (z16) {
            super.h();
        } else {
            m2.j(this.f319591d, "startPreload return for use cache tabs.", null);
        }
    }

    @Override // oh2.c
    public void i() {
        j1.d().s(4210, this);
        super.i();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        o.g(scene, "scene");
        m2.j(this.f319591d, "onSceneEnd errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scene:" + scene, null);
        this.f319597m.c("onSceneEnd");
        s sVar = s.f337091a;
        m2.j("FinderNearbyLiveLoadingReporter", "tickTabCgiEnd", null);
        s.f337100j = kc.c() - s.f337099i;
        x xVar = new x(i16, i17, str, scene, SystemClock.elapsedRealtime());
        this.f319594g = xVar;
        String memoryCacheFlag = this.f319612r;
        nh2.a aVar = this.f319613s;
        aVar.getClass();
        o.g(memoryCacheFlag, "memoryCacheFlag");
        m2.j("PreloadCacheManager", "storePreloadSquareTabsCache memoryCacheFlag:".concat(memoryCacheFlag), null);
        q2 q2Var = aVar.f311503a;
        q2Var.getClass();
        q2Var.f366341g.put(memoryCacheFlag, xVar);
        c(this.f319594g, new g(this));
    }
}
