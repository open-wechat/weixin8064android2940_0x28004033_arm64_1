package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ p2 f205785d;

    /* renamed from: e */
    public final /* synthetic */ pw3.a0 f205786e;

    /* renamed from: f */
    public final /* synthetic */ String f205787f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(p2 p2Var, pw3.a0 a0Var, String str) {
        super(2);
        this.f205785d = p2Var;
        this.f205786e = a0Var;
        this.f205787f = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$doAction$2");
        ((Number) obj).intValue();
        String newQrl = (String) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$doAction$2");
        kotlin.jvm.internal.o.g(newQrl, "newQrl");
        if (newQrl.length() == 0) {
            newQrl = this.f205787f;
        }
        SnsMethodCalculate.markStartTimeMs("access$work", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode");
        this.f205785d.p(newQrl, this.f205786e);
        SnsMethodCalculate.markEndTimeMs("access$work", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$doAction$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$doAction$2");
        return f0Var;
    }
}
