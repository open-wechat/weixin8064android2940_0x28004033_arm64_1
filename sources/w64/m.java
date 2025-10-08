package w64;

import com.tencent.thumbplayer.api.ITPPlayer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f389431d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ITPPlayer f389432e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, ITPPlayer iTPPlayer, Continuation continuation) {
        super(2, continuation);
        this.f389431d = pVar;
        this.f389432e = iTPPlayer;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f389431d, this.f389432e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m mVar = (m) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        mVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p pVar = this.f389431d;
        pVar.f("onPrepared and trigger start2");
        ITPPlayer iTPPlayer = this.f389432e;
        if (iTPPlayer != null) {
            iTPPlayer.start();
        }
        if (iTPPlayer != null) {
            iTPPlayer.switchHdrModeWithSurface(pVar.f389444f, pVar.f389447i);
        }
        pVar.f("onPrepared and trigger start3");
        return f0.f319900a;
    }
}
