package ot3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;
import wq4.yf5;

/* loaded from: classes4.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ut3.b f322347d;

    /* renamed from: e */
    public final /* synthetic */ n f322348e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ut3.b bVar, n nVar, int i16) {
        super(1);
        this.f322347d = bVar;
        this.f322348e = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiServerCall$onServerCall$1");
        b it = (b) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiServerCall$onServerCall$1");
        kotlin.jvm.internal.o.g(it, "it");
        Bundle bundle = new Bundle();
        try {
            yf5 yf5Var = (yf5) it.c();
            if (yf5Var != null) {
                bundle.putByteArray("resp_pb_bytes", yf5Var.toByteArray());
            }
        } catch (Throwable unused) {
        }
        bundle.putInt("resp_error_type", it.b());
        bundle.putInt("resp_error_code", it.a());
        SnsMethodCalculate.markStartTimeMs("getErrMsg", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        SnsMethodCalculate.markEndTimeMs("getErrMsg", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        bundle.putString("resp_error_msg", it.f322332c);
        ((vt3.b) this.f322347d).e(bundle);
        this.f322348e.getClass();
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiServerCall");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiServerCall");
        it.b();
        it.a();
        SnsMethodCalculate.markStartTimeMs("getErrMsg", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        SnsMethodCalculate.markEndTimeMs("getErrMsg", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$CgiResult");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiServerCall$onServerCall$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiServerCall$onServerCall$1");
        return f0Var;
    }
}
