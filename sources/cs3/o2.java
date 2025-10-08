package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ p2 f205807d;

    /* renamed from: e */
    public final /* synthetic */ pw3.a0 f205808e;

    /* renamed from: f */
    public final /* synthetic */ String f205809f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(p2 p2Var, pw3.a0 a0Var, String str) {
        super(2);
        this.f205807d = p2Var;
        this.f205808e = a0Var;
        this.f205809f = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$work$2");
        int iIntValue = ((Number) obj).intValue();
        String path = (String) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$work$2");
        kotlin.jvm.internal.o.g(path, "path");
        if (iIntValue != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.ScanQRCode", "download qr file failed!!!", null);
            p2 p2Var = this.f205807d;
            p2Var.b(bs3.d.k(p2Var, -1, "scan qr failed!", null, 4, null));
        } else {
            this.f205808e.k(path, this.f205809f, n2.f205803a);
            SnsMethodCalculate.markStartTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode");
            p2 p2Var2 = this.f205807d;
            JSONObject jSONObjectL = p2Var2.l();
            SnsMethodCalculate.markEndTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode");
            p2Var2.b(jSONObjectL);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$work$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ScanQRCode$work$2");
        return f0Var;
    }
}
