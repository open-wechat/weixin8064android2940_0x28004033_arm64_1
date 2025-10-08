package com.tencent.mm.ui.chatting.viewitems;

import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ln2;

/* loaded from: classes.dex */
public final class q9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y9 f192152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder f192153e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ln2 f192154f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9(y9 y9Var, ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder, ln2 ln2Var, Continuation continuation) {
        super(2, continuation);
        this.f192152d = y9Var;
        this.f192153e = chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder;
        this.f192154f = ln2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q9(this.f192152d, this.f192153e, this.f192154f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q9 q9Var = (q9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q9Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Integer numG;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        y9 y9Var = this.f192152d;
        y9Var.getClass();
        ln2 ln2Var = this.f192154f;
        String string = ln2Var.getString(18);
        boolean z16 = false;
        if (string != null && (numG = wk5.h0.g(string)) != null) {
            if (numG.intValue() == 1) {
                z16 = true;
            }
        }
        ChattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder = this.f192153e;
        if (z16) {
            String string2 = com.tencent.mm.ui.oj.C() ? ln2Var.getString(23) : ln2Var.getString(19);
            ImageView platformIv = chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder.getPlatformIv();
            if (platformIv != null && platformIv.getVisibility() == 0) {
                oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
                v52.d5 d5Var = (v52.d5) bv4.n0.c(v52.d5.class);
                if (string2 == null) {
                    string2 = "";
                }
                ((gj0.b) m1Var.a(((dz0.p7) d5Var).aa(string2, f40.f119622f))).c(platformIv);
            }
        }
        y9Var.k(ln2Var, chattingItemAppMsgFinderShopWindowNew$AppMsgFinderShopWindowHolder);
        return oh5.f0.f319900a;
    }
}
