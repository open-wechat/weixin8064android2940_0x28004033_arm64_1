package eq4;

import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class n0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HeroSeekBarView f223216d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(HeroSeekBarView heroSeekBarView, Continuation continuation) {
        super(2, continuation);
        this.f223216d = heroSeekBarView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n0(this.f223216d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n0 n0Var = (n0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f223216d.setUserSeekProgress(-1);
        return oh5.f0.f319900a;
    }
}
