package qs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f339554d;

    /* renamed from: e, reason: collision with root package name */
    public Object f339555e;

    /* renamed from: f, reason: collision with root package name */
    public Object f339556f;

    /* renamed from: g, reason: collision with root package name */
    public int f339557g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f339558h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f339559i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f339560m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f339561n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c65.b f339562o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(long j16, String str, String str2, int i16, c65.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f339558h = j16;
        this.f339559i = str;
        this.f339560m = str2;
        this.f339561n = i16;
        this.f339562o = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$suspendRequest$2");
        i iVar = new i(this.f339558h, this.f339559i, this.f339560m, this.f339561n, this.f339562o, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$suspendRequest$2");
        return iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$suspendRequest$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$suspendRequest$2");
        Object objInvokeSuspend = ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$suspendRequest$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$suspendRequest$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$suspendRequest$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f339557g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f339558h;
            String str = this.f339559i;
            String str2 = this.f339560m;
            int i17 = this.f339561n;
            c65.b bVar = this.f339562o;
            this.f339554d = str;
            this.f339555e = str2;
            this.f339556f = bVar;
            this.f339557g = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            j jVar = j.f339563a;
            h hVar = new h(rVar);
            SnsMethodCalculate.markStartTimeMs("request$default", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
            jVar.k(j16, str, str2, i17, bVar, null, hVar);
            SnsMethodCalculate.markEndTimeMs("request$default", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
            objI = rVar.i();
            if (objI == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$suspendRequest$2");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$suspendRequest$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader$suspendRequest$2");
        return objI;
    }
}
