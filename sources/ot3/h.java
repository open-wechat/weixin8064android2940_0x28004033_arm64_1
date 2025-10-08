package ot3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import rg0.j1;
import wq4.df5;
import wq4.yf5;

/* loaded from: classes.dex */
public abstract class h {
    public static final void a(df5 request, int i16, String cgiUrl, di5.l cgiCallback, yf5 yf5Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("requestCgi", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper");
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(cgiUrl, "cgiUrl");
        kotlin.jvm.internal.o.g(cgiCallback, "cgiCallback");
        m2.j("CgiRequestHelper", "requestCgi() called with: request = " + request + ", funcId = " + i16 + ' ' + z16, null);
        try {
            di5.l cVar = z16 ? new c(new WeakReference(cgiCallback)) : new d(cgiCallback);
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = request;
            lVar.f66575b = yf5Var;
            lVar.f66576c = cgiUrl;
            lVar.f66577d = i16;
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            g gVar = new g(i16, oVarA);
            gVar.doScene(j1.d().f66669d, new e(gVar, cVar, oVarA));
        } catch (Throwable th6) {
            m2.e("CgiRequestHelper", "requestCgi error: request = " + request + ", funcId = " + i16 + ' ' + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("requestCgi", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper");
    }
}
