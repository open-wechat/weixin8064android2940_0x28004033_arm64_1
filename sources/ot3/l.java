package ot3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import wq4.df5;
import wq4.yf5;

/* loaded from: classes4.dex */
public abstract class l {
    public static final void a(df5 request, int i16, String cgiUrl, di5.l cgiCallback, yf5 yf5Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("requestCgi", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper");
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(cgiUrl, "cgiUrl");
        kotlin.jvm.internal.o.g(cgiCallback, "cgiCallback");
        if (yf5Var == null) {
            SnsMethodCalculate.markEndTimeMs("requestCgi", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper");
            return;
        }
        m2.j("IPCCgiRequestHelper", "IPCrequestCgi() called with: request = " + request + ", funcId = " + i16 + ' ' + z16, null);
        di5.l iVar = z16 ? new i(new WeakReference(cgiCallback)) : new j(cgiCallback);
        try {
            st3.a aVar = new st3.a();
            aVar.d(new n());
            aVar.c(new k(iVar, yf5Var));
            ut3.a aVarA = aVar.a();
            if (aVarA != null) {
                Bundle bundle = new Bundle();
                bundle.putString("req_pb_class_name", request.getClass().getName());
                bundle.putString("resp_pb_class_name", yf5Var.getClass().getName());
                try {
                    bundle.putByteArray("req_pb_bytes", request.toByteArray());
                } catch (Throwable unused) {
                }
                bundle.putInt("funcId", i16);
                bundle.putString("cgiUrl", cgiUrl);
                ((vt3.b) aVarA).c(bundle);
            } else {
                m2.e("IPCCgiRequestHelper", "the ipc request object is null, please check the log to find the reason!", null);
            }
        } catch (Throwable th6) {
            m2.n("IPCCgiRequestHelper", th6, "requestCgi error, funcId = " + i16, new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("requestCgi", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper");
    }
}
