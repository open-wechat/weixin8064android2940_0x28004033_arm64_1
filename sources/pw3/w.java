package pw3;

import android.text.TextUtils;
import com.tencent.mm.plugin.scanner.i1;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qbar.WxQBarResult;
import com.tencent.qbar.WxQbarNative$QBarReportMsg;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import w80.q2;
import w80.s2;

/* loaded from: classes4.dex */
public class w implements q2 {

    /* renamed from: a */
    public final /* synthetic */ z f331590a;

    /* renamed from: b */
    public final /* synthetic */ String f331591b;

    /* renamed from: c */
    public final /* synthetic */ a0 f331592c;

    public w(a0 a0Var, z zVar, String str) {
        this.f331592c = a0Var;
        this.f331590a = zVar;
        this.f331591b = str;
    }

    @Override // w80.q2
    public void a(long j16, s2 s2Var) throws UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("afterDecode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$4");
        List list = s2Var != null ? s2Var.f389768a : null;
        ArrayList arrayList = s2Var != null ? s2Var.f389770c : null;
        String str = this.f331591b;
        z zVar = this.f331590a;
        a0 a0Var = this.f331592c;
        if (list == null || list.size() <= 0) {
            m2.e("SnsAdQRHelper", "afterDecode, results is empty", null);
            a0Var.n("", false);
            if (zVar != null) {
                zVar.a(str, false, "QR result is empty", a0.f(a0Var));
            }
            a0Var.m();
        } else {
            int iA = i1.a(((WxQBarResult) list.get(0)).f237464e);
            String str2 = ((WxQBarResult) list.get(0)).f237465f;
            int i16 = (arrayList == null || arrayList.isEmpty()) ? -1 : ((WxQbarNative$QBarReportMsg) arrayList.get(0)).qrcodeVersion;
            m2.j("SnsAdQRHelper", "QRCodeStr=" + str2 + ", QRCodeType=" + iA + ", QRCodeVer=" + i16, null);
            if (!a0Var.j(iA, str2)) {
                m2.e("SnsAdQRHelper", "isValidQRCode=false", null);
                boolean z16 = x8.f182599a;
                a0Var.n(str2 != null ? str2 : "", false);
                if (zVar != null) {
                    zVar.a(str, false, "inValid QRCode", a0.f(a0Var));
                }
                a0Var.m();
                SnsMethodCalculate.markEndTimeMs("afterDecode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$4");
                return;
            }
            SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            a0Var.f331364d = iA;
            SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            a0Var.f331366f = str2;
            SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            a0Var.f331365e = i16;
            SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            a0Var.n(a0.c(a0Var), !TextUtils.isEmpty(a0.c(a0Var)));
            AdLandingPagesProxy.getInstance().fetchQRCodeInfo(a0.d(a0Var), a0.c(a0Var), new u(this));
            x3.h(new v(this));
        }
        SnsMethodCalculate.markEndTimeMs("afterDecode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$4");
    }
}
