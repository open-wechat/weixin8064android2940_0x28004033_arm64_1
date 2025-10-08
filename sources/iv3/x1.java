package iv3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f273089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f273090e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f273091f;

    public x1(d4 d4Var, kotlinx.coroutines.x0 x0Var, Context context) {
        this.f273089d = d4Var;
        this.f273090e = x0Var;
        this.f273091f = context;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$4$1");
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$4$1");
        d4 d4Var = this.f273089d;
        com.tencent.mm.sdk.platformtools.m2.j(d4Var.j(), " observe canChange=" + ((Boolean) obj), null);
        kotlinx.coroutines.x0 x0Var = this.f273090e;
        SnsMethodCalculate.markStartTimeMs("access$getDispatcherInUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        kotlinx.coroutines.o0 o0VarQ = d4Var.Q();
        SnsMethodCalculate.markEndTimeMs("access$getDispatcherInUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        kotlinx.coroutines.l.d(x0Var, o0VarQ, null, new w1(d4Var, this.f273091f, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$4$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$4$1");
        return f0Var;
    }
}
