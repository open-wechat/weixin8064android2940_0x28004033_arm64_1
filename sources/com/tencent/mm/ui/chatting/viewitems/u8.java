package com.tencent.mm.ui.chatting.viewitems;

import kotlin.coroutines.Continuation;
import wq4.vi2;

/* loaded from: classes9.dex */
public final class u8 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f192776d;

    /* renamed from: e */
    public /* synthetic */ Object f192777e;

    /* renamed from: f */
    public final /* synthetic */ vi2 f192778f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192779g;

    /* renamed from: h */
    public final /* synthetic */ nx4.c f192780h;

    /* renamed from: i */
    public final /* synthetic */ v8 f192781i;

    /* renamed from: m */
    public final /* synthetic */ ChattingItemAppMsgFinderProduct$AppMsgFinderProductHolder f192782m;

    /* renamed from: n */
    public final /* synthetic */ float f192783n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(vi2 vi2Var, com.tencent.mm.storage.i8 i8Var, nx4.c cVar, v8 v8Var, ChattingItemAppMsgFinderProduct$AppMsgFinderProductHolder chattingItemAppMsgFinderProduct$AppMsgFinderProductHolder, float f16, Continuation continuation) {
        super(2, continuation);
        this.f192778f = vi2Var;
        this.f192779g = i8Var;
        this.f192780h = cVar;
        this.f192781i = v8Var;
        this.f192782m = chattingItemAppMsgFinderProduct$AppMsgFinderProductHolder;
        this.f192783n = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u8 u8Var = new u8(this.f192778f, this.f192779g, this.f192780h, this.f192781i, this.f192782m, this.f192783n, continuation);
        u8Var.f192777e = obj;
        return u8Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:262:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x012f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 1120
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.u8.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
