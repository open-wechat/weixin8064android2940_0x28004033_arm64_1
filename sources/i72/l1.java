package i72;

import android.content.res.Resources;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class l1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f267828e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f267829f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(m82.h hVar, Continuation continuation, u1 u1Var, di5.l lVar) {
        super(2, continuation);
        this.f267827d = hVar;
        this.f267828e = u1Var;
        this.f267829f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l1(this.f267827d, continuation, this.f267828e, this.f267829f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        l1 l1Var = (l1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        l1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f267827d).f303333b;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "newModifyAnchorBattle fail: " + aVar2, null);
        ch0.j jVar = aVar2.f303331a;
        String string = jVar != null ? jVar.f23799g : null;
        boolean z16 = string == null || string.length() == 0;
        u1 u1Var = this.f267828e;
        if (z16) {
            string = u1Var.B3().getResources().getString(R.string.ecp);
        }
        u7.g(u1Var.B3(), string);
        di5.l lVar = this.f267829f;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}
