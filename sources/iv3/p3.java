package iv3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f272943d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f272944e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zx3.p f272945f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ cv3.d f272946g;

    public p3(d4 d4Var, long j16, zx3.p pVar, cv3.d dVar) {
        this.f272943d = d4Var;
        this.f272944e = j16;
        this.f272945f = pVar;
        this.f272946g = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adsocial/AdFireworkCheerComponent$startFullScreenPag$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j(this.f272943d.j(), "pagView click!", null);
        float fAbs = Math.abs(System.currentTimeMillis() - this.f272944e);
        zx3.p pVar = this.f272945f;
        pVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getFullScreenCanCloseDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        float f16 = pVar.f447995o;
        SnsMethodCalculate.markEndTimeMs("getFullScreenCanCloseDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        if (fAbs > f16) {
            this.f272946g.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdFireworkCheerComponent$startFullScreenPag$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$2");
    }
}
