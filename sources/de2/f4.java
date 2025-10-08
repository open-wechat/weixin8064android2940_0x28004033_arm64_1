package de2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f210385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f210386e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k4 f210387f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(LinkedList linkedList, k4 k4Var, Continuation continuation) {
        super(2, continuation);
        this.f210386e = linkedList;
        this.f210387f = k4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f4(this.f210386e, this.f210387f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f210385d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f210385d = 1;
            if (kotlinx.coroutines.j1.b(15000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        LinkedList<xd2.p> linkedList = this.f210386e;
        k4 k4Var = this.f210387f;
        for (xd2.p pVar : linkedList) {
            ArrayList arrayList = ki0.v.f289678a.f289679a;
            kotlin.jvm.internal.o.f(arrayList, "getRemoteUserConfigList(...)");
            synchronized (arrayList) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((ki0.t) next).f289670d, pVar.f422719a)) {
                        break;
                    }
                }
            }
            if (next == null) {
                com.tencent.mm.sdk.platformtools.m2.j(k4Var.f210430f, "startCloseLinkCheck, start close link mic, id: " + pVar.f422719a, null);
                k4.H(k4Var, pVar, 1, true, true, null, 16, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
