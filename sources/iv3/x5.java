package iv3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class x5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f273096d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c6 f273097e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cv3.d f273098f;

    public x5(long j16, c6 c6Var, cv3.d dVar) {
        this.f273096d = j16;
        this.f273097e = c6Var;
        this.f273098f = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        float f16;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialPatComponent$startFullScreenPag$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jAbs = Math.abs(System.currentTimeMillis() - this.f273096d);
        c6 c6Var = this.f273097e;
        com.tencent.mm.sdk.platformtools.m2.j(c6Var.j(), "pagView click!, timeInterval is " + jAbs, null);
        float f17 = (float) jAbs;
        zx3.a aVarY = c6.y(c6Var);
        if (aVarY != null) {
            SnsMethodCalculate.markStartTimeMs("getFullScreenCanCloseDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.AdPatInfo");
            f16 = aVarY.f447901f;
            SnsMethodCalculate.markEndTimeMs("getFullScreenCanCloseDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.AdPatInfo");
        } else {
            f16 = 0.0f;
        }
        if (f17 > f16) {
            String str = c6Var.j() + "dialog_dismiss";
            try {
                this.f273098f.dismiss();
            } catch (Throwable th6) {
                pw3.p.c(str, th6);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdSocialPatComponent$startFullScreenPag$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$2");
    }
}
