package vq3;

import android.app.Activity;
import android.content.Intent;
import au3.l;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import mt3.a1;
import uq3.w;

/* loaded from: classes4.dex */
public class g {

    /* renamed from: a */
    public final f f385518a = new f(null);

    public g a(w wVar) {
        SnsMethodCalculate.markStartTimeMs("animationInfo", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
        this.f385518a.f385513e = wVar;
        SnsMethodCalculate.markEndTimeMs("animationInfo", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
        return this;
    }

    public g b(l lVar) {
        SnsMethodCalculate.markStartTimeMs("cardAnimPrepareListener", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
        this.f385518a.f385514f = lVar;
        SnsMethodCalculate.markEndTimeMs("cardAnimPrepareListener", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
        return this;
    }

    public g c(AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("clickActionInfo", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
        this.f385518a.f385512d = adClickActionInfo;
        SnsMethodCalculate.markEndTimeMs("clickActionInfo", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
        return this;
    }

    public g d(a1 a1Var) {
        SnsMethodCalculate.markStartTimeMs("snsAdStatistic", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
        this.f385518a.f385511c = a1Var;
        SnsMethodCalculate.markEndTimeMs("snsAdStatistic", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
        return this;
    }

    public g e(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("snsInfo", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
        this.f385518a.f385510b = snsInfo;
        SnsMethodCalculate.markEndTimeMs("snsInfo", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
        return this;
    }

    public g f(int i16) {
        SnsMethodCalculate.markStartTimeMs(oa.b.SOURCE, "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
        this.f385518a.f385509a = i16;
        SnsMethodCalculate.markEndTimeMs(oa.b.SOURCE, "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
        return this;
    }

    public void g(Activity activity) {
        SnsMethodCalculate.markStartTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
        f fVar = this.f385518a;
        fVar.getClass();
        SnsMethodCalculate.markStartTimeMs("isValid", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$AnimEnv");
        boolean z16 = (fVar.f385510b == null || fVar.f385511c == null || fVar.f385512d == null) ? false : true;
        SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$AnimEnv");
        if (!z16 || activity == null) {
            m2.e("SnsAdAnimProxyUI", "startAnimProxyUI, param error", null);
            f fVar2 = SnsAdAnimProxyUI.f152878n;
            SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
            SnsAdAnimProxyUI.f152878n = null;
            SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
            SnsAdAnimProxyUI.K6(35);
        } else {
            if ((activity.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
                fVar.f385515g = false;
            } else {
                fVar.f385515g = true;
            }
            m2.j("SnsAdAnimProxyUI", "startAnim, source=" + fVar.f385509a + ", isDarkStatusBar=" + fVar.f385515g, null);
            f fVar3 = SnsAdAnimProxyUI.f152878n;
            SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
            SnsAdAnimProxyUI.f152878n = fVar;
            SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI");
            Intent intent = new Intent(activity, (Class<?>) SnsAdAnimProxyUI.class);
            intent.putExtra("params_anim_env_hashcode", fVar.hashCode());
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/animproxy/SnsAdAnimProxyUI$Builder", "startAnim", "(Landroid/app/Activity;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/sns/ad/animproxy/SnsAdAnimProxyUI$Builder", "startAnim", "(Landroid/app/Activity;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.overridePendingTransition(R.anim.p, R.anim.p);
            SnsAdAnimProxyUI.K6(1);
        }
        SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
    }
}
