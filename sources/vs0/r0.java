package vs0;

import com.tencent.mm.mj_template.album_template.widget.MusicV2State;
import j1.u2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicV2State f385848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f385849e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f385850f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(MusicV2State musicV2State, u2 u2Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f385848d = musicV2State;
        this.f385849e = u2Var;
        this.f385850f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f385848d, this.f385849e, this.f385850f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r0 r0Var = (r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f385848d.f65657g.invoke(Boolean.valueOf(k1.c(this.f385849e)), new q0(this.f385850f));
        return oh5.f0.f319900a;
    }
}
