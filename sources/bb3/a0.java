package bb3;

import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.uic.c3;
import com.tencent.mm.plugin.mv.ui.uic.v4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f13995d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v4 f13996e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c3 f13997f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MusicMvMakerUI f13998g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(v4 v4Var, c3 c3Var, MusicMvMakerUI musicMvMakerUI, Continuation continuation) {
        super(2, continuation);
        this.f13996e = v4Var;
        this.f13997f = c3Var;
        this.f13998g = musicMvMakerUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f13996e, this.f13997f, this.f13998g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f13995d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.j jVar = this.f13996e.f142676h.B;
            z zVar = new z(this.f13997f, this.f13998g);
            this.f13995d = 1;
            if (((kotlinx.coroutines.flow.r) jVar).a(zVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
