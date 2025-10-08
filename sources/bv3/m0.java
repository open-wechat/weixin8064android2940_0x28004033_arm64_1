package bv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import mx3.s1;

/* loaded from: classes.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f18312d;

    /* renamed from: e, reason: collision with root package name */
    public Object f18313e;

    /* renamed from: f, reason: collision with root package name */
    public Object f18314f;

    /* renamed from: g, reason: collision with root package name */
    public Object f18315g;

    /* renamed from: h, reason: collision with root package name */
    public int f18316h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f18317i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f18318m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f18319n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f18320o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f18321p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f18322q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ mx3.a f18323r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ c65.b f18324s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(long j16, int i16, int i17, int i18, String str, String str2, mx3.a aVar, c65.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f18317i = j16;
        this.f18318m = i16;
        this.f18319n = i17;
        this.f18320o = i18;
        this.f18321p = str;
        this.f18322q = str2;
        this.f18323r = aVar;
        this.f18324s = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXmlByNet$2");
        m0 m0Var = new m0(this.f18317i, this.f18318m, this.f18319n, this.f18320o, this.f18321p, this.f18322q, this.f18323r, this.f18324s, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXmlByNet$2");
        return m0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXmlByNet$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXmlByNet$2");
        Object objInvokeSuspend = ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXmlByNet$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXmlByNet$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXmlByNet$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f18316h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f18317i;
            int i17 = this.f18318m;
            int i18 = this.f18319n;
            int i19 = this.f18320o;
            String str = this.f18321p;
            String str2 = this.f18322q;
            mx3.a aVar2 = this.f18323r;
            c65.b bVar = this.f18324s;
            this.f18312d = str;
            this.f18313e = str2;
            this.f18314f = aVar2;
            this.f18315g = bVar;
            this.f18316h = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            s1.e(j16, i17, i18, i19, str, str2, aVar2, new l0(rVar), bVar);
            objI = rVar.i();
            if (objI == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXmlByNet$2");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXmlByNet$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXmlByNet$2");
        return objI;
    }
}
