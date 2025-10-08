package m04;

import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f301788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m4 f301789e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f301790f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f301791g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f301792h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q f301793i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.a f301794m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Runnable f301795n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(m4 m4Var, h hVar, List list, String str, q qVar, di5.a aVar, Runnable runnable, Continuation continuation) {
        super(2, continuation);
        this.f301789e = m4Var;
        this.f301790f = hVar;
        this.f301791g = list;
        this.f301792h = str;
        this.f301793i = qVar;
        this.f301794m = aVar;
        this.f301795n = runnable;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$2$1");
        n nVar = new n(this.f301789e, this.f301790f, this.f301791g, this.f301792h, this.f301793i, this.f301794m, this.f301795n, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$2$1");
        return nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$2$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$2$1");
        Object objInvokeSuspend = ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$2$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$2$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$2$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f301788d;
        h hVar = this.f301790f;
        m4 m4Var = this.f301789e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r rVar = r.f301827a;
            this.f301788d = 1;
            SnsMethodCalculate.markStartTimeMs("access$checkNotReadyConditions", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
            SnsMethodCalculate.markStartTimeMs("checkNotReadyConditions", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
            Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.p1.f293214a, new j(this.f301791g, m4Var, hVar, null), this);
            SnsMethodCalculate.markEndTimeMs("checkNotReadyConditions", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
            SnsMethodCalculate.markEndTimeMs("access$checkNotReadyConditions", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
            if (objG == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$2$1");
                return aVar;
            }
            obj = objG;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$2$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        String str = this.f301792h;
        if (!zBooleanValue) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "executeOrDefer, not allNotReadyOpenConditionsGranted", null);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$2$1");
            return f0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "tryEnable, allNotReadyOpenConditionsGranted", null);
        if (!this.f301793i.c(m4Var, hVar)) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "executeOrDefer, conditionAfterLongTimesWork not granted", null);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$2$1");
            return f0Var;
        }
        di5.a aVar2 = this.f301794m;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        this.f301795n.run();
        com.tencent.mm.sdk.platformtools.m2.j(str, "tryEnable, opened", null);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$2$1");
        return f0Var;
    }
}
