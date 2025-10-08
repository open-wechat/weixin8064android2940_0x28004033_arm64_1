package cr3;

import bv3.t0;
import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.j3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f205647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DownloadHelper f205648e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f205649f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f205650g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f205651h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j3 f205652i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ mr3.g f205653m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(String str, DownloadHelper downloadHelper, int i16, int i17, boolean z16, j3 j3Var, mr3.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f205647d = str;
        this.f205648e = downloadHelper;
        this.f205649f = i16;
        this.f205650g = i17;
        this.f205651h = z16;
        this.f205652i = j3Var;
        this.f205653m = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1$1");
        x xVar = new x(this.f205647d, this.f205648e, this.f205649f, this.f205650g, this.f205651h, this.f205652i, this.f205653m, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1$1");
        return xVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1$1");
        x xVar = (x) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        xVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iF = mx3.k.g().f(this.f205647d);
        m2.j("DownloadHelper", "doHalfScreenClick, cost time is " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        int i16 = this.f205649f;
        SnsMethodCalculate.markStartTimeMs("access$doAdHalfScreenDownloadReport", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        DownloadHelper downloadHelper = this.f205648e;
        downloadHelper.getClass();
        SnsMethodCalculate.markStartTimeMs("doAdHalfScreenDownloadReport", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        jr3.a aVar2 = downloadHelper.f152891e;
        if (aVar2 == null) {
            SnsMethodCalculate.markEndTimeMs("doAdHalfScreenDownloadReport", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        } else {
            kr3.a aVar3 = new kr3.a();
            String strG = aVar2.g();
            String strI = aVar2.i();
            Integer numE = aVar2.e();
            aVar3.c(strG, strI, numE != null ? numE.intValue() : 0, aVar2.a(), 1, iF, i16);
            t0.a(aVar3);
            SnsMethodCalculate.markEndTimeMs("doAdHalfScreenDownloadReport", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        }
        SnsMethodCalculate.markEndTimeMs("access$doAdHalfScreenDownloadReport", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        boolean z16 = this.f205651h;
        int i17 = this.f205650g;
        if (iF == 1) {
            mx3.k.g().n(DownloadHelper.e(downloadHelper).b());
            m.b(i17, 6, DownloadHelper.e(downloadHelper), Boolean.valueOf(z16));
        } else if (iF == 2) {
            mx3.k.g().v(DownloadHelper.e(downloadHelper).b(), DownloadHelper.d(downloadHelper), DownloadHelper.e(downloadHelper).f(), true, new l(DownloadHelper.e(downloadHelper).b(), DownloadHelper.e(downloadHelper).f(), true, 2, this.f205650g), this.f205652i);
            m.b(i17, 7, DownloadHelper.e(downloadHelper), Boolean.valueOf(z16));
        } else if (iF != 3) {
            jr3.a aVarE = DownloadHelper.e(downloadHelper);
            aVarE.getClass();
            SnsMethodCalculate.markStartTimeMs("getUseGameDownloadWidget", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
            Boolean bool = aVarE.f283232d;
            SnsMethodCalculate.markEndTimeMs("getUseGameDownloadWidget", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            mx3.k kVarG = mx3.k.g();
            String strB = DownloadHelper.e(downloadHelper).b();
            jr3.a aVarE2 = DownloadHelper.e(downloadHelper);
            aVarE2.getClass();
            SnsMethodCalculate.markStartTimeMs("getWxAppId", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
            String str = aVarE2.f283231c;
            SnsMethodCalculate.markEndTimeMs("getWxAppId", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
            String strF = DownloadHelper.e(downloadHelper).f();
            mr3.g gVar = this.f205653m;
            kVarG.w(strB, str, strF, gVar.c(), gVar.b(), gVar.a(), true, new l(DownloadHelper.e(downloadHelper).b(), DownloadHelper.e(downloadHelper).f(), true, 2, this.f205650g), DownloadHelper.d(downloadHelper), zBooleanValue, this.f205652i);
            m.b(i17, 8, DownloadHelper.e(downloadHelper), Boolean.valueOf(z16));
        } else {
            mx3.k.g().j(a3.f181960a, this.f205647d, DownloadHelper.e(downloadHelper).f(), new l(DownloadHelper.e(downloadHelper).b(), DownloadHelper.e(downloadHelper).f(), false, 1, this.f205650g), DownloadHelper.e(downloadHelper).h());
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1$1");
        return f0Var;
    }
}
