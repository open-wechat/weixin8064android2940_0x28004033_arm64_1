package ot3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.yf5;

/* loaded from: classes4.dex */
public final class k implements tt3.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f322345d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yf5 f322346e;

    public k(di5.l lVar, yf5 yf5Var) {
        this.f322345d = lVar;
        this.f322346e = yf5Var;
    }

    @Override // tt3.a
    public final void onCallbackFromServer(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCallbackFromServer", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper$requestCgi$builder$1");
        di5.l lVar = this.f322345d;
        yf5 yf5Var = this.f322346e;
        if (bundle == null) {
            lVar.invoke(new b(-1, -1, "no response!", yf5Var));
            SnsMethodCalculate.markEndTimeMs("onCallbackFromServer", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper$requestCgi$builder$1");
            return;
        }
        byte[] byteArray = bundle.getByteArray("resp_pb_bytes");
        if (byteArray != null) {
            try {
                yf5Var.parseFrom(byteArray);
            } catch (Throwable unused) {
            }
        }
        int i16 = bundle.getInt("resp_error_type", -1);
        int i17 = bundle.getInt("resp_error_code", -1);
        String string = bundle.getString("resp_error_msg", "");
        kotlin.jvm.internal.o.d(string);
        lVar.invoke(new b(i16, i17, string, yf5Var));
        SnsMethodCalculate.markEndTimeMs("onCallbackFromServer", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper$requestCgi$builder$1");
    }
}
