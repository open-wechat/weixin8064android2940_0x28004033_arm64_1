package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.cj;
import wq4.hj;

/* loaded from: classes12.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f179057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f179058e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, Continuation continuation) {
        super(2, continuation);
        this.f179058e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f179058e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f179057d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z zVar = z.f179182a;
            if (!z.f179207z) {
                String str = this.f179058e;
                if (zVar.x(str)) {
                    z.f179207z = true;
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(str);
                    this.f179057d = 1;
                    obj = zVar.d(7, linkedList, null, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                }
            }
            return f0Var;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        hj hjVar = (hj) obj;
        z zVar2 = z.f179182a;
        z.f179207z = false;
        LinkedList<cj> linkedList2 = hjVar != null ? hjVar.f400818d : null;
        if (linkedList2 == null) {
            return f0Var;
        }
        for (cj cjVar : linkedList2) {
            if (x8.K0(cjVar.f396448e)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFinderLiveLogic", "checkLiveRedDotNotify live stop!", null);
                z zVar3 = z.f179182a;
                zVar3.u(cjVar);
                String str2 = cjVar.f396447d;
                String str3 = z.f179202u;
                if (str3 != null && kotlin.jvm.internal.o.b(str2, str3)) {
                    z.f179202u = null;
                    z.f179203v = null;
                    z.f179204w = null;
                }
                zVar3.t();
                zVar3.y();
            } else {
                z.f179182a.u(cjVar);
                z.f179204w = cjVar.f396452i;
            }
        }
        return f0Var;
    }
}
