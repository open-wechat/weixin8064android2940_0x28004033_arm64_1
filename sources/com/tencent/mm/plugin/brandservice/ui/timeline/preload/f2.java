package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.sdk.platformtools.fa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f88913d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f88914e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f88915f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f88916g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p2 f88917h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(long j16, String str, Continuation continuation, p2 p2Var) {
        super(2, continuation);
        this.f88915f = j16;
        this.f88916g = str;
        this.f88917h = p2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f2 f2Var = new f2(this.f88915f, this.f88916g, continuation, this.f88917h);
        f2Var.f88914e = obj;
        return f2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException {
        kotlinx.coroutines.x0 x0Var;
        ArrayList arrayList;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f88913d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var2 = (kotlinx.coroutines.x0) this.f88914e;
            long j16 = this.f88915f;
            this.f88914e = x0Var2;
            this.f88913d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
            x0Var = x0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (kotlinx.coroutines.x0) this.f88914e;
            ResultKt.throwOnFailure(obj);
        }
        if (!kotlinx.coroutines.y0.h(x0Var)) {
            return oh5.f0.f319900a;
        }
        fa faVar = fa.f182084a;
        String str = this.f88916g;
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
            p2 p2Var = this.f88917h;
            p2 p2Var2 = p2.f89035a;
            p2Var.n(arrayList, 0L, null);
        }
        fa.f182085b.remove(this.f88916g);
        return oh5.f0.f319900a;
    }
}
