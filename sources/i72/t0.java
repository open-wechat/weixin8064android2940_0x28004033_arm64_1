package i72;

import com.tencent.mm.plugin.finder.live.plugin.q7;
import com.tencent.mm.plugin.finder.live.plugin.sa;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;
import qb2.h4;
import wq4.cv1;
import wq4.fv1;
import wq4.o76;
import zd2.d4;

/* loaded from: classes3.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f267940e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u1 f267941f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qb2.m f267942g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(m82.h hVar, Continuation continuation, di5.l lVar, u1 u1Var, qb2.m mVar) {
        super(2, continuation);
        this.f267939d = hVar;
        this.f267940e = lVar;
        this.f267941f = u1Var;
        this.f267942g = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f267939d, continuation, this.f267940e, this.f267941f, this.f267942g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t0 t0Var = (t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        cv1 cv1Var = (cv1) ((m82.i) this.f267939d).f303345b;
        String string = cv1Var.getString(2);
        int integer = cv1Var.getInteger(1);
        if (integer <= 0) {
            integer = 60;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicAnchorBattlePkController", "anchorNewApplyBattle success battleId: " + string + " confirmTTl: " + integer + " curServerTime: " + kc.a(), null);
        di5.l lVar = this.f267940e;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        u1 u1Var = this.f267941f;
        d4 d4Var = (d4) u1Var.business(d4.class);
        qb2.m mVar = this.f267942g;
        h4 h4Var = new h4(string, 0L, 0, 0, 0, null, mVar.f334611a, mVar.f334612b, mVar.f334613c, mVar.f334616f, null, null, mVar.f334615e, 0, 0, 27694, null);
        xd2.k kVar = new xd2.k(((zd2.v0) u1Var.business(zd2.v0.class)).f444185n, "", 0L, 0, false, null, 0L, true, 0L, null, 0, 1912, null);
        List list = h4Var.f334439f;
        list.add(kVar);
        Iterator it = mVar.f334616f.iterator();
        while (it.hasNext()) {
            int i16 = 0;
            LinkedList<o76> list2 = ((fv1) it.next()).getList(0);
            kotlin.jvm.internal.o.f(list2, "getMembers(...)");
            for (o76 o76Var : list2) {
                list.add(new xd2.k(o76Var.getString(i16), o76Var.getString(1), 0L, 0, false, null, 0L, false, 0L, null, 0, 2040, null));
                i16 = 0;
            }
        }
        d4Var.Y = h4Var;
        sa saVar = (sa) u1Var.E3(sa.class);
        if (saVar != null) {
            saVar.D1();
        }
        q7 q7Var = (q7) u1Var.E3(q7.class);
        if (q7Var != null) {
            q7Var.H1(1);
        }
        zb2.h hVar = zb2.h.f443354a;
        long j16 = integer * 1000;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LinkMicTimeoutTimer", "startApplyBattleTimer delay:" + j16, null);
        com.tencent.mm.sdk.platformtools.x3.i(zb2.h.f443359f, j16);
        return oh5.f0.f319900a;
    }
}
