package hu0;

import com.tencent.mm.autogen.events.OnlineVideoEvent;
import dl.jn;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class k2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f265011d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f265012e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f265013f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w2 f265014g;

    public k2(w2 w2Var, String str, int i16, int i17) {
        this.f265014g = w2Var;
        this.f265011d = str;
        this.f265012e = i16;
        this.f265013f = i17;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        w2 w2Var = this.f265014g;
        HashMap map = (HashMap) w2Var.f265163f;
        String str = this.f265011d;
        dm.n nVar = (dm.n) map.get(str);
        if (nVar != null) {
            OnlineVideoEvent onlineVideoEvent = new OnlineVideoEvent();
            jn jnVar = onlineVideoEvent.f51936g;
            jnVar.f213290a = 3;
            jnVar.f213291b = 0;
            jnVar.f213292c = str;
            int i16 = this.f265012e;
            jnVar.f213293d = i16;
            int i17 = this.f265013f;
            jnVar.f213294e = i17;
            onlineVideoEvent.e();
            if (i16 != 0 || i17 < nVar.f214979x1) {
                return;
            }
            w2Var.j(aw0.b3.h(nVar.f214977v1, nVar.S1, nVar.O1), nVar.f214979x1, nVar.f214978w1, nVar);
        }
    }
}
