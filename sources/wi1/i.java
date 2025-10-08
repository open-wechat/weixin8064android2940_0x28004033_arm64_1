package wi1;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import j11.w0;
import java.io.IOException;
import java.lang.ref.WeakReference;
import wq4.rx;

/* loaded from: classes4.dex */
public final class i extends a {
    public i() {
        q[] qVarArr = q.f392200d;
    }

    @Override // wi1.g
    public boolean a(BizComSchIntermediateUI ui6, b context, com.tencent.mm.protobuf.g actionBuffer, com.tencent.mm.protobuf.g gVar, String str) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(actionBuffer, "actionBuffer");
        l lVar = l.f392195a;
        if (!lVar.a(c.f392190d, context, lVar.b())) {
            return false;
        }
        ui6.f88457h = true;
        rx rxVar = new rx();
        try {
            rxVar.parseFrom(actionBuffer.g());
            w0 w0Var = new w0();
            w0Var.f275952b = rxVar.f409373d;
            w0Var.f275950a = rxVar.f409374e;
            w0Var.f275960f = rxVar.f409375f;
            w0Var.f275954c = rxVar.f409376g;
            w0Var.f275968l = rxVar.f409378i;
            AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
            w0Var.f275975s = appBrandLaunchReferrer;
            appBrandLaunchReferrer.f72895e = rxVar.f409379m;
            appBrandLaunchReferrer.f72894d = 8;
            w0Var.f275967k = 1065;
            w0Var.K = new h(new WeakReference(ui6));
            m2.j("MicroMsg.BizSchemeMiniProgram", "WeAppOpenBundle init, appid = " + w0Var.f275952b + ", username = " + w0Var.f275950a + ", enterPath = " + w0Var.f275960f + ", versionType = " + w0Var.f275954c, null);
            ((oc) ((b5) n0.c(b5.class))).Ia(ui6.getContext(), w0Var);
            r3 r3Var = ui6.f88458i;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            return true;
        } catch (IOException e16) {
            m2.e("MicroMsg.BizSchemeMiniProgram", "e = " + e16.getMessage(), null);
            return false;
        }
    }
}
