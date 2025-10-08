package iv3;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class u4 implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ c6 f273043d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f273044e;

    public u4(c6 c6Var, SnsInfo snsInfo) {
        this.f273043d = c6Var;
        this.f273044e = snsInfo;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws JSONException, Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1$1");
        nr3.f0 f0Var = (nr3.f0) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1$1");
        c6 c6Var = this.f273043d;
        String strJ = c6Var.j();
        StringBuilder sb6 = new StringBuilder("interactType is ");
        sb6.append(f0Var);
        sb6.append(", model snsId is ");
        SnsInfo snsInfo = this.f273044e;
        sb6.append(snsInfo.getSnsId());
        sb6.append(", snsIdStr is ");
        sb6.append(pw3.x0.t0(snsInfo.field_snsId));
        com.tencent.mm.sdk.platformtools.m2.j(strJ, sb6.toString(), null);
        AdSocialAttitudeView adSocialAttitudeViewD = c6.D(c6Var);
        Context context = adSocialAttitudeViewD != null ? adSocialAttitudeViewD.getContext() : null;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1$1");
        } else {
            if (f0Var == nr3.f0.f313615d) {
                c6.E(c6Var, context);
                AdSocialAttitudeView adSocialAttitudeViewD2 = c6.D(c6Var);
                if (adSocialAttitudeViewD2 != null) {
                    adSocialAttitudeViewD2.q(false);
                }
                q4.f272976d.a(bv3.d0.c(snsInfo), Boolean.TRUE);
            } else if (f0Var == nr3.f0.f313616e) {
                AdSocialAttitudeView adSocialAttitudeViewD3 = c6.D(c6Var);
                if (adSocialAttitudeViewD3 != null) {
                    adSocialAttitudeViewD3.q(true);
                }
                q4.f272976d.a(bv3.d0.c(snsInfo), Boolean.FALSE);
            } else if (f0Var == nr3.f0.f313620i) {
                c6.x(c6Var, 1550);
            } else if (f0Var == nr3.f0.f313621m) {
                c6.x(c6Var, 1552);
            } else if (f0Var == nr3.f0.f313622n) {
                c6.x(c6Var, 1551);
            } else if (f0Var == nr3.f0.f313623o) {
                c6.x(c6Var, 1553);
                if (f4.e()) {
                    pw3.l0.m0();
                }
                c6.E(c6Var, context);
            }
            SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1$1");
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1$1");
        return f0Var2;
    }
}
