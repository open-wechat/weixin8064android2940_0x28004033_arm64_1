package wv3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0;
import com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.sdk.platformtools.m2;
import org.libpag.PAGFile;

/* loaded from: classes4.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f417623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f417624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShakeCardAnimView f417625f;

    public o(ShakeCardAnimView shakeCardAnimView, String str, String str2) {
        this.f417625f = shakeCardAnimView;
        this.f417623d = str;
        this.f417624e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f417623d;
        ShakeCardAnimView shakeCardAnimView = this.f417625f;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView$2");
        try {
            if (ShakeCardAnimView.b(shakeCardAnimView)) {
                ShakeCardAnimView.a(shakeCardAnimView).setPath("assets://sns/sns_ad_shake_landing_page_anim_low.pag");
                m2.j("ShakeCardAnimView", "initPagAnimViewData, force use local low file", null);
            } else {
                String strB = l0.b(str, this.f417624e);
                if (TextUtils.isEmpty(strB)) {
                    AdLandingPagesProxy.getInstance().downloadPagFile(str);
                    ShakeCardAnimView.a(shakeCardAnimView).setPath("assets://sns/sns_ad_shake_landing_page_anim_low.pag");
                    m2.j("ShakeCardAnimView", "initPagAnimViewData, use local file", null);
                } else {
                    if (ShakeCardAnimView.a(shakeCardAnimView).getUseRfx()) {
                        ShakeCardAnimView.a(shakeCardAnimView).setComposition(RfxPagFile.Load(l0.e(strB)));
                    } else {
                        ShakeCardAnimView.a(shakeCardAnimView).setComposition(PAGFile.Load(l0.e(strB)));
                    }
                    m2.j("ShakeCardAnimView", "initPagAnimViewData, use sever file", null);
                }
            }
            ShakeCardAnimView.a(shakeCardAnimView).setScaleMode(3);
            ShakeCardAnimView.a(shakeCardAnimView).setRepeatCount(1);
        } catch (Throwable th6) {
            m2.e("ShakeCardAnimView", "initPagAnimViewData , exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView$2");
    }
}
