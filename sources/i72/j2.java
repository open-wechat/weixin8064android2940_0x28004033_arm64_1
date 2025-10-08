package i72;

import android.content.res.Resources;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class j2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f267793e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f267794f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(m82.h hVar, Continuation continuation, y2 y2Var, di5.l lVar) {
        super(2, continuation);
        this.f267792d = hVar;
        this.f267793e = y2Var;
        this.f267794f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j2(this.f267792d, continuation, this.f267793e, this.f267794f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        j2 j2Var = (j2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f267792d).f303333b).f303331a;
        String string = jVar != null ? jVar.f23799g : null;
        int i16 = jVar != null ? jVar.f23798f : 0;
        int i17 = jVar != null ? jVar.f23797e : 0;
        boolean z16 = string == null || string.length() == 0;
        y2 y2Var = this.f267793e;
        if (z16) {
            string = y2Var.B3().getResources().getString(R.string.d6m);
        }
        u7.g(y2Var.B3(), string);
        di5.l lVar = this.f267794f;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicVisitorBattlePkController", "anchorApplyVisitorBattle fail, errCode: " + i16 + " errMsg: " + string + " errType: " + i17, null);
        return oh5.f0.f319900a;
    }
}
