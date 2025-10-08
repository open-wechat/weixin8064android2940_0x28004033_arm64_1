package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.ze3;

/* loaded from: classes3.dex */
public final class t2 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f205848a;

    public t2(di5.p pVar) {
        this.f205848a = pVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper$getSubBusinessInfo$1");
        di5.p pVar = this.f205848a;
        if (i16 == 0 && i17 == 0) {
            try {
                com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
                if (fVar == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ServiceChat", "the getSubBusinessInfo error the error code is " + i17, null);
                    pVar.invoke(1, "");
                } else if (fVar instanceof ze3) {
                    kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetSubBusinessInfoResponse");
                    String subBusinessUsername = ((ze3) fVar).f415958d;
                    kotlin.jvm.internal.o.f(subBusinessUsername, "subBusinessUsername");
                    pVar.invoke(0, subBusinessUsername);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ServiceChat", "the type of response is not GetSubBusinessInfoResponse", null);
                    pVar.invoke(1, "");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ServiceChat", "there is a exception in " + e16.getMessage(), null);
                pVar.invoke(1, "");
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ServiceChat", "the getSubBusinessInfo error the error code is " + i17, null);
            pVar.invoke(1, "");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper$getSubBusinessInfo$1");
    }
}
