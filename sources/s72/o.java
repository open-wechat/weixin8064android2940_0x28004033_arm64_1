package s72;

import com.tencent.mm.plugin.finder.live.widget.FinderLiveConfettiView;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.k00;
import wq4.q04;

/* loaded from: classes3.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f353178d;

    /* renamed from: e */
    public int f353179e;

    /* renamed from: f */
    public final /* synthetic */ List f353180f;

    /* renamed from: g */
    public final /* synthetic */ r f353181g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(List list, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f353180f = list;
        this.f353181g = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f353180f, this.f353181g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        r rVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353179e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            List<k00> list = this.f353180f;
            if (list != null) {
                r rVar2 = this.f353181g;
                this.f353178d = rVar2;
                this.f353179e = 1;
                rVar2.getClass();
                kotlinx.coroutines.r rVar3 = new kotlinx.coroutines.r(uh5.f.b(this), 1);
                rVar3.j();
                us4.n nVar = new us4.n(rVar3);
                for (k00 k00Var : list) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    String string = k00Var.getString(0);
                    int integer = k00Var.getInteger(1);
                    q04 q04Var = new q04();
                    q04Var.set(9, com.tencent.mm.sdk.platformtools.z2.a(string));
                    q04Var.set(0, string);
                    q04Var.set(1, string);
                    String strK = j42.k.k(string);
                    q04Var.set(46, strK);
                    q04Var.set(47, strK);
                    oe2.l1 l1Var = new oe2.l1(q04Var, f40.f119622f, null, null, 12, null);
                    oe2.p1 p1Var = oe2.p1.f319052a;
                    gj0.c cVarA = p1Var.e().a(l1Var);
                    cVarA.h(p1Var.h(oe2.o1.f319025d));
                    cVarA.f247285d = new m(arrayList, arrayList2, integer, list, nVar);
                    cVarA.a();
                }
                objI = rVar3.i();
                uh5.a aVar2 = uh5.a.f373049d;
                if (objI == aVar) {
                    return aVar;
                }
                rVar = rVar2;
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        rVar = (r) this.f353178d;
        ResultKt.throwOnFailure(obj);
        objI = obj;
        oh5.l lVar = (oh5.l) objI;
        FinderLiveConfettiView finderLiveConfettiView = rVar.f353272m;
        if (finderLiveConfettiView != null) {
            finderLiveConfettiView.b((ArrayList) lVar.f319907d, (ArrayList) lVar.f319908e);
        }
        return oh5.f0.f319900a;
    }
}
