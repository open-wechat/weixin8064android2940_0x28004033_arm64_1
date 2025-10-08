package x54;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import e64.n1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import t54.d0;
import t54.e0;

/* loaded from: classes4.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f420892d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f420893e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f420894f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(e0 e0Var, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f420893e = e0Var;
        this.f420894f = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f420893e, this.f420894f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f420892d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f420892d = 1;
            obj = kotlinx.coroutines.l.g(p1.f293216c, new v54.a(2L, 0L, 50L, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        LinkedList linkedList = (LinkedList) obj;
        if (linkedList == null) {
            return null;
        }
        e0 e0Var = this.f420893e;
        e0Var.getClass();
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList2.add(u54.b.a((n1) it.next()));
        }
        ArrayList arrayListA = e0Var.a(linkedList2);
        d0 d0Var = e0.f361620c;
        m2.j("MicroMsg.TopicSelfItemHelper", "setTopicHistoryIconTextStatusHistory >> " + linkedList2.size(), null);
        LinkedList linkedList3 = e0.f361622e;
        linkedList3.clear();
        linkedList3.addAll(linkedList2);
        return Boolean.valueOf(this.f420894f.addAll(arrayListA));
    }
}
