package xh4;

import androidx.lifecycle.k0;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import i40.g0;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class m implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f423917d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f423918e;

    public m(n nVar, String str) {
        this.f423917d = nVar;
        this.f423918e = str;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        kr2 kr2VarP0;
        n nVar = this.f423917d;
        nVar.getClass();
        dz2.c cVar = new dz2.c();
        String str = this.f423918e;
        cVar.k(str);
        cVar.o(false);
        if (!x8.K0(str)) {
            ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0(str);
            dz2.a aVarY = (raVarI0 == null || (kr2VarP0 = raVarI0.P0(str)) == null) ? null : nVar.y(str, raVarI0, kr2VarP0, raVarI0.K.size());
            if (aVarY != null) {
                cVar.o(true);
                cVar.m(aVarY);
            }
        }
        JSONObject json = cVar.toJson();
        json.putOpt("retCode", "0");
        m2.j("MicroMsg.LiteAppJsApiObserveUniformReddot", "observeUniformReddot, result: " + json, null);
        long j16 = nVar.f134946e.f335423a;
        m2.j("MicroMsg.LiteAppJsApiObserveUniformReddot", "notifyJSEvent, liteAppUuid: " + j16 + ", funcName: onUniformReddotDataChanged, paramsJson: " + json, null);
        try {
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Ad(j16, "onUniformReddotDataChanged", json);
        } catch (Exception e16) {
            m2.n("MicroMsg.LiteAppJsApiObserveUniformReddot", e16, "notifyJSEvent", new Object[0]);
        }
    }
}
