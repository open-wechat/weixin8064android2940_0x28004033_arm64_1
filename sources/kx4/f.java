package kx4;

import androidx.recyclerview.widget.h0;
import com.tencent.mm.ui.tipsbar.s;
import di5.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.b1;
import ph5.c0;
import ph5.c1;
import ph5.g0;

/* loaded from: classes7.dex */
public final class f extends vh5.l implements p {

    /* renamed from: d */
    public int f294522d;

    /* renamed from: e */
    public /* synthetic */ Object f294523e;

    /* renamed from: f */
    public final /* synthetic */ l f294524f;

    /* renamed from: g */
    public final /* synthetic */ nx4.p f294525g;

    /* renamed from: h */
    public final /* synthetic */ long f294526h;

    /* renamed from: i */
    public final /* synthetic */ com.tencent.mm.ui.tipsbar.e f294527i;

    /* renamed from: m */
    public final /* synthetic */ boolean f294528m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l lVar, nx4.p pVar, long j16, com.tencent.mm.ui.tipsbar.e eVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f294524f = lVar;
        this.f294525g = pVar;
        this.f294526h = j16;
        this.f294527i = eVar;
        this.f294528m = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(this.f294524f, this.f294525g, this.f294526h, this.f294527i, this.f294528m, continuation);
        fVar.f294523e = obj;
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f294522d;
        int i17 = 0;
        nx4.p talkerInfo = this.f294525g;
        l lVar = this.f294524f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f294523e;
            new Long(System.currentTimeMillis() - lVar.f294543i);
            ArrayList arrayList = lVar.f294542h;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 2);
            Iterator it = arrayList.iterator();
            int i18 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i19 = i18 + 1;
                if (i18 < 0) {
                    c0.p();
                    throw null;
                }
                arrayList2.add(kotlinx.coroutines.l.b(x0Var, null, null, new b((v35.a) next, lVar, talkerInfo, null), 3, null));
                i18 = i19;
            }
            this.f294522d = 1;
            objA = kotlinx.coroutines.h.a(arrayList2, this);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        List<List> list = (List) objA;
        ArrayList arrayList3 = new ArrayList(list.size() + 2);
        for (List list2 : list) {
            if (list2 != null && (!list2.isEmpty())) {
                arrayList3.addAll(list2);
            }
        }
        lVar.getClass();
        g0.t(arrayList3, j.f294534d);
        o.f(talkerInfo, "$talkerInfo");
        Map mapL = c1.l(b1.d(new oh5.l("group_bar_list_length", Integer.valueOf(arrayList3.size()))), s.a(talkerInfo));
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            Object next2 = it5.next();
            int i26 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            u35.a aVar2 = (u35.a) next2;
            aVar2.f369712d = i17;
            aVar2.f369714f = mapL;
            i17 = i26;
        }
        androidx.recyclerview.widget.c0 c0VarA = h0.a(new u35.k(lVar.f294546o, arrayList3), true);
        c0VarA.a(new h(lVar, arrayList3, lVar.f294546o));
        Object objClone = arrayList3.clone();
        o.e(objClone, "null cannot be cast to non-null type java.util.ArrayList<com.tencent.mm.ui.tipsbar.data.BaseTipsBarData<*>>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tencent.mm.ui.tipsbar.data.BaseTipsBarData<*>> }");
        lVar.f294546o = (ArrayList) objClone;
        e eVar = new e(this.f294524f, this.f294526h, arrayList3, this.f294527i, c0VarA, this.f294528m);
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        c cVar = new c(eVar, null);
        this.f294522d = 2;
        if (kotlinx.coroutines.l.g(f3Var, cVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
