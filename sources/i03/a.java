package i03;

import bv4.n0;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.feature.lite.i;
import i40.g0;

/* loaded from: classes8.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f265986d;

    public a(c cVar) {
        this.f265986d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g0 g0Var = (g0) n0.c(g0.class);
        c cVar = this.f265986d;
        WxaLiteAppInfo wxaLiteAppInfoZb = ((i) g0Var).Zb(cVar.f265991b);
        if (wxaLiteAppInfoZb != null) {
            cVar.f265992c = wxaLiteAppInfoZb.path + "/pkg/";
        }
    }
}
