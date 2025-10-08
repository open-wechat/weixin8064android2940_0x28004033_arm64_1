package com.tencent.mm.ui.chatting.viewitems;

import gf5.r40;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ln2;

/* loaded from: classes.dex */
public final class b9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f190634d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f190635e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ln2 f190636f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i9 f190637g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190638h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ nx4.c f190639i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ChattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder f190640m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(ln2 ln2Var, i9 i9Var, com.tencent.mm.storage.i8 i8Var, nx4.c cVar, ChattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder chattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder, Continuation continuation) {
        super(2, continuation);
        this.f190636f = ln2Var;
        this.f190637g = i9Var;
        this.f190638h = i8Var;
        this.f190639i = cVar;
        this.f190640m = chattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b9 b9Var = new b9(this.f190636f, this.f190637g, this.f190638h, this.f190639i, this.f190640m, continuation);
        b9Var.f190635e = obj;
        return b9Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        kotlinx.coroutines.x0 x0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f190634d;
        i9 i9Var = this.f190637g;
        oh5.f0 f0Var = oh5.f0.f319900a;
        ln2 ln2Var = this.f190636f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var2 = (kotlinx.coroutines.x0) this.f190635e;
            String string = ln2Var.getString(0);
            if (string == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgFinderShopWindow", "refreshWindowInfo, finderUsername is null!", null);
                return f0Var;
            }
            String strH1 = this.f190639i.s().h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            this.f190635e = x0Var2;
            this.f190634d = 1;
            objA = i9.a(i9Var, string, this.f190638h, strH1, this);
            if (objA == aVar) {
                return aVar;
            }
            x0Var = x0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (kotlinx.coroutines.x0) this.f190635e;
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        r40 r40Var = (r40) objA;
        if (r40Var == null || !kotlinx.coroutines.y0.h(x0Var)) {
            return f0Var;
        }
        ((com.tencent.mm.feature.finder.live.z5) ((s00.a1) bv4.n0.c(s00.a1.class))).Ia(ln2Var, r40Var);
        ChattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder chattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder = this.f190640m;
        i9Var.h(chattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder, ln2Var);
        if (ln2Var.getList(14) == null || ln2Var.getList(14) == null || ln2Var.getList(14).size() < 3) {
            return f0Var;
        }
        ArrayList arrayList = new ArrayList();
        LinkedList list = ln2Var.getList(14);
        if (list != null) {
            List listT = ph5.n0.T(list);
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(listT, 10));
            Iterator it = listT.iterator();
            while (it.hasNext()) {
                arrayList2.add(new j9((String) it.next(), false, 2, null));
            }
            arrayList.addAll(arrayList2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFinderShopWindow", "get new imgList size = " + ln2Var.getList(14).size() + ", old imgList size = " + ln2Var.getList(14).size(), null);
        if (arrayList.size() < 3) {
            int size = ln2Var.getList(14).size() - arrayList.size();
            LinkedList list2 = ln2Var.getList(14);
            kotlin.jvm.internal.o.f(list2, "getImgList(...)");
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list2) {
                if (!ln2Var.getList(14).contains((String) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            List<String> listSubList = arrayList3.subList(0, size);
            ArrayList arrayList4 = new ArrayList(ph5.d0.q(listSubList, 10));
            for (String str : listSubList) {
                kotlin.jvm.internal.o.d(str);
                arrayList4.add(new j9(str, false));
            }
            arrayList.addAll(arrayList4);
        }
        i9Var.b(chattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder, arrayList);
        return f0Var;
    }
}
