package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class o2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267872d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f267873e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f267874f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(m82.h hVar, Continuation continuation, di5.l lVar, y2 y2Var) {
        super(2, continuation);
        this.f267872d = hVar;
        this.f267873e = lVar;
        this.f267874f = y2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o2(this.f267872d, continuation, this.f267873e, this.f267874f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o2 o2Var = (o2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f267872d).f303333b;
        di5.l lVar = this.f267873e;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        ch0.j jVar = aVar2.f303331a;
        if (jVar == null || (str = jVar.f23799g) == null) {
            str = "";
        }
        int i16 = jVar != null ? jVar.f23798f : 0;
        int i17 = jVar != null ? jVar.f23797e : 0;
        if (str.length() > 0) {
            u7.g(this.f267874f.B3(), str);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicVisitorBattlePkController", "modifyBattleInfo fail, errCode: " + i16 + " errMsg: " + str + " errType: " + i17, null);
        return oh5.f0.f319900a;
    }
}
