package i72;

import android.content.res.Resources;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class h1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267768d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f267769e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f267770f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(m82.h hVar, Continuation continuation, u1 u1Var, di5.l lVar) {
        super(2, continuation);
        this.f267768d = hVar;
        this.f267769e = u1Var;
        this.f267770f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h1(this.f267768d, continuation, this.f267769e, this.f267770f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        h1 h1Var = (h1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f267768d).f303333b).f303331a;
        String string = jVar != null ? jVar.f23799g : null;
        int i16 = jVar != null ? jVar.f23798f : 0;
        int i17 = jVar != null ? jVar.f23797e : 0;
        boolean z16 = string == null || string.length() == 0;
        u1 u1Var = this.f267769e;
        if (z16) {
            string = u1Var.B3().getResources().getString(R.string.d6m);
        }
        u7.g(u1Var.B3(), string);
        di5.l lVar = this.f267770f;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "modifyAnchorBattle fail, errCode: " + i16 + " errMsg: " + string + " errType: " + i17, null);
        return oh5.f0.f319900a;
    }
}
