package cr3;

import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DownloadHelper f205620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f205621e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f205622f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f205623g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f205624h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(DownloadHelper downloadHelper, f0 f0Var, int i16, int i17, int i18, Continuation continuation) {
        super(2, continuation);
        this.f205620d = downloadHelper;
        this.f205621e = f0Var;
        this.f205622f = i16;
        this.f205623g = i17;
        this.f205624h = i18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$1");
        s sVar = new s(this.f205620d, this.f205621e, this.f205622f, this.f205623g, this.f205624h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$1");
        return sVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$1");
        Object objInvokeSuspend = ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        DownloadHelper downloadHelper = this.f205620d;
        lr3.j jVarC = DownloadHelper.c(downloadHelper);
        f0 f0Var2 = this.f205621e;
        jVarC.s(f0Var2.f292775d, this.f205622f);
        DownloadHelper.c(downloadHelper).o(new Integer(f0Var2.f292775d), new Integer(this.f205623g));
        m.c(this.f205624h, 3, DownloadHelper.e(downloadHelper), null, 8, null);
        r3 r3VarK = downloadHelper.k();
        if (r3VarK != null) {
            r3VarK.dismiss();
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$1");
        return f0Var;
    }
}
