package pw3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.i1;
import com.tencent.mm.plugin.sns.ui.SnsAdProxyUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qbar.WxQBarResult;
import com.tencent.qbar.WxQbarNative$QBarReportMsg;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import w80.q2;
import w80.s2;

/* loaded from: classes4.dex */
public class x implements q2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f331594a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f331595b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f331596c;

    public x(a0 a0Var, z zVar, String str) {
        this.f331596c = a0Var;
        this.f331594a = zVar;
        this.f331595b = str;
    }

    @Override // w80.q2
    public void a(long j16, s2 s2Var) throws UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("afterDecode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$5");
        List list = s2Var != null ? s2Var.f389768a : null;
        ArrayList arrayList = s2Var != null ? s2Var.f389770c : null;
        String str = this.f331595b;
        z zVar = this.f331594a;
        a0 a0Var = this.f331596c;
        if (list == null || list.size() <= 0) {
            m2.e("SnsAdQRHelper", "afterDecode, results is empty", null);
            a0Var.n("", false);
            if (zVar != null) {
                zVar.a(str, false, "QR result is empty", a0.f(a0Var));
            }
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
                SnsMethodCalculate.markEndTimeMs("afterDecode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$5");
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
            m2.j("SnsAdQRHelper", "onClickDirect createIntent", null);
            Intent intent = new Intent(a0.b(a0Var), (Class<?>) SnsAdProxyUI.class);
            intent.putExtra("action_type", 1);
            intent.putExtra("qrcodeStr", a0.c(a0Var));
            intent.putExtra("qrcodeType", a0.d(a0Var));
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            int i17 = a0Var.f331365e;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            intent.putExtra("qrcodeVer", i17);
            intent.putExtra("aid", a0.e(a0Var).c());
            intent.putExtra("ad_scene", a0.e(a0Var).l());
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 11);
            Context contextB = a0.b(a0Var);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(contextB, arrayList2.toArray(), "com/tencent/mm/plugin/sns/data/SnsAdQRHelper$5", "afterDecode", "(JLcom/tencent/mm/feature/scanner/api/IWxFileDecodeQueue$ScanCodeForFileResult;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            contextB.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(contextB, "com/tencent/mm/plugin/sns/data/SnsAdQRHelper$5", "afterDecode", "(JLcom/tencent/mm/feature/scanner/api/IWxFileDecodeQueue$ScanCodeForFileResult;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            if (a0.b(a0Var) instanceof Activity) {
                ((Activity) a0.b(a0Var)).overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
            }
            a0Var.p(a0.c(a0Var), !TextUtils.isEmpty(a0.c(a0Var)));
            if (zVar != null) {
                zVar.a(str, true, "", a0.f(a0Var));
            }
        }
        a0Var.m();
        SnsMethodCalculate.markEndTimeMs("afterDecode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$5");
    }
}
