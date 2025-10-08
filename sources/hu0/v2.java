package hu0;

import com.tencent.mm.autogen.events.OnlineVideoEvent;
import dl.jn;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f265131d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f265132e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f265133f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w2 f265134g;

    public v2(w2 w2Var, String str, int i16, int i17) {
        this.f265134g = w2Var;
        this.f265131d = str;
        this.f265132e = i16;
        this.f265133f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        HashMap map = (HashMap) this.f265134g.f265163f;
        String str = this.f265131d;
        dm.n nVar = (dm.n) map.get(str);
        if (nVar != null) {
            dm.m mVar = nVar.T1;
            int i16 = this.f265133f;
            int i17 = this.f265132e;
            if (mVar != null) {
                mVar.onDataAvailable(this.f265131d, i17, i16);
            }
            OnlineVideoEvent onlineVideoEvent = new OnlineVideoEvent();
            jn jnVar = onlineVideoEvent.f51936g;
            jnVar.f213290a = 2;
            jnVar.f213291b = 0;
            jnVar.f213292c = str;
            jnVar.f213293d = i17;
            jnVar.f213294e = i16;
            onlineVideoEvent.e();
        }
    }
}
