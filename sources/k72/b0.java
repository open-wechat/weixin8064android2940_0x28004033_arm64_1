package k72;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f286748d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(m82.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f286748d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f286748d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b0 b0Var = (b0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f286748d).f303333b;
        m2.e("FinderLiveRequestSongController", "FinderLiveKtvGetMusicBoardRequest fail: " + aVar2, null);
        ch0.j jVar = aVar2.f303331a;
        return oh5.f0.f319900a;
    }
}
