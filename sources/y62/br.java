package y62;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.pp2;

/* loaded from: classes9.dex */
public final class br extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f430329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pp2 f430330e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br(er erVar, pp2 pp2Var, Continuation continuation) {
        super(2, continuation);
        this.f430329d = erVar;
        this.f430330e = pp2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new br(this.f430329d, this.f430330e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws InterruptedException {
        br brVar = (br) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        brVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        LinkedList<FinderJumpInfo> list = this.f430330e.getList(0);
        kotlin.jvm.internal.o.f(list, "getJump_infos(...)");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        for (FinderJumpInfo finderJumpInfo : list) {
            kotlin.jvm.internal.o.d(finderJumpInfo);
            arrayList2.add(new qb2.h(finderJumpInfo));
        }
        arrayList.addAll(arrayList2);
        er erVar = this.f430329d;
        er.P3(erVar, arrayList);
        er.T3(erVar, arrayList);
        s65.a1.f(new ar(erVar));
        return oh5.f0.f319900a;
    }
}
