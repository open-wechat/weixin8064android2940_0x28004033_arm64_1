package bk1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import ph5.n0;
import wq4.z8;

/* loaded from: classes6.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f16648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f16649e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f16650f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f16651g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f16652h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f16653i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f16654m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(long j16, String str, int i16, int i17, int i18, int i19, Continuation continuation) {
        super(2, continuation);
        this.f16649e = j16;
        this.f16650f = str;
        this.f16651g = i16;
        this.f16652h = i17;
        this.f16653i = i18;
        this.f16654m = i19;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f16649e, this.f16650f, this.f16651g, this.f16652h, this.f16653i, this.f16654m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f16648d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Queue queue = z.f16664e;
            long j16 = this.f16649e;
            String str = this.f16650f;
            int i17 = this.f16651g;
            int i18 = this.f16652h;
            synchronized (queue) {
                z.f16663d = j16;
                ((LinkedList) queue).add(ph5.c0.d(str, new Integer(i17), new Integer(i18)));
            }
            this.f16648d = 1;
            if (j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Queue queue2 = z.f16664e;
        long j17 = this.f16649e;
        synchronized (queue2) {
            if (z.f16663d == j17) {
                if (!(queue2 == null || queue2.isEmpty())) {
                    ArrayList arrayList = new ArrayList(queue2);
                    ((LinkedList) queue2).clear();
                    arrayList.size();
                    List listV0 = n0.v0(arrayList);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listV0) {
                        List list = (List) obj2;
                        if (list != null && (list.get(0) instanceof String)) {
                            arrayList2.add(obj2);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : arrayList2) {
                        Object obj4 = ((List) obj3).get(0);
                        kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.String");
                        if (hashSet.add(com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.d((String) obj4))) {
                            arrayList3.add(obj3);
                        }
                    }
                    int i19 = this.f16653i;
                    int i26 = this.f16654m;
                    if (!arrayList3.isEmpty()) {
                        LinkedList linkedList = new LinkedList();
                        ArrayList<List> arrayList4 = new ArrayList();
                        for (Object obj5 : arrayList3) {
                            Object obj6 = ((List) obj5).get(0);
                            kotlin.jvm.internal.o.e(obj6, "null cannot be cast to non-null type kotlin.String");
                            if (vk4.i.l((String) obj6)) {
                                arrayList4.add(obj5);
                            }
                        }
                        for (List list2 : arrayList4) {
                            z8 z8Var = new z8();
                            Object obj7 = list2.get(0);
                            kotlin.jvm.internal.o.e(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj7;
                            z8Var.f415817e = str2;
                            z8Var.f415816d = z.f16660a.b(str2);
                            Object obj8 = list2.get(1);
                            kotlin.jvm.internal.o.e(obj8, "null cannot be cast to non-null type kotlin.Int");
                            z8Var.f415819g = ((Integer) obj8).intValue();
                            z8Var.f415818f = 1;
                            if (list2.size() > i26) {
                                Object obj9 = list2.get(i26);
                                kotlin.jvm.internal.o.e(obj9, "null cannot be cast to non-null type kotlin.Int");
                                if (((Integer) obj9).intValue() > 0) {
                                    Object obj10 = list2.get(i26);
                                    kotlin.jvm.internal.o.e(obj10, "null cannot be cast to non-null type kotlin.Int");
                                    z8Var.f415818f = ((Integer) obj10).intValue();
                                }
                            }
                            linkedList.add(z8Var);
                        }
                        z.f16660a.a(linkedList, i19);
                    }
                    return oh5.f0.f319900a;
                }
            }
            return oh5.f0.f319900a;
        }
    }
}
