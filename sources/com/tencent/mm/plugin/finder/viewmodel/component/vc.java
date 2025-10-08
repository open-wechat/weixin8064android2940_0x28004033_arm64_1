package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.al2;
import wq4.js2;

/* loaded from: classes2.dex */
public final class vc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f128093d;

    /* renamed from: e, reason: collision with root package name */
    public int f128094e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xc f128095f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f128096g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f128097h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ al2 f128098i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc(xc xcVar, int i16, List list, al2 al2Var, Continuation continuation) {
        super(2, continuation);
        this.f128095f = xcVar;
        this.f128096g = i16;
        this.f128097h = list;
        this.f128098i = al2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new vc(this.f128095f, this.f128096g, this.f128097h, this.f128098i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((vc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objG;
        LinkedList linkedList;
        al2 al2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f128094e;
        int i17 = this.f128096g;
        xc xcVar = this.f128095f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedList linkedList2 = new LinkedList();
            this.f128093d = linkedList2;
            this.f128094e = 1;
            ConcurrentSkipListSet concurrentSkipListSet = xc.f128284x;
            xcVar.getClass();
            LinkedList linkedList3 = new LinkedList();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new fc(xcVar, linkedList3, i17, null), this);
            if (objG == aVar) {
                return aVar;
            }
            linkedList = linkedList2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            linkedList = (LinkedList) this.f128093d;
            ResultKt.throwOnFailure(obj);
            objG = obj;
        }
        List list = (List) objG;
        ArrayList arrayList = new ArrayList();
        List list2 = this.f128097h;
        Iterator it = list2.iterator();
        while (true) {
            boolean z16 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            FinderObject finderObject = (FinderObject) next;
            Iterator it5 = list.iterator();
            int i18 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i18 = -1;
                    break;
                }
                if (((js2) it5.next()).getLong(0) == finderObject.getId()) {
                    break;
                }
                i18++;
            }
            if (i18 < 0) {
                ConcurrentSkipListSet concurrentSkipListSet2 = xc.f128284x;
                if (!xcVar.J3().C3(i17, finderObject.getId())) {
                    z16 = true;
                }
            }
            if (z16) {
                arrayList.add(next);
            }
        }
        Iterator it6 = arrayList.iterator();
        while (true) {
            boolean zHasNext = it6.hasNext();
            al2Var = this.f128098i;
            if (!zHasNext) {
                break;
            }
            FinderObject finderObject2 = (FinderObject) it6.next();
            js2 js2Var = new js2();
            js2Var.set(0, Long.valueOf(finderObject2.getId()));
            js2Var.set(1, finderObject2.getObjectNonceId());
            js2Var.set(3, ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(js2Var.getLong(0), al2Var.getInteger(5)));
            js2Var.set(2, 4);
            linkedList.add(js2Var);
        }
        StringBuilder sb6 = new StringBuilder("[reportUnreadFeed] (");
        sb6.append(list2.size());
        sb6.append(" => ");
        sb6.append(linkedList.size());
        sb6.append(") list=");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it7 = linkedList.iterator();
        while (it7.hasNext()) {
            arrayList2.add(ah0.v.t(((js2) it7.next()).getLong(0)));
        }
        sb6.append(arrayList2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.EnhanceFeedUIC", sb6.toString(), null);
        if (!linkedList.isEmpty()) {
            new g32.f(linkedList, al2Var).j();
        }
        return oh5.f0.f319900a;
    }
}
