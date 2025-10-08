package com.tencent.mm.ui.chatting.viewitems;

import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import gf5.r40;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ln2;

/* loaded from: classes.dex */
public final class g9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f191075d;

    /* renamed from: e */
    public /* synthetic */ Object f191076e;

    /* renamed from: f */
    public final /* synthetic */ ln2 f191077f;

    /* renamed from: g */
    public final /* synthetic */ i9 f191078g;

    /* renamed from: h */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191079h;

    /* renamed from: i */
    public final /* synthetic */ nx4.c f191080i;

    /* renamed from: m */
    public final /* synthetic */ ChattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder f191081m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9(ln2 ln2Var, i9 i9Var, com.tencent.mm.storage.i8 i8Var, nx4.c cVar, ChattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder chattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder, Continuation continuation) {
        super(2, continuation);
        this.f191077f = ln2Var;
        this.f191078g = i9Var;
        this.f191079h = i8Var;
        this.f191080i = cVar;
        this.f191081m = chattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g9 g9Var = new g9(this.f191077f, this.f191078g, this.f191079h, this.f191080i, this.f191081m, continuation);
        g9Var.f191076e = obj;
        return g9Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        Integer numG;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f191075d;
        i9 i9Var = this.f191078g;
        boolean z16 = false;
        ln2 ln2Var = this.f191077f;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var2 = (kotlinx.coroutines.x0) this.f191076e;
            String string = ln2Var.getString(0);
            if (string == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgFinderShopWindow", "refreshWindowInfo, finderUsername is null!", null);
                return f0Var;
            }
            String strH1 = this.f191080i.s().h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            this.f191076e = x0Var2;
            this.f191075d = 1;
            Object objA = i9.a(i9Var, string, this.f191079h, strH1, this);
            if (objA == aVar) {
                return aVar;
            }
            x0Var = x0Var2;
            obj = objA;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (kotlinx.coroutines.x0) this.f191076e;
            ResultKt.throwOnFailure(obj);
        }
        r40 r40Var = (r40) obj;
        if (r40Var == null || !kotlinx.coroutines.y0.h(x0Var)) {
            return f0Var;
        }
        ((com.tencent.mm.feature.finder.live.z5) ((s00.a1) bv4.n0.c(s00.a1.class))).Ia(ln2Var, r40Var);
        i9Var.getClass();
        String string2 = ln2Var.getString(18);
        if (string2 != null && (numG = wk5.h0.g(string2)) != null) {
            if (numG.intValue() == 1) {
                z16 = true;
            }
        }
        if (z16) {
            String string3 = com.tencent.mm.ui.oj.C() ? ln2Var.getString(23) : ln2Var.getString(19);
            ImageView platformIv = this.f191081m.getPlatformIv();
            if (platformIv != null && platformIv.getVisibility() == 0) {
                oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
                v52.d5 d5Var = (v52.d5) bv4.n0.c(v52.d5.class);
                if (string3 == null) {
                    string3 = "";
                }
                ((gj0.b) m1Var.a(((dz0.p7) d5Var).aa(string3, f40.f119622f))).c(platformIv);
            }
        }
        return f0Var;
    }
}
