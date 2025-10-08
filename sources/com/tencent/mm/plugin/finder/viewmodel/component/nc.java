package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class nc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f127188d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tb f127189e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f127190f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sb f127191g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ xc f127192h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FinderObject f127193i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc(List list, tb tbVar, int i16, sb sbVar, xc xcVar, FinderObject finderObject, Continuation continuation) {
        super(2, continuation);
        this.f127188d = list;
        this.f127189e = tbVar;
        this.f127190f = i16;
        this.f127191g = sbVar;
        this.f127192h = xcVar;
        this.f127193i = finderObject;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new nc(this.f127188d, this.f127189e, this.f127190f, this.f127191g, this.f127192h, this.f127193i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        nc ncVar = (nc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ncVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        List<FinderObject> list = this.f127188d;
        for (FinderObject finderObject : list) {
            ConcurrentSkipListSet concurrentSkipListSet = xc.f128284x;
            xc.f128284x.add(new Long(finderObject.getId()));
        }
        StringBuilder sb6 = new StringBuilder("[onEventHappen] successfully insert of type=");
        sb6.append(this.f127189e);
        sb6.append(' ');
        sb6.append(this.f127190f);
        sb6.append("! ");
        sb6.append(this.f127191g);
        sb6.append(" requestObj=");
        ConcurrentSkipListSet concurrentSkipListSet2 = xc.f128284x;
        xc xcVar = this.f127192h;
        sb6.append(xcVar.N3(this.f127193i));
        sb6.append(" insert=");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(xcVar.N3((FinderObject) it.next()));
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.EnhanceFeedUIC", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
