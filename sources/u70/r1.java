package u70;

import com.tencent.mm.ui.base.FlowLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.i95;

/* loaded from: classes.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f370606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f370607e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FlowLayout f370608f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f370609g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f370610h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f370611i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.a f370612m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ FlowLayout f370613n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.l f370614o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ i80.u f370615p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ di5.l f370616q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(k2 k2Var, String str, FlowLayout flowLayout, di5.a aVar, di5.a aVar2, di5.a aVar3, di5.a aVar4, FlowLayout flowLayout2, di5.l lVar, i80.u uVar, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f370606d = k2Var;
        this.f370607e = str;
        this.f370608f = flowLayout;
        this.f370609g = aVar;
        this.f370610h = aVar2;
        this.f370611i = aVar3;
        this.f370612m = aVar4;
        this.f370613n = flowLayout2;
        this.f370614o = lVar;
        this.f370615p = uVar;
        this.f370616q = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r1(this.f370606d, this.f370607e, this.f370608f, this.f370609g, this.f370610h, this.f370611i, this.f370612m, this.f370613n, this.f370614o, this.f370615p, this.f370616q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r1 r1Var = (r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        di5.l lVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f370606d.L3(this.f370607e, this.f370608f, this.f370609g, this.f370610h);
        this.f370606d.J3(this.f370607e, this.f370611i, this.f370612m, this.f370613n, this.f370614o);
        i80.u uVar = this.f370615p;
        i95 i95Var = uVar.f268230c;
        if ((i95Var != null ? i95Var.getLong(4) : 0L) != 0 && (lVar = this.f370616q) != null) {
            lVar.invoke(uVar.f268230c);
        }
        return oh5.f0.f319900a;
    }
}
