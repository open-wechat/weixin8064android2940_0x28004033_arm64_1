package iv3;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class q2 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f272970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zx3.p f272971e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f272972f;

    public q2(d4 d4Var, zx3.p pVar, Context context) {
        this.f272970d = d4Var;
        this.f272971e = pVar;
        this.f272972f = context;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String strA;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$5$1");
        mt3.p pVar = (mt3.p) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$5$1");
        d4 d4Var = this.f272970d;
        String strJ = d4Var.j();
        StringBuilder sb6 = new StringBuilder("observe CountTitle = ");
        String str = null;
        sb6.append(pVar != null ? pVar.a() : null);
        com.tencent.mm.sdk.platformtools.m2.j(strJ, sb6.toString(), null);
        if (pVar == null || (strA = pVar.a()) == null) {
            zx3.t tVarJ = this.f272971e.j();
            if (tVarJ != null) {
                SnsMethodCalculate.markStartTimeMs("getNumberDefaultTitle", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
                str = tVarJ.f448008b;
                SnsMethodCalculate.markEndTimeMs("getNumberDefaultTitle", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            }
        } else {
            str = strA;
        }
        TextView textViewX = d4Var.X();
        if (textViewX != null) {
            if (str == null) {
                str = "";
            }
            textViewX.setText(str);
        }
        TextView textViewX2 = d4Var.X();
        Context context = this.f272972f;
        float fB = is4.a.b(context, 14) * is4.a.q(context);
        SnsMethodCalculate.markStartTimeMs("getAdDisplayWidth", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        SnsMethodCalculate.markEndTimeMs("getAdDisplayWidth", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        pw3.l0.b(context, textViewX2, fB, d4Var.f272766s);
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$5$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindInfo$5$1");
        return f0Var;
    }
}
