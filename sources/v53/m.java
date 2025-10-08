package v53;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;
import ph5.n0;

/* loaded from: classes.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f378832d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f378833e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f378834f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f378835g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x0 f378836h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f378837i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h f378838m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(List list, p pVar, x0 x0Var, di5.l lVar, h hVar, Continuation continuation) {
        super(2, continuation);
        this.f378834f = list;
        this.f378835g = pVar;
        this.f378836h = x0Var;
        this.f378837i = lVar;
        this.f378838m = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m mVar = new m(this.f378834f, this.f378835g, this.f378836h, this.f378837i, this.f378838m, continuation);
        mVar.f378833e = obj;
        return mVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.List] */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        ArrayList arrayList;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f378832d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f378833e;
            StringBuilder sb6 = new StringBuilder("handleRetryUsernames retryUsernames:");
            List list = this.f378834f;
            sb6.append(list);
            sb6.append(' ');
            m2.j("MicroMsg.InitBatchGetContactHelperV3", sb6.toString(), null);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add((String) it.next());
                if (arrayList2.size() >= 100) {
                    List listQ0 = n0.Q0(arrayList2);
                    arrayList2.clear();
                    ArrayList arrayList5 = arrayList4;
                    arrayList5.add(p.a(this.f378835g, x0Var, listQ0, this.f378836h, this.f378837i, this.f378838m));
                    arrayList4 = arrayList5;
                }
            }
            ArrayList arrayList6 = arrayList4;
            if (!arrayList2.isEmpty()) {
                arrayList6.add(p.a(this.f378835g, x0Var, n0.Q0(arrayList2), this.f378836h, this.f378837i, this.f378838m));
            }
            this.f378833e = arrayList3;
            this.f378832d = 1;
            objA = kotlinx.coroutines.h.a(arrayList6, this);
            if (objA == aVar) {
                return aVar;
            }
            arrayList = arrayList3;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0Var;
            }
            ?? r26 = (List) this.f378833e;
            ResultKt.throwOnFailure(obj);
            arrayList = r26;
            objA = obj;
        }
        Iterator it5 = ((Iterable) objA).iterator();
        while (it5.hasNext()) {
            arrayList.addAll((List) it5.next());
        }
        if (!arrayList.isEmpty()) {
            m2.j("MicroMsg.InitBatchGetContactHelperV3", "handleRetryUsernames retryUsernames.isNotEmpty() ", null);
            x0 x0Var2 = this.f378836h;
            di5.l lVar = this.f378837i;
            h hVar = this.f378838m;
            this.f378833e = null;
            this.f378832d = 2;
            p pVar = this.f378835g;
            pVar.getClass();
            Object objF = y0.f(new m(arrayList, pVar, x0Var2, lVar, hVar, null), this);
            if (objF != uh5.a.f373049d) {
                objF = f0Var;
            }
            if (objF == aVar) {
                return aVar;
            }
        }
        return f0Var;
    }
}
