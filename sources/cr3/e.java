package cr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.df5;
import wq4.xv;
import wq4.yf5;

/* loaded from: classes.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f205566d;

    /* renamed from: e, reason: collision with root package name */
    public Object f205567e;

    /* renamed from: f, reason: collision with root package name */
    public int f205568f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ df5 f205569g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f205570h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f205571i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(df5 df5Var, int i16, String str, Continuation continuation) {
        super(2, continuation);
        this.f205569g = df5Var;
        this.f205570h = i16;
        this.f205571i = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1$invokeSuspend$$inlined$requestCgiAsync$default$1");
        e eVar = new e(this.f205569g, this.f205570h, this.f205571i, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1$invokeSuspend$$inlined$requestCgiAsync$default$1");
        return eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1$invokeSuspend$$inlined$requestCgiAsync$default$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1$invokeSuspend$$inlined$requestCgiAsync$default$1");
        Object objInvokeSuspend = ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1$invokeSuspend$$inlined$requestCgiAsync$default$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1$invokeSuspend$$inlined$requestCgiAsync$default$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1$invokeSuspend$$inlined$requestCgiAsync$default$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f205568f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            df5 df5Var = this.f205569g;
            int i17 = this.f205570h;
            String str = this.f205571i;
            this.f205566d = df5Var;
            this.f205567e = str;
            this.f205568f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            c cVar = new c(rVar);
            ot3.h.a(df5Var, i17, str, cVar, (yf5) xv.class.newInstance(), true);
            rVar.l(new d(cVar, i17, df5Var));
            obj = rVar.i();
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1$invokeSuspend$$inlined$requestCgiAsync$default$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1$invokeSuspend$$inlined$requestCgiAsync$default$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1$invokeSuspend$$inlined$requestCgiAsync$default$1");
        return obj;
    }
}
