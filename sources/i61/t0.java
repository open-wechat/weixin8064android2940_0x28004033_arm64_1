package i61;

import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class t0 implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f267280a;

    /* renamed from: b */
    public final /* synthetic */ int f267281b;

    /* renamed from: c */
    public final /* synthetic */ u0 f267282c;

    public t0(u0 u0Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f267282c = u0Var;
        this.f267280a = c0Var;
        this.f267281b = i16;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.b
    public void a(int i16, int i17, String str, Object obj) {
        m2.j("MicroMsg.OpenVoice.JsApiSubscribeVoIPMembers", "subscribe result result %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        int i18 = this.f267281b;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f267280a;
        u0 u0Var = this.f267282c;
        if (i16 == 0 && i17 == 0) {
            c0Var.a(i18, u0Var.o("ok"));
            return;
        }
        HashMap map = new HashMap();
        u0Var.C(map, u0Var.D(i16, i17));
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        c0Var.a(i18, u0Var.r(String.format("fail: %d, %d, %s, %d", numValueOf, numValueOf2, str, Long.valueOf(o2.INSTANCE.X)), map));
    }
}
