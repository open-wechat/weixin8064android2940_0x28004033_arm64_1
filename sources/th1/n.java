package th1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.f f364499d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f364500e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(com.tencent.wechat.aff.affroam.f fVar, v vVar, Continuation continuation) {
        super(2, continuation);
        this.f364499d = fVar;
        this.f364500e = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f364499d, this.f364500e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n nVar = (n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.wechat.aff.affroam.f fVar = this.f364499d;
        ArrayList arrayList = new ArrayList(fVar.f202433d.size());
        LinkedList linkedList = fVar.f202433d;
        kotlin.jvm.internal.o.f(linkedList, "getConversationId(...)");
        int i16 = 0;
        for (Object obj2 : linkedList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            String str = (String) obj2;
            kotlin.jvm.internal.o.d(str);
            Object obj3 = fVar.f202434e.get(i16);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            arrayList.add(new z(str, 0L, ((Number) obj3).longValue()));
            i16 = i17;
        }
        m2.j(d05.o.TAG, "loadDataImpl done, size=" + arrayList.size(), null);
        ft4.f fVarJ3 = this.f364500e.J3();
        kotlin.jvm.internal.o.d(fVarJ3);
        fVarJ3.v(new b(null, 1, null));
        fVarJ3.v(new a(arrayList, null, 2, null));
        return oh5.f0.f319900a;
    }
}
