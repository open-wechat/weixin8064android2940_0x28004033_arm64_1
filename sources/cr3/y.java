package cr3;

import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.j3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f205654d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DownloadHelper f205655e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j3 f205656f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f205657g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f205658h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f205659i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f205660m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ mr3.g f205661n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(DownloadHelper downloadHelper, j3 j3Var, String str, int i16, int i17, boolean z16, mr3.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f205655e = downloadHelper;
        this.f205656f = j3Var;
        this.f205657g = str;
        this.f205658h = i16;
        this.f205659i = i17;
        this.f205660m = z16;
        this.f205661n = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1");
        y yVar = new y(this.f205655e, this.f205656f, this.f205657g, this.f205658h, this.f205659i, this.f205660m, this.f205661n, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1");
        return yVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1");
        Object objInvokeSuspend = ((y) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f205654d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            mx3.k kVarG = mx3.k.g();
            DownloadHelper downloadHelper = this.f205655e;
            kVarG.e(DownloadHelper.e(downloadHelper).b(), this.f205656f);
            SnsMethodCalculate.markStartTimeMs("access$getMDownloadExecutorService", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            rd5.f fVarJ = downloadHelper.j();
            SnsMethodCalculate.markEndTimeMs("access$getMDownloadExecutorService", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            kotlin.jvm.internal.o.f(fVarJ, "access$getMDownloadExecutorService(...)");
            th5.l lVarPlus = new f2(fVarJ).plus(DownloadHelper.b(downloadHelper));
            x xVar = new x(this.f205657g, this.f205655e, this.f205658h, this.f205659i, this.f205660m, this.f205656f, this.f205661n, null);
            this.f205654d = 1;
            if (kotlinx.coroutines.l.g(lVarPlus, xVar, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doHalfScreenClick$1");
        return f0Var;
    }
}
