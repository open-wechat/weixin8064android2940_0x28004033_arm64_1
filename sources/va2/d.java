package va2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import ph5.n0;
import qb2.c7;
import wq4.ia1;
import wq4.th1;
import zd2.p2;

/* loaded from: classes3.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f380551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f380552e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f380553f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ th1 f380554g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m82.h hVar, Continuation continuation, p pVar, int i16, th1 th1Var) {
        super(2, continuation);
        this.f380551d = hVar;
        this.f380552e = pVar;
        this.f380553f = i16;
        this.f380554g = th1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f380551d, continuation, this.f380552e, this.f380553f, this.f380554g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String username;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ia1 ia1Var = (ia1) ((m82.i) this.f380551d).f303345b;
        p pVar = this.f380552e;
        ArrayList arrayList = pVar.f380602h;
        int i16 = this.f380553f;
        ga2.i iVar = (ga2.i) n0.Y(arrayList, i16);
        if (iVar != null) {
            iVar.f236970d = ga2.h.f236968f;
        }
        pVar.f380603i.notifyItemChanged(i16);
        Map map = ((p2) pVar.f380596b.a(p2.class)).A;
        kotlin.jvm.internal.o.f(map, "<get-invitedVisitorExpiredMap>(...)");
        FinderContact finderContact = (FinderContact) this.f380554g.getCustom(0);
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        map.put(username, new c7(ia1Var.getLong(1) * 1000, pVar.f380597c.b()));
        return oh5.f0.f319900a;
    }
}
