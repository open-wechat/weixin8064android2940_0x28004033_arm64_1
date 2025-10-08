package cr3;

import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.j3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f205639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DownloadHelper f205640e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j3 f205641f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pw3.c f205642g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f205643h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f205644i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f205645m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ mr3.g f205646n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(DownloadHelper downloadHelper, j3 j3Var, pw3.c cVar, int i16, int i17, String str, mr3.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f205640e = downloadHelper;
        this.f205641f = j3Var;
        this.f205642g = cVar;
        this.f205643h = i16;
        this.f205644i = i17;
        this.f205645m = str;
        this.f205646n = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1");
        w wVar = new w(this.f205640e, this.f205641f, this.f205642g, this.f205643h, this.f205644i, this.f205645m, this.f205646n, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1");
        return wVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1");
        Object objInvokeSuspend = ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0120  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cr3.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
