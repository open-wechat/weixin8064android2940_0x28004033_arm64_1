package pr3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import rg0.j1;

/* loaded from: classes.dex */
public final class n implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f330323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f330324e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.r f330325f;

    public n(n1 n1Var, kotlinx.coroutines.q qVar, di5.r rVar) {
        this.f330323d = n1Var;
        this.f330324e = qVar;
        this.f330325f = rVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$request$2$_onSceneEnd$1");
        n1 n1Var2 = this.f330323d;
        if (kotlin.jvm.internal.o.b(n1Var, n1Var2)) {
            m2.j("AdHalfScreenJumpHelper", "request onSceneEnd", null);
            j1.d().s(n1Var2.getType(), this);
            Result.Companion companion = Result.INSTANCE;
            this.f330324e.resumeWith(Result.m311constructorimpl(this.f330325f.E(Integer.valueOf(i16), Integer.valueOf(i17), str, n1Var)));
        } else {
            m2.s("AdHalfScreenJumpHelper", "request, scene is not netScene", null);
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$request$2$_onSceneEnd$1");
    }
}
