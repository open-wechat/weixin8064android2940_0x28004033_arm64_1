package gu;

import android.content.Context;

@cv4.b
/* loaded from: classes12.dex */
public final class z3 extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public final w3 f256092d = new w3();

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginBrandEcs", "onAccountInitialized", null);
        super.onAccountInitialized(context);
        this.f256092d.alive();
        if (rg0.j1.a() && (!com.tencent.mm.sdk.platformtools.a0.c() || ((av.a2) ((yt.h3) bv4.n0.c(yt.h3.class))).sa())) {
            cv.a3 a3Var = cv.a3.f206169a;
            if (cv.w0.f206343a.j()) {
                if (cv.a3.f206172d) {
                    com.tencent.wechat.mm.biz.c0.f203086b.x();
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FlutterBizMsgBridge", "onWechatIntoActive hasInit=" + cv.a3.f206172d, null);
                }
            }
            r rVar = r.f256012a;
            if (rVar.f()) {
                cv.n2 n2Var = cv.n2.f206282a;
                if (rVar.f()) {
                    if (cv.n2.f206286e) {
                        com.tencent.wechat.aff.brand_service.u.f202671b.n();
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FlutterBrandServiceBridge", "onWechatIntoActive hasInit=" + cv.n2.f206286e, null);
                    }
                }
            } else {
                k.f255954a.b(false);
                ((av.a2) ((yt.h3) bv4.n0.c(yt.h3.class))).getClass();
                if (cv.a3.f206172d) {
                    com.tencent.wechat.mm.biz.c0.f203086b.F();
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FlutterBizMsgBridge", "resetBrandServiceDataMigrateStatusTemp hasInit=" + cv.a3.f206172d, null);
                }
            }
        }
        ((rd5.t0) rd5.t0.f344539d).g(y3.f256085d);
    }
}
