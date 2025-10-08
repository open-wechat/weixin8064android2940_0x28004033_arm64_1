package hu1;

import android.content.Context;
import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.Map;
import ph5.b1;
import vj.k7;

/* loaded from: classes10.dex */
public final class r {

    /* renamed from: a */
    public static final r f265228a = new r();

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Context context, s liteAppContext) {
        boolean z16;
        kotlin.jvm.internal.o.g(liteAppContext, "liteAppContext");
        String str = z9.f182649a;
        if (!((((IPCBoolean) com.tencent.mm.ipcinvoker.d0.f(str, null, c.class)).f64400d && liteAppContext.a()) || ((IPCBoolean) com.tencent.mm.ipcinvoker.d0.f(str, null, b.class)).f64400d)) {
            m2.j("MicroMsg.MMEmoticonLiteAppOpenApi", "exit in teen mode", null);
            ((l44.a0) n0.c(l44.a0.class)).b8(context);
            return;
        }
        if (context == null) {
            m2.s("MicroMsg.MMEmoticonLiteAppOpenApi", "view context is null", null);
            return;
        }
        if (!liteAppContext.isValid()) {
            m2.j("MicroMsg.MMEmoticonLiteAppOpenApi", "liteapp context not valid", null);
            return;
        }
        p pVarB = liteAppContext.b();
        if (!pVarB.b(liteAppContext)) {
            m2.j("MicroMsg.MMEmoticonLiteAppOpenApi", "liteapp not enabled", null);
            pVarB.k(context, liteAppContext);
            return;
        }
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        String strI = pVarB.i();
        String strG = pVarB.g();
        Map mapD = b1.d(new oh5.l("wxalite70a1e8c60370e23abcc1bde4e2c32f6f", "0.3.8"));
        String strF = pVarB.f(liteAppContext);
        boolean zA = pVarB.a();
        boolean zH = pVarB.h();
        try {
            z16 = ((k7) liteAppContext).f383174e;
        } catch (Throwable th6) {
            m2.n("MMEmoticonLiteAppCreator", th6, "unable to cast PageContext", new Object[0]);
            z16 = false;
        }
        if (z16) {
            bundle.putBoolean("isHalfScreen", true);
            bundle.putFloat("heightPercent", 0.75f);
            bundle.putBoolean("enableDragToCloseInHalfScreen", true);
        }
        bundle.putString("appId", strI);
        bundle.putString("query", strF);
        bundle.putBundle(WxaLiteAppInfo.KEY_EXTRA_DATA, bundle2);
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, strG);
        if (mapD.containsKey(strI)) {
            bundle.putString("minVersion", (String) mapD.get(strI));
        }
        bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, zA);
        bundle.putBoolean("forbidRightGesture", zH);
        m2.j("MicroMsg.MMEmoticonLiteAppOpenApi", "open liteapp:" + strI + ", page:" + strG, null);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).Zd(context, bundle, true, false, pVarB.e(liteAppContext), new q(liteAppContext, pVarB, context));
    }
}
