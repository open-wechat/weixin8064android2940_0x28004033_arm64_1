package com.tencent.mm.storage;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class t7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f183801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f183802e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(ArrayList arrayList, ArrayList arrayList2, Continuation continuation) {
        super(2, continuation);
        this.f183801d = arrayList;
        this.f183802e = arrayList2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t7(this.f183801d, this.f183802e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f183801d.addAll(this.f183802e);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "init after to start identify all data size: " + this.f183801d.size(), null);
        yo.n nVar = yo.o.f438025c;
        if (nVar == null) {
            return null;
        }
        ArrayList list = this.f183801d;
        kotlin.jvm.internal.o.g(list, "list");
        if (nVar.f438013e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageDataManager", "startIdentify >> isDoingWork", null);
        } else {
            nVar.f438013e = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageDataManager", "initToStartIdentify >> data size: " + list.size(), null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            fs4.l.f233241b = jCurrentTimeMillis;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryConsumeTimeReporter", "setStartTimeStamp >> " + jCurrentTimeMillis, null);
            fs4.i.f233207b = jCurrentTimeMillis;
            fs4.l.f233247h = (long) list.size();
            fs4.l.f233256q = 1;
            if (true ^ list.isEmpty()) {
                nVar.f438009a = yo.b.f437940f;
                yo.r0.f438043a.j(list);
                nVar.f438015g.postValue(yo.c.f437946e);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageDataManager", "initToStartIdentify image list is empty", null);
                nVar.f438009a = yo.b.f437939e;
                nVar.f438015g.postValue(yo.c.f437948g);
                fs4.l.f233240a.a(6, 0, 0L);
            }
        }
        return oh5.f0.f319900a;
    }
}
