package pw3;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import w80.g2;

/* loaded from: classes4.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f331561d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f331562e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f331563f;

    public t(u uVar, Object obj, int i16) {
        this.f331563f = uVar;
        this.f331561d = obj;
        this.f331562e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f331563f;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$4$1$1");
        try {
            byte[] bArr = (byte[]) this.f331561d;
            a0 a0Var = uVar.f331564a.f331592c;
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            g2 g2Var = a0Var.f331363c;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            w wVar = uVar.f331564a;
            if (g2Var != null) {
                a0 a0Var2 = wVar.f331592c;
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
                g2 g2Var2 = a0Var2.f331363c;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
                ((ScanCodeSheetItemLogic) g2Var2).o(this.f331562e, bArr);
            }
            if (a0.a(wVar.f331592c) != null) {
                a0.a(wVar.f331592c).u();
            }
        } catch (Throwable unused) {
            m2.e("SnsAdQRHelper", "there is something wrong in AdLandingPagesProxy call back", null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$4$1$1");
    }
}
