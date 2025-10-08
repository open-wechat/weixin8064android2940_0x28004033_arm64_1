package iv3;

import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f272776d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zx3.n f272777e;

    public e0(q1 q1Var, zx3.n nVar) {
        this.f272776d = q1Var;
        this.f272777e = nVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String strA;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindTagInfo$4$1");
        mt3.p pVar = (mt3.p) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindTagInfo$4$1");
        q1 q1Var = this.f272776d;
        String strJ = q1Var.j();
        StringBuilder sb6 = new StringBuilder("observe CountTitle = ");
        String strA2 = null;
        sb6.append(pVar != null ? pVar.a() : null);
        com.tencent.mm.sdk.platformtools.m2.j(strJ, sb6.toString(), null);
        if (pVar == null || (strA = pVar.a()) == null) {
            zx3.e0 e0VarC = this.f272777e.c();
            if (e0VarC != null) {
                strA2 = e0VarC.a();
            }
        } else {
            strA2 = strA;
        }
        AppCompatTextView appCompatTextViewR = q1Var.R();
        if (appCompatTextViewR != null) {
            if (strA2 == null) {
                strA2 = "";
            }
            appCompatTextViewR.setText(strA2);
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindTagInfo$4$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindTagInfo$4$1");
        return f0Var;
    }
}
