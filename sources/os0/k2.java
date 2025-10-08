package os0;

import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class k2 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f321939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321940e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f321941f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l7 f321942g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(MaasSdkUIC maasSdkUIC, String str, l7 l7Var, Continuation continuation) {
        super(3, continuation);
        this.f321940e = maasSdkUIC;
        this.f321941f = str;
        this.f321942g = l7Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        l7 l7Var = this.f321942g;
        k2 k2Var = new k2(this.f321940e, this.f321941f, l7Var, (Continuation) obj3);
        k2Var.f321939d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        k2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (((Throwable) this.f321939d) == null) {
            MaasSdkUIC maasSdkUIC = this.f321940e;
            maasSdkUIC.h4();
            maasSdkUIC.f65683m.b(MaasSdkUIC.B3(maasSdkUIC));
            x xVar = maasSdkUIC.f65683m;
            MJMusicInfo currentMusicInfo = this.f321942g.f299793a.getCurrentMusicInfo();
            if (currentMusicInfo == null) {
                currentMusicInfo = new MJMusicInfo("", "", "", MJTime.InvalidTime, new Object[0]);
            }
            xVar.a(currentMusicInfo);
        }
        return oh5.f0.f319900a;
    }
}
