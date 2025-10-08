package ev0;

import com.tencent.mm.modelbase.n2;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t f224141d;

    /* renamed from: e */
    public final /* synthetic */ w f224142e;

    public v(t tVar, w wVar) {
        this.f224141d = tVar;
        this.f224142e = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m2.j("MicroMsg.NetSceneInit.dkInit", "postToWorker callback onSceneEnd", null);
        t tVar = this.f224141d;
        u0 u0Var = tVar.f224124h;
        w wVar = this.f224142e;
        if (u0Var != null) {
            u0Var.onSceneEnd(wVar.f224144b, wVar.f224145c, wVar.f224146d, wVar.f224147e);
        }
        wVar.f224143a.b(wVar.f224144b, wVar.f224145c, tVar.f224127n, tVar.f224121e);
        n2.f66615a.a();
        m5.a.b("newinit", 10086);
    }
}
