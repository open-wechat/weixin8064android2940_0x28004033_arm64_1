package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.js2;

/* loaded from: classes2.dex */
public final class fc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xc f126347d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f126348e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f126349f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc(xc xcVar, LinkedList linkedList, int i16, Continuation continuation) {
        super(2, continuation);
        this.f126347d = xcVar;
        this.f126348e = linkedList;
        this.f126349f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fc(this.f126347d, this.f126348e, this.f126349f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        BaseFeedLoader baseFeedLoader = this.f126347d.f128290g;
        LinkedList linkedList = this.f126348e;
        if (baseFeedLoader == null) {
            return linkedList;
        }
        List<E> listOfType = baseFeedLoader.getListOfType(BaseFinderFeed.class);
        listOfType.addAll(j42.a0.d(baseFeedLoader.getDataList().getBuffer(), BaseFinderFeed.class));
        int i16 = this.f126349f;
        List listB = j42.u.b(listOfType, i16);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            FinderObject finderObject = ((BaseFinderFeed) it.next()).getFeedObject().getFinderObject();
            js2 js2Var = new js2();
            js2Var.set(0, Long.valueOf(finderObject.getId()));
            js2Var.set(1, finderObject.getObjectNonceId());
            js2Var.set(2, Integer.valueOf(i16));
            arrayList.add(js2Var);
        }
        linkedList.addAll(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : linkedList) {
            if (!r11.J3().C3(i16, ((js2) obj2).getLong(0))) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }
}
