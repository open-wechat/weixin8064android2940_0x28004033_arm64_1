package vj2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f383417d;

    /* renamed from: e */
    public final /* synthetic */ hi3.q f383418e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.protobuf.g f383419f;

    /* renamed from: g */
    public final /* synthetic */ int f383420g;

    /* renamed from: h */
    public final /* synthetic */ int f383421h;

    /* renamed from: i */
    public final /* synthetic */ d f383422i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(hi3.q qVar, com.tencent.mm.protobuf.g gVar, int i16, int i17, d dVar, Continuation continuation) {
        super(2, continuation);
        this.f383418e = qVar;
        this.f383419f = gVar;
        this.f383420g = i16;
        this.f383421h = i17;
        this.f383422i = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f383418e, this.f383419f, this.f383420g, this.f383421h, this.f383422i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        di3.a aVar;
        a aVar2;
        b bVar;
        uh5.a aVar3 = uh5.a.f373049d;
        int i16 = this.f383417d;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f383418e.f261974d) {
                di3.e eVar = u.f383474l;
                com.tencent.mm.protobuf.g gVar = this.f383419f;
                this.f383417d = 1;
                eVar.getClass();
                obj = kotlinx.coroutines.l.g(p1.f293216c, new di3.c(eVar, gVar, null), this);
                if (obj == aVar3) {
                    return aVar3;
                }
                aVar = (di3.a) obj;
            } else {
                di3.e eVar2 = u.f383474l;
                int i17 = this.f383420g;
                int i18 = this.f383421h;
                hi3.m mVar = new hi3.m(null, null, null);
                Long l16 = new Long(this.f383422i.f383391a);
                com.tencent.mm.protobuf.g gVar2 = this.f383419f;
                this.f383417d = 2;
                eVar2.getClass();
                obj = kotlinx.coroutines.l.g(p1.f293216c, new di3.b(i17, 0, i18, mVar, eVar2, l16, gVar2, null), this);
                if (obj == aVar3) {
                    return aVar3;
                }
                aVar = (di3.a) obj;
            }
        } else if (i16 == 1) {
            ResultKt.throwOnFailure(obj);
            aVar = (di3.a) obj;
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            aVar = (di3.a) obj;
        }
        if (aVar == null) {
            m2.j("ShootComposingTemplateManager", "load more data failed", null);
            return null;
        }
        Object obj2 = u.f383469g;
        int i19 = this.f383420g;
        d dVar = this.f383422i;
        synchronized (obj2) {
            Map map = (Map) ((HashMap) u.f383470h).get(new Integer(i19));
            if (map != null && (aVar2 = (a) map.get(dVar)) != null && (bVar = aVar2.f383383b) != null) {
                ArrayList arrayList = aVar.f211707a;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : arrayList) {
                    if (hashSet.add(((hi3.o) obj3).f261957b)) {
                        arrayList2.add(obj3);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (true) {
                    boolean z17 = false;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    hi3.o oVar = (hi3.o) next;
                    List list = bVar.f383386c;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it5 = list.iterator();
                        while (it5.hasNext()) {
                            if (kotlin.jvm.internal.o.b(((hi3.o) it5.next()).f261957b, oVar.f261957b)) {
                                break;
                            }
                        }
                    }
                    z17 = true;
                    if (z17) {
                        arrayList3.add(next);
                    }
                }
                int size = bVar.f383386c.size();
                int size2 = arrayList3.size();
                boolean z18 = aVar.f211709c == 0;
                bVar.f383387d = aVar.f211710d;
                bVar.f383388e = z18;
                bVar.f383386c.addAll(arrayList3);
                StringBuilder sb6 = new StringBuilder();
                sb6.append("getOrCreateLoadMoreJob: reachEnd: ");
                if (!z18) {
                    z16 = false;
                }
                sb6.append(z16);
                sb6.append(", currentSize: ");
                sb6.append(size);
                sb6.append(", newPageSize: ");
                sb6.append(size2);
                m2.j("ShootComposingTemplateManager", sb6.toString(), null);
                return arrayList3;
            }
            return null;
        }
    }
}
