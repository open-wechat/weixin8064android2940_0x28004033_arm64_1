package ia1;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class k extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f268765e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f268766f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f268767g;

    public k(q qVar, r rVar, n nVar) {
        this.f268767g = qVar;
        this.f268765e = rVar;
        this.f268766f = nVar;
    }

    @Override // de5.g
    public String getKey() {
        return "AppBrandNetworkRequest@" + this.f268765e.f268835j;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        r rVar = this.f268765e;
        m2.e("MicroMsg.AppBrandNetworkRequest", "call cronet time out taskid:%s,timeout:%d,url:%s", rVar.f268835j, Integer.valueOf(rVar.f268826a), rVar.f268828c);
        if (rVar.f268841p) {
            m2.e("MicroMsg.AppBrandNetworkRequest", "call cronet time out already callback", null);
        } else {
            rVar.f268841p = true;
            HashMap map = new HashMap();
            map.put("requestURL", rVar.f268828c);
            this.f268767g.c(this.f268766f, "fail", "fail:time out", rVar.f268835j, null, 5, map);
        }
        j0.D(1095L, 6L, 1L);
        if (x8.K0(rVar.f268837l)) {
            return;
        }
        CronetLogic.cancelCronetTask(rVar.f268837l);
    }
}
