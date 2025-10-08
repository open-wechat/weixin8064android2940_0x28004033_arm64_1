package com.tencent.mm.plugin.appbrand.networking;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import ph5.c1;

/* loaded from: classes.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f81164d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f81165e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f81166f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f81167g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(List list, long j16, Continuation continuation) {
        super(2, continuation);
        this.f81166f = list;
        this.f81167g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w0 w0Var = new w0(this.f81166f, this.f81167g, continuation);
        w0Var.f81165e = obj;
        return w0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f81164d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f81165e;
            List list = this.f81166f;
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(kotlinx.coroutines.l.b(x0Var, null, null, new v0((String) it.next(), this.f81167g, null), 3, null));
            }
            this.f81164d = 1;
            obj = kotlinx.coroutines.h.a(arrayList, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            if (((oh5.l) obj2).f319908e != null) {
                arrayList2.add(obj2);
            }
        }
        return c1.o(arrayList2);
    }
}
