package com.tencent.mm.sdk.platformtools;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f182143d;

    /* renamed from: e */
    public /* synthetic */ Object f182144e;

    /* renamed from: f */
    public final /* synthetic */ long f182145f;

    /* renamed from: g */
    public final /* synthetic */ String f182146g;

    /* renamed from: h */
    public final /* synthetic */ j3 f182147h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(long j16, String str, Continuation continuation, j3 j3Var) {
        super(2, continuation);
        this.f182145f = j16;
        this.f182146g = str;
        this.f182147h = j3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i3 i3Var = new i3(this.f182145f, this.f182146g, continuation, this.f182147h);
        i3Var.f182144e = obj;
        return i3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        ArrayList<List> arrayList;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f182143d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var2 = (kotlinx.coroutines.x0) this.f182144e;
            long j16 = this.f182145f;
            this.f182144e = x0Var2;
            this.f182143d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
            x0Var = x0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (kotlinx.coroutines.x0) this.f182144e;
            ResultKt.throwOnFailure(obj);
        }
        if (!kotlinx.coroutines.y0.h(x0Var)) {
            return oh5.f0.f319900a;
        }
        fa faVar = fa.f182084a;
        String str = this.f182146g;
        synchronized (faVar) {
            HashMap map = fa.f182086c;
            Object obj2 = map.get(str);
            Queue queue = obj2 instanceof Queue ? (Queue) obj2 : null;
            if (queue != null) {
                map.remove(str);
                arrayList = new ArrayList(queue);
            } else {
                arrayList = null;
            }
        }
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (List list : arrayList) {
                kotlin.jvm.internal.o.d(list);
                ph5.h0.u(arrayList2, list);
            }
            if (!arrayList2.isEmpty()) {
                m2.j(this.f182147h.f182295f, "clear file slots:\n".concat(ph5.n0.e0(arrayList2, "\n", null, null, 0, null, null, 62, null)), null);
                ((rd5.t0) rd5.t0.f344539d).p(new h3(arrayList2));
            }
        }
        fa faVar2 = fa.f182084a;
        fa.f182085b.remove(this.f182146g);
        return oh5.f0.f319900a;
    }
}
