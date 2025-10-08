package g51;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.xeffect.FaceTracker;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f236143d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t8 f236144e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f236145f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f236146g;

    public k(l lVar, f fVar, t8 t8Var, int i16) {
        this.f236146g = lVar;
        this.f236143d = fVar;
        this.f236144e = t8Var;
        this.f236145f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar;
        f fVar = this.f236143d;
        fVar.f236133c.clear();
        FaceTracker faceTracker = f.f236130d.f236131a;
        c cVar2 = c.ResultOK;
        c cVar3 = c.ResultStopFail;
        if (faceTracker != null) {
            faceTracker.a();
            f.f236130d.f236131a = null;
            cVar = cVar2;
        } else {
            cVar = cVar3;
        }
        int iA = fVar.a(cVar);
        HashMap map = new HashMap(1);
        map.put("errCode", Integer.valueOf(iA));
        this.f236144e.a(this.f236145f, this.f236146g.r(cVar == cVar2 ? "ok:stop ok" : cVar == cVar3 ? "fail:stop fail" : "fail:undefine error", map));
    }
}
