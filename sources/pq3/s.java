package pq3;

import com.tencent.mm.autogen.events.ExtStartSnsServerAndCallbackOnFpSetSizeEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dl.u8;

/* loaded from: classes14.dex */
public class s implements cw3.i0 {

    /* renamed from: d */
    public final /* synthetic */ ExtStartSnsServerAndCallbackOnFpSetSizeEvent f330057d;

    public s(t tVar, ExtStartSnsServerAndCallbackOnFpSetSizeEvent extStartSnsServerAndCallbackOnFpSetSizeEvent) {
        this.f330057d = extStartSnsServerAndCallbackOnFpSetSizeEvent;
    }

    @Override // cw3.i0
    public void Q2(String str, boolean z16, int i16, cw3.z zVar) {
        SnsMethodCalculate.markStartTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener$1");
        SnsMethodCalculate.markEndTimeMs("onNpAddSize", "com.tencent.mm.plugin.sns.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener$1");
    }

    @Override // cw3.i0
    public void W5(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener$1");
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener$1");
    }

    @Override // cw3.i0
    public void X3(String str, String str2, boolean z16, int i16, cw3.z zVar, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onOtherAddSize", "com.tencent.mm.plugin.sns.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener$1");
        SnsMethodCalculate.markEndTimeMs("onOtherAddSize", "com.tencent.mm.plugin.sns.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener$1");
    }

    @Override // cw3.i0
    public void w2(String str, boolean z16, int i16, cw3.z zVar) {
        SnsMethodCalculate.markStartTimeMs("onFpSetSize", "com.tencent.mm.plugin.sns.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener$1");
        u8 u8Var = this.f330057d.f51558g;
        if (u8Var != null) {
            ((bz1.k) u8Var.f214217e).a(null);
        }
        SnsMethodCalculate.markEndTimeMs("onFpSetSize", "com.tencent.mm.plugin.sns.ExtStartSnsServerAndCallbackOnFpSetSizeEventListener$1");
    }
}
