package i72;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;
import wq4.th1;
import zd2.d4;

/* loaded from: classes3.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.p f267882e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f267883f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(m82.h hVar, Continuation continuation, xd2.p pVar, r0 r0Var) {
        super(2, continuation);
        this.f267881d = hVar;
        this.f267882e = pVar;
        this.f267883f = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f267881d, continuation, this.f267882e, this.f267883f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p pVar = (p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        pVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        FinderContact finderContact;
        FinderContact finderContact2;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f267881d).f303333b).f303331a;
        if (jVar == null || (str = jVar.f23799g) == null) {
            str = "";
        }
        int i16 = jVar != null ? jVar.f23798f : 0;
        int i17 = jVar != null ? jVar.f23797e : 0;
        xd2.p pVar = this.f267882e;
        pVar.f422730l = 0;
        zb2.h hVar = zb2.h.f443354a;
        th1 th1Var = pVar.f422736r;
        hVar.b((th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact2.getUsername());
        List list = ((d4) this.f267883f.business(d4.class)).f443708t;
        kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserTempList>(...)");
        ah0.v.H(list, new m(this.f267882e));
        List list2 = ((d4) this.f267883f.business(d4.class)).f443698o;
        kotlin.jvm.internal.o.f(list2, "<get-linkMicUserList>(...)");
        ah0.v.H(list2, new n(this.f267882e));
        List list3 = ((d4) this.f267883f.business(d4.class)).f443699p;
        kotlin.jvm.internal.o.f(list3, "<get-recomApplylinkMicUserList>(...)");
        ah0.v.H(list3, new o(this.f267882e));
        Map map = ((d4) this.f267883f.business(d4.class)).f443710u;
        kotlin.jvm.internal.o.f(map, "<get-anchorPkCarryMicUserMap>(...)");
        String str2 = this.f267882e.f422719a;
        synchronized (map) {
            map.remove(str2);
        }
        if (str.length() > 0) {
            u7.g(this.f267883f.B3(), str);
        }
        StringBuilder sb6 = new StringBuilder("accept pk response fail, errCode: ");
        sb6.append(i16);
        sb6.append(" errMsg: ");
        sb6.append(str);
        sb6.append(" errType: ");
        sb6.append(i17);
        sb6.append(" applyId: ");
        sb6.append(this.f267882e.f422742x);
        sb6.append(" , nickName: ");
        th1 th1Var2 = this.f267882e.f422736r;
        sb6.append((th1Var2 == null || (finderContact = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact.getNickname());
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
