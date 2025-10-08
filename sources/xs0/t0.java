package xs0;

import android.content.res.Resources;
import com.tencent.mm.mj_template.album_template.widget.MusicV2State;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f427471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f427472e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b2 f427473f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MusicV2State f427474g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f427475h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(boolean z16, b2 b2Var, MusicV2State musicV2State, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f427472e = z16;
        this.f427473f = b2Var;
        this.f427474g = musicV2State;
        this.f427475h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f427472e, this.f427473f, this.f427474g, this.f427475h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f427471d;
        boolean z16 = this.f427472e;
        b2 b2Var = this.f427473f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "musicDrawer: show=" + z16, null);
            if (((Boolean) ((oh5.n) b2Var.f427305q).getValue()).booleanValue() && z16) {
                ls0.d.b(b2Var.a4(), null, 1, null);
                ls0.d dVarA4 = b2Var.a4();
                this.f427471d = 1;
                if (((os0.k0) dVarA4).c(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MusicV2State musicV2State = this.f427474g;
        if (!musicV2State.f65658h && z16) {
            musicV2State.f65658h = true;
        }
        s0 s0Var = new s0(this.f427475h, b2Var);
        ((rj3.d) b2Var.f427311w.getValue()).setShow(z16);
        ((rj3.d) b2Var.f427311w.getValue()).setOnVisibleChangeCallback(s0Var);
        return oh5.f0.f319900a;
    }
}
