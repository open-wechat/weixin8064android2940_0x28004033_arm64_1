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
public final class x9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f193021d;

    /* renamed from: e */
    public /* synthetic */ Object f193022e;

    /* renamed from: f */
    public final /* synthetic */ ln2 f193023f;

    /* renamed from: g */
    public final /* synthetic */ y9 f193024g;

    /* renamed from: h */
    public final /* synthetic */ com.tencent.mm.storage.i8 f193025h;

    /* renamed from: i */
    public final /* synthetic */ nx4.c f193026i;

    /* renamed from: m */
    public final /* synthetic */ ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder f193027m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9(ln2 ln2Var, y9 y9Var, com.tencent.mm.storage.i8 i8Var, nx4.c cVar, ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder, Continuation continuation) {
        super(2, continuation);
        this.f193023f = ln2Var;
        this.f193024g = y9Var;
        this.f193025h = i8Var;
        this.f193026i = cVar;
        this.f193027m = chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        x9 x9Var = new x9(this.f193023f, this.f193024g, this.f193025h, this.f193026i, this.f193027m, continuation);
        x9Var.f193022e = obj;
        return x9Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        kotlinx.coroutines.x0 x0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f193021d;
        y9 y9Var = this.f193024g;
        oh5.f0 f0Var = oh5.f0.f319900a;
        ln2 ln2Var = this.f193023f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var2 = (kotlinx.coroutines.x0) this.f193022e;
            String string = ln2Var.getString(0);
            if (string == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgFinderShopWindowNew", "refreshWindowInfo, finderUsername is null!", null);
                return f0Var;
            }
            String strH1 = this.f193026i.s().h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            this.f193022e = x0Var2;
            this.f193021d = 1;
            objA = y9.a(y9Var, string, this.f193025h, strH1, this);
            if (objA == aVar) {
                return aVar;
            }
            x0Var = x0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (kotlinx.coroutines.x0) this.f193022e;
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        r40 r40Var = (r40) objA;
        if (r40Var == null || !kotlinx.coroutines.y0.h(x0Var)) {
            return f0Var;
        }
        ((com.tencent.mm.feature.finder.live.z5) ((s00.a1) bv4.n0.c(s00.a1.class))).Ia(ln2Var, r40Var);
        ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder = this.f193027m;
        y9Var.h(chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder, ln2Var);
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
                arrayList2.add(new z9((String) it.next(), false, 2, null));
            }
            arrayList.addAll(arrayList2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFinderShopWindowNew", "get new imgList size = " + ln2Var.getList(14).size() + ", old imgList size = " + ln2Var.getList(14).size(), null);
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
                arrayList4.add(new z9(str, false));
            }
            arrayList.addAll(arrayList4);
        }
        y9Var.b(chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder, arrayList);
        return f0Var;
    }
}
