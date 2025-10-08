package i72;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.h4;
import qb2.yc;
import wq4.fv1;
import wq4.hg1;
import wq4.o76;
import zd2.d4;

/* loaded from: classes3.dex */
public final class k2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f267811d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m82.h f267812e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f267813f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ yc f267814g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LinkedList f267815h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f267816i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(m82.h hVar, Continuation continuation, y2 y2Var, yc ycVar, LinkedList linkedList, di5.l lVar) {
        super(2, continuation);
        this.f267812e = hVar;
        this.f267813f = y2Var;
        this.f267814g = ycVar;
        this.f267815h = linkedList;
        this.f267816i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k2(this.f267812e, continuation, this.f267813f, this.f267814g, this.f267815h, this.f267816i);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267811d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String string = ((hg1) ((m82.i) this.f267812e).f303345b).getString(1);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicVisitorBattlePkController", "anchorApplyVisitorBattle success battleId: " + string, null);
            y2 y2Var = this.f267813f;
            d4 d4Var = (d4) y2Var.business(d4.class);
            yc ycVar = this.f267814g;
            h4 h4Var = new h4(string, 0L, 0, 0, 6, null, ycVar.f335168a, ycVar.f335169b, ycVar.f335170c, this.f267815h, null, null, ycVar.f335172e, 0, 0, 27694, null);
            xd2.k kVar = new xd2.k(((zd2.v0) y2Var.business(zd2.v0.class)).f444185n, "", 0L, 0, false, null, 0L, true, 0L, null, 0, 1912, null);
            List list = h4Var.f334439f;
            list.add(kVar);
            Iterator it = this.f267815h.iterator();
            while (it.hasNext()) {
                LinkedList list2 = ((fv1) it.next()).getList(0);
                kotlin.jvm.internal.o.f(list2, "getMembers(...)");
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    list.add(new xd2.k(((o76) it5.next()).getString(0), "", 0L, 0, false, null, 0L, false, 0L, null, 0, 2040, null));
                }
            }
            d4Var.Y = h4Var;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            m2 m2Var = new m2(y2Var, ycVar, null);
            this.f267811d = 1;
            if (kotlinx.coroutines.l.g(f3Var, m2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        di5.l lVar = this.f267816i;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        return oh5.f0.f319900a;
    }
}
