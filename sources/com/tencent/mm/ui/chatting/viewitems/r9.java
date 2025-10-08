package com.tencent.mm.ui.chatting.viewitems;

import gf5.r40;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ln2;

/* loaded from: classes.dex */
public final class r9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f192259d;

    /* renamed from: e */
    public /* synthetic */ Object f192260e;

    /* renamed from: f */
    public final /* synthetic */ ln2 f192261f;

    /* renamed from: g */
    public final /* synthetic */ y9 f192262g;

    /* renamed from: h */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192263h;

    /* renamed from: i */
    public final /* synthetic */ nx4.c f192264i;

    /* renamed from: m */
    public final /* synthetic */ ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder f192265m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9(ln2 ln2Var, y9 y9Var, com.tencent.mm.storage.i8 i8Var, nx4.c cVar, ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder, Continuation continuation) {
        super(2, continuation);
        this.f192261f = ln2Var;
        this.f192262g = y9Var;
        this.f192263h = i8Var;
        this.f192264i = cVar;
        this.f192265m = chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r9 r9Var = new r9(this.f192261f, this.f192262g, this.f192263h, this.f192264i, this.f192265m, continuation);
        r9Var.f192260e = obj;
        return r9Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f192259d;
        y9 y9Var = this.f192262g;
        ln2 ln2Var = this.f192261f;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0Var = (kotlinx.coroutines.x0) this.f192260e;
            String string = ln2Var.getString(0);
            if (string == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgFinderShopWindowNew", "refreshShopCardInfo, finderUsername is null!", null);
                return f0Var;
            }
            String strH1 = this.f192264i.s().h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            this.f192260e = x0Var;
            this.f192259d = 1;
            obj = y9.a(y9Var, string, this.f192263h, strH1, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (kotlinx.coroutines.x0) this.f192260e;
            ResultKt.throwOnFailure(obj);
        }
        r40 r40Var = (r40) obj;
        if (r40Var == null || !kotlinx.coroutines.y0.h(x0Var)) {
            return f0Var;
        }
        ((com.tencent.mm.feature.finder.live.z5) ((s00.a1) bv4.n0.c(s00.a1.class))).Ia(ln2Var, r40Var);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        q9 q9Var = new q9(y9Var, this.f192265m, ln2Var, null);
        this.f192260e = null;
        this.f192259d = 2;
        return kotlinx.coroutines.l.g(f3Var, q9Var, this) == aVar ? aVar : f0Var;
    }
}
