package rq0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f348276e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f348276e = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q2(this.f348276e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.maas.moviecomposing.c cVar;
        int i16;
        Object obj2;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f348275d;
        c5 c5Var = this.f348276e;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f348275d = 1;
            if (c5.Y3(c5Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        float fMa = ((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).ma();
        ArrayList<lo0.a> arrayList = c5Var.D;
        kotlin.jvm.internal.o.g(arrayList, "<this>");
        boolean zIsEmpty = arrayList.isEmpty();
        com.tencent.maas.moviecomposing.c cVar2 = com.tencent.maas.moviecomposing.c.ASPECT_RATIO_9x16;
        if (!zIsEmpty) {
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            for (lo0.a aVar2 : arrayList) {
                kotlin.jvm.internal.o.g(aVar2, "<this>");
                int i18 = aVar2.f298873b;
                if (i18 <= 0 || (i16 = aVar2.f298874c) <= 0) {
                    cVar = cVar2;
                } else {
                    float f16 = (i18 * 1.0f) / i16;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it = ((ph5.h) mr0.a.f306289a).iterator();
                    while (it.hasNext()) {
                        com.tencent.maas.moviecomposing.c cVar3 = (com.tencent.maas.moviecomposing.c) it.next();
                        Float fA = mr0.b.a(cVar3);
                        if (fA != null) {
                            linkedHashMap.put(fA, cVar3);
                        }
                    }
                    Iterator it5 = linkedHashMap.keySet().iterator();
                    if (it5.hasNext()) {
                        Object next = it5.next();
                        if (it5.hasNext()) {
                            float fAbs = Math.abs(f16 - ((Number) next).floatValue());
                            do {
                                Object next2 = it5.next();
                                float fAbs2 = Math.abs(f16 - ((Number) next2).floatValue());
                                if (Float.compare(fAbs, fAbs2) > 0) {
                                    next = next2;
                                    fAbs = fAbs2;
                                }
                            } while (it5.hasNext());
                        }
                        obj2 = next;
                    } else {
                        obj2 = null;
                    }
                    cVar = (com.tencent.maas.moviecomposing.c) linkedHashMap.getOrDefault((Float) obj2, cVar2);
                }
                arrayList2.add(cVar);
            }
            Iterator it6 = arrayList2.iterator();
            if (!it6.hasNext()) {
                throw new NoSuchElementException();
            }
            com.tencent.maas.moviecomposing.c next3 = it6.next();
            if (it6.hasNext()) {
                Float fA2 = mr0.b.a((com.tencent.maas.moviecomposing.c) next3);
                float fFloatValue = fA2 != null ? fA2.floatValue() : fMa;
                do {
                    Object next4 = it6.next();
                    Float fA3 = mr0.b.a((com.tencent.maas.moviecomposing.c) next4);
                    float fFloatValue2 = fA3 != null ? fA3.floatValue() : fMa;
                    next3 = next3;
                    if (Float.compare(fFloatValue, fFloatValue2) > 0) {
                        next3 = next4;
                        fFloatValue = fFloatValue2;
                    }
                } while (it6.hasNext());
            }
            cVar2 = next3;
        }
        c5Var.r4().getViewTreeObserver().addOnGlobalLayoutListener(new p2(c5Var, cVar2));
        return cVar2;
    }
}
