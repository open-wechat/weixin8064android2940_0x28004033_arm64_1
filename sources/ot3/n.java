package ot3;

import android.os.Bundle;
import android.util.Log;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wk5.n0;
import wq4.df5;
import wq4.yf5;

/* loaded from: classes4.dex */
public final class n implements tt3.b {
    @Override // tt3.b
    public Bundle a(ut3.b bVar, Bundle bundle) {
        df5 df5Var;
        SnsMethodCalculate.markStartTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiServerCall");
        if (bundle == null) {
            SnsMethodCalculate.markEndTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiServerCall");
            return null;
        }
        if (bVar == null) {
            SnsMethodCalculate.markEndTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiServerCall");
            return null;
        }
        String string = bundle.getString("req_pb_class_name", "");
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = bundle.getString("resp_pb_class_name", "");
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        byte[] byteArray = bundle.getByteArray("req_pb_bytes");
        int i16 = bundle.getInt("funcId", -1);
        String string3 = bundle.getString("cgiUrl", "");
        if (n0.K(string) || n0.K(string2) || byteArray == null) {
            SnsMethodCalculate.markEndTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiServerCall");
            return null;
        }
        try {
            Object objNewInstance = Class.forName(string).newInstance();
            df5Var = objNewInstance instanceof df5 ? (df5) objNewInstance : null;
        } catch (Throwable th6) {
            th = th6;
        }
        if (df5Var == null) {
            SnsMethodCalculate.markEndTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiServerCall");
            return null;
        }
        Object objNewInstance2 = Class.forName(string2).newInstance();
        yf5 yf5Var = objNewInstance2 instanceof yf5 ? (yf5) objNewInstance2 : null;
        if (yf5Var == null) {
            SnsMethodCalculate.markEndTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiServerCall");
            return null;
        }
        df5Var.parseFrom(byteArray);
        kotlin.jvm.internal.o.d(string3);
        try {
            h.a(df5Var, i16, string3, new m(bVar, this, i16), yf5Var, false);
        } catch (Throwable th7) {
            th = th7;
            Log.getStackTraceString(th);
            Bundle bundle2 = new Bundle();
            SnsMethodCalculate.markEndTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiServerCall");
            return bundle2;
        }
        Bundle bundle22 = new Bundle();
        SnsMethodCalculate.markEndTimeMs("onServerCall", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiServerCall");
        return bundle22;
    }
}
