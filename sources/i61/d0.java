package i61;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class d0 implements zh1.g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267198a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f267199b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0 f267200c;

    public d0(e0 e0Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f267200c = e0Var;
        this.f267198a = c0Var;
        this.f267199b = i16;
    }

    @Override // zh1.g0
    public void a(List list) {
        HashMap map = new HashMap();
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        boolean z16 = o2.INSTANCE.S;
        e0 e0Var = this.f267200c;
        int i16 = this.f267199b;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f267198a;
        if (z16) {
            map.put("join", Boolean.TRUE);
            c0Var.a(i16, e0Var.r("ok", map));
            m2.j("MicroMsg.OpenVoice.JsApiHasJoinVoIPChat", "hasVoIPChat:%b, now is voip talking", Boolean.valueOf(z16));
            return;
        }
        if (list == null || list.size() == 0) {
            map.put("join", Boolean.FALSE);
            c0Var.a(i16, e0Var.r("ok", map));
            m2.j("MicroMsg.OpenVoice.JsApiHasJoinVoIPChat", "ballInfoList is empty, hasVoIPChat false!", null);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int i17 = ((BallInfo) it.next()).f87634d;
            if (i17 == 17 || i17 == 19) {
                m2.j("MicroMsg.OpenVoice.JsApiHasJoinVoIPChat", "has appbrand doing voip", null);
                z16 = true;
                break;
            }
        }
        m2.j("MicroMsg.OpenVoice.JsApiHasJoinVoIPChat", "hasVoIPChat:%b", Boolean.valueOf(z16));
        map.put("join", Boolean.valueOf(z16));
        c0Var.a(i16, e0Var.r("ok", map));
    }
}
