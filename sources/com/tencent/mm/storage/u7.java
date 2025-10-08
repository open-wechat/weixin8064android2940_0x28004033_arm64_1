package com.tencent.mm.storage;

import com.tencent.mm.api.QueryImageData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f183819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f183820e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f183821f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(ArrayList arrayList, ArrayList arrayList2, Continuation continuation) {
        super(2, continuation);
        this.f183820e = arrayList;
        this.f183821f = arrayList2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u7(this.f183820e, this.f183821f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f183819d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "initDBWithData", null);
            StringBuilder sb6 = new StringBuilder("init after to insert data >> dataList: ");
            ArrayList arrayList = this.f183820e;
            sb6.append(arrayList.size());
            sb6.append(", oldNoRecData: ");
            ArrayList arrayList2 = this.f183821f;
            sb6.append(arrayList2.size());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", sb6.toString(), null);
            fs4.l.f233245f = arrayList.size();
            fs4.l.f233246g = arrayList2.size();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                v7.f183842a.c((QueryImageData) it.next(), yo.o.f438024b);
            }
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            t7 t7Var = new t7(arrayList, arrayList2, null);
            this.f183819d = 1;
            obj = kotlinx.coroutines.l.g(f3Var, t7Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
