package pw3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
public class u implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a */
    public final /* synthetic */ w f331564a;

    public u(w wVar) {
        this.f331564a = wVar;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$4$1");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$4$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$4$1");
        StringBuilder sb6 = new StringBuilder("fetchQRCodeInfo, errType=");
        sb6.append(i16);
        sb6.append(", data==null?");
        sb6.append(obj == null);
        m2.j("SnsAdQRHelper", sb6.toString(), null);
        w wVar = this.f331564a;
        if (TextUtils.isEmpty(a0.c(wVar.f331592c))) {
            m2.e("SnsAdQRHelper", "the qr code string is empty in AdLandingPagesProxy call back", null);
            z zVar = wVar.f331590a;
            if (zVar != null) {
                zVar.a(wVar.f331591b, false, "fetchQRCodeInfo empty", a0.f(wVar.f331592c));
            }
        } else {
            x3.h(new t(this, obj, i16));
            z zVar2 = wVar.f331590a;
            if (zVar2 == null || i16 != 0) {
                zVar2.a(wVar.f331591b, false, " errType!=MM_OK", a0.f(wVar.f331592c));
            } else {
                zVar2.a(wVar.f331591b, true, "", a0.f(wVar.f331592c));
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$4$1");
    }
}
