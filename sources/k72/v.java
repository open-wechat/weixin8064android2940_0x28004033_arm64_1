package k72;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f286887d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(m82.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f286887d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f286887d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v vVar = (v) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        vVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.e("FinderLiveRequestSongController", "FinderLiveKtvGetSongSungListRequest fail: " + ((m82.a) ((m82.b) this.f286887d).f303333b), null);
        return oh5.f0.f319900a;
    }
}
