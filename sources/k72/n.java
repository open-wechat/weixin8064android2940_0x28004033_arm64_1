package k72;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f286830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f286831e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f286830d = hVar;
        this.f286831e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f286830d, continuation, this.f286831e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n nVar = (n) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.e("FinderLiveRequestSongController", "clearSong fail: " + ((m82.a) ((m82.b) this.f286830d).f303333b), null);
        this.f286831e.f292782d = null;
        return oh5.f0.f319900a;
    }
}
