package com.tencent.mm.plugin.finder.live.plugin;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.j02;
import wq4.k02;
import wq4.qg5;

/* loaded from: classes3.dex */
public final class ao extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f106003d;

    /* renamed from: e, reason: collision with root package name */
    public int f106004e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ no f106005f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao(no noVar, Continuation continuation) {
        super(2, continuation);
        this.f106005f = noVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ao(this.f106005f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ao) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objB;
        LinkedList toRestore;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f106004e;
        no noVar = this.f106005f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j02 j02Var = new j02();
            j02Var.set(1, g32.i4.f235504a.a(15763));
            j02Var.set(2, ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(noVar.f3734d.getContext()));
            j02Var.set(3, Long.valueOf(((zd2.x0) noVar.P0(zd2.x0.class)).f444313m));
            j02Var.set(4, Long.valueOf(((zd2.x0) noVar.P0(zd2.x0.class)).f444317q.getLong(0)));
            j02Var.set(7, ah0.b0.h(((zd2.x0) noVar.P0(zd2.x0.class)).f444314n));
            j02Var.set(5, noVar.f107597r);
            j02Var.set(6, md2.j4.f304079a.m());
            j02Var.set(8, new LinkedList(noVar.f107595p0));
            j02Var.set(9, 1);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "send free gifts " + noVar.f107595p0, null);
            LinkedList linkedList = new LinkedList(noVar.f107595p0);
            ((ArrayList) noVar.f107595p0).clear();
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 15763;
            lVar.f66576c = "/cgi-bin/micromsg-bin/finderliverewardfreegift";
            lVar.f66574a = j02Var;
            lVar.f66575b = new k02();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((pp2.b5) bv4.n0.c(pp2.b5.class))).aa();
            iVarAa.k(oVarA);
            this.f106003d = linkedList;
            this.f106004e = 1;
            objB = ch0.h.b(iVarAa, this);
            if (objB == aVar) {
                return aVar;
            }
            toRestore = linkedList;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            toRestore = (LinkedList) this.f106003d;
            ResultKt.throwOnFailure(obj);
            objB = obj;
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) objB;
        if (fVar.b()) {
            StringBuilder sb6 = new StringBuilder("send freeGifts ");
            sb6.append(toRestore);
            sb6.append(" success, succItems = ");
            sb6.append(((k02) fVar.f66523d).getList(1));
            sb6.append(" failItems = ");
            LinkedList<qg5> list = ((k02) fVar.f66523d).getList(2);
            kotlin.jvm.internal.o.f(list, "getFail_items(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (qg5 qg5Var : list) {
                arrayList.add("giftId " + qg5Var.getString(0) + ", failReason: " + qg5Var.getInteger(1));
            }
            sb6.append(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", sb6.toString(), null);
            h62.t tVar = (h62.t) noVar.P0(h62.t.class);
            LinkedList list2 = ((k02) fVar.f66523d).getList(2);
            kotlin.jvm.internal.o.f(list2, "getFail_items(...)");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list2, 10));
            Iterator it = list2.iterator();
            while (true) {
                str = "";
                if (!it.hasNext()) {
                    break;
                }
                String string = ((qg5) it.next()).getString(0);
                if (string != null) {
                    str = string;
                }
                arrayList2.add(str);
            }
            synchronized (tVar) {
                tVar.f259313u.removeAll(ph5.n0.V0(arrayList2));
                tVar.D3();
            }
            String str2 = noVar.f107597r;
            no.t1(noVar, str2 != null ? str2 : "", noVar.f107599t, noVar.f107598s, ((k02) fVar.f66523d).getList(1).size());
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveGiftSendPlugin", "send freeGifts " + toRestore + " failed, errCode = " + fVar.f66521b + ", errType = " + fVar.f66520a, null);
            h62.t tVar2 = (h62.t) noVar.P0(h62.t.class);
            kotlin.jvm.internal.o.g(toRestore, "toRestore");
            synchronized (tVar2) {
                tVar2.f259313u.removeAll(ph5.n0.V0(toRestore));
                tVar2.D3();
            }
        }
        return oh5.f0.f319900a;
    }
}
