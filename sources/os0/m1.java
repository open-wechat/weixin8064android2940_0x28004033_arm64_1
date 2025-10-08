package os0;

import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class m1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f321959d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321960e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l7 f321961f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(MaasSdkUIC maasSdkUIC, l7 l7Var, Continuation continuation) {
        super(3, continuation);
        this.f321960e = maasSdkUIC;
        this.f321961f = l7Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        m1 m1Var = new m1(this.f321960e, this.f321961f, (Continuation) obj3);
        m1Var.f321959d = (Throwable) obj2;
        return m1Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = (Throwable) this.f321959d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (th6 != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MaasMultiTemplate.MaasSdkUIC", "performCreation: onCompletion failed, " + th6.getMessage(), null);
            return f0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "performCreation: onComplete start", null);
        MaasSdkUIC maasSdkUIC = this.f321960e;
        x xVar = maasSdkUIC.f65683m;
        l7 l7Var = this.f321961f;
        List<MJMusicInfo> currentTemplateMusicInfos = l7Var.f299793a.getCurrentTemplateMusicInfos();
        if (currentTemplateMusicInfos == null) {
            currentTemplateMusicInfos = ph5.p0.f327427d;
        }
        xVar.b(currentTemplateMusicInfos);
        x xVar2 = maasSdkUIC.f65683m;
        MJMusicInfo currentMusicInfo = l7Var.f299793a.getCurrentMusicInfo();
        if (currentMusicInfo == null) {
            currentMusicInfo = new MJMusicInfo("", "", "", MJTime.InvalidTime, new Object[0]);
        }
        xVar2.a(currentMusicInfo);
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "startMovieCreationAutoRecommendTemplate onCompletion", null);
        l7Var.f299793a.setOnPlaybackMediaTimeDidChange(maasSdkUIC.f65696z);
        return f0Var;
    }
}
