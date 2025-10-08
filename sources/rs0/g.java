package rs0;

import com.tencent.thumbplayer.api.ITPPlayer;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class g extends vh5.l implements p {

    /* renamed from: d */
    public final /* synthetic */ h f348887d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation continuation) {
        super(2, continuation);
        this.f348887d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f348887d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g gVar = (g) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        gVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        h hVar = this.f348887d;
        ITPPlayer iTPPlayer = hVar.f348892e;
        if (iTPPlayer != null) {
            iTPPlayer.stopAsync();
            iTPPlayer.release();
        }
        hVar.f348892e = null;
        return f0.f319900a;
    }
}
