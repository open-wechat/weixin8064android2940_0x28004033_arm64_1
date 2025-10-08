package os0;

import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class y1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f322098d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f322099e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l7 f322100f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(MaasSdkUIC maasSdkUIC, l7 l7Var, Continuation continuation) {
        super(3, continuation);
        this.f322099e = maasSdkUIC;
        this.f322100f = l7Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        y1 y1Var = new y1(this.f322099e, this.f322100f, (Continuation) obj3);
        y1Var.f322098d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        y1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (((Throwable) this.f322098d) == null) {
            MaasSdkUIC maasSdkUIC = this.f322099e;
            boolean z16 = maasSdkUIC.C;
            List list = ph5.p0.f327427d;
            if (z16) {
                x xVar = maasSdkUIC.f65683m;
                l7 l7Var = this.f322100f;
                List currentTemplateMusicInfos = l7Var.f299793a.getCurrentTemplateMusicInfos();
                if (currentTemplateMusicInfos != null) {
                    list = currentTemplateMusicInfos;
                }
                xVar.b(list);
                x xVar2 = maasSdkUIC.f65683m;
                MJMusicInfo currentMusicInfo = l7Var.f299793a.getCurrentMusicInfo();
                if (currentMusicInfo == null) {
                    currentMusicInfo = new MJMusicInfo("", "", "", MJTime.InvalidTime, new Object[0]);
                }
                xVar2.a(currentMusicInfo);
            } else {
                maasSdkUIC.f65683m.b(list);
                maasSdkUIC.f65683m.a(new MJMusicInfo("", "", "", MJTime.InvalidTime, new Object[0]));
            }
        }
        return oh5.f0.f319900a;
    }
}
