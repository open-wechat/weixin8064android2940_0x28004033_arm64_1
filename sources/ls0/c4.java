package ls0;

import android.content.Context;
import android.opengl.EGLContext;
import android.os.Handler;
import android.os.Looper;
import com.tencent.maas.MJMaasCore;
import com.tencent.maas.camstudio.MJCDNBridgeService;
import com.tencent.mm.xeffect.XEffectLog;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public final class c4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJMaasCore.EnvironmentParams f299491d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(MJMaasCore.EnvironmentParams environmentParams) {
        super(1);
        this.f299491d = environmentParams;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws InterruptedException {
        MJMaasCore.TemplateServiceParams templateServiceParams;
        MJMaasCore.OnComplete it = (MJMaasCore.OnComplete) obj;
        kotlin.jvm.internal.o.g(it, "it");
        g5 g5Var = g5.f299614a;
        g5Var.q().p(z3.f300204a);
        MJMaasCore.ILinkContextParams iLinkContextParams = new MJMaasCore.ILinkContextParams(new MJMaasCore.ILinkContextParamsExternalManaged());
        w2 w2Var = w2.f300102d;
        EGLContext eGLContext = null;
        if (w2Var.d()) {
            w2Var.b(true);
            CountDownLatch countDownLatch = w2.f300119x;
            if (countDownLatch != null) {
                countDownLatch.await();
            }
            StringBuilder sb6 = new StringBuilder("getEglContext ");
            um0.h hVar = w2.f300105g;
            sb6.append(hVar != null ? hVar.f374258c : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMJCaptureSessionPreload", sb6.toString(), null);
            um0.h hVar2 = w2.f300105g;
            if (hVar2 != null) {
                eGLContext = hVar2.f374258c;
            }
        }
        MJMaasCore.RenderingParams renderingParams = new MJMaasCore.RenderingParams(false, ((oy1.e) g5Var.p()).sa(iw1.c0.clicfg_finder_maas_core_preload_img_seq_enable, 0) == 1, "", eGLContext);
        MJMaasCore mJMaasCoreQ = g5Var.q();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        MJMaasCore.ILinkParams iLinkParams = new MJMaasCore.ILinkParams(iLinkContextParams, "wechat", "", "", b4.f299460a);
        MJMaasCore.EnvironmentParams environmentParams = this.f299491d;
        MJMaasCore.LoggingParams loggingParams = new MJMaasCore.LoggingParams(XEffectLog.a(), MJMaasCore.LogLevel.INFO);
        MJMaasCore.WarmupParams warmupParams = new MJMaasCore.WarmupParams(com.tencent.mm.vfs.w6.i(zs0.c.f447277g.d(), false), com.tencent.mm.vfs.w6.i(zs0.c.f447278h.d(), false), false);
        int iSa = ((oy1.e) g5Var.p()).sa(iw1.c0.clicfg_finder_miaojian_finder_camo_use_cdn_download, 0);
        MJMaasCore.TemplateServiceProvider templateServiceProvider = g5.f299629p;
        ys0.j jVar = ys0.j.f439122a;
        if (iSa == 1) {
            defpackage.p pVar = new defpackage.p();
            g5.f299636w = pVar;
            g5.f299635v = new MJCDNBridgeService(new Handler(Looper.getMainLooper()), pVar);
            pVar.f323546d = new WeakReference(g5.f299635v);
            ys0.o oVar = ys0.o.f439136a;
            templateServiceParams = new MJMaasCore.TemplateServiceParams(jVar, templateServiceProvider, g5.f299635v);
        } else {
            ys0.o oVar2 = ys0.o.f439136a;
            templateServiceParams = new MJMaasCore.TemplateServiceParams(jVar, templateServiceProvider);
        }
        return mJMaasCoreQ.r(context, iLinkParams, environmentParams, loggingParams, warmupParams, templateServiceParams, renderingParams, it);
    }
}
