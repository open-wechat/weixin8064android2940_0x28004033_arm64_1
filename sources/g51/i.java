package g51;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.xeffect.FaceTracker;
import java.util.HashMap;
import lc0.a0;
import wm4.a3;
import wm4.d5;
import wm4.r3;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f236139d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t8 f236140e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f236141f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f236142g;

    public i(j jVar, f fVar, t8 t8Var, int i16) {
        this.f236142g = jVar;
        this.f236139d = fVar;
        this.f236140e = t8Var;
        this.f236141f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar;
        f fVar = this.f236139d;
        fVar.getClass();
        FaceTracker faceTracker = f.f236130d.f236131a;
        c cVar2 = c.ResultOK;
        c cVar3 = c.ResultInited;
        if (faceTracker == null) {
            ((kc0.k) ((a0) n0.c(a0.class))).getClass();
            a3 a3Var = a3.f393682a;
            ((kc0.k) ((a0) n0.c(a0.class))).getClass();
            d5.a();
            f.f236130d.f236131a = new FaceTracker(r3.a(r3.f393915a, null, false, null, 7, null));
            cVar = cVar2;
        } else {
            cVar = cVar3;
        }
        int iA = fVar.a(cVar);
        HashMap map = new HashMap(1);
        map.put("errCode", Integer.valueOf(iA));
        this.f236140e.a(this.f236141f, this.f236142g.r(cVar == cVar2 ? "ok:init ok" : cVar == cVar3 ? "fail: already init" : cVar == c.ResultInitFail ? "fail:init fail" : "fail:undefine error", map));
    }
}
