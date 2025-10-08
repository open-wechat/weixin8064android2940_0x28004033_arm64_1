package cr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.df5;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f205563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f205564e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ df5 f205565f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(di5.l lVar, int i16, df5 df5Var) {
        super(1);
        this.f205563d = lVar;
        this.f205564e = i16;
        this.f205565f = df5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1$invokeSuspend$$inlined$requestCgiAsync$default$1$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1$invokeSuspend$$inlined$requestCgiAsync$default$1$2");
        try {
            this.f205563d.hashCode();
        } catch (Throwable unused) {
        }
        m2.j("CgiRequestHelper", "requestCgiAsync canceled " + this.f205564e + ' ' + this.f205565f, null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1$invokeSuspend$$inlined$requestCgiAsync$default$1$2");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$doRequestDownloadInfo$1$invokeSuspend$$inlined$requestCgiAsync$default$1$2");
        return f0Var;
    }
}
