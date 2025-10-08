package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f191766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f191767e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f191768f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f191769g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f191770h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(LinearLayout linearLayout, Context context, float f16, List list, Continuation continuation) {
        super(2, continuation);
        this.f191767e = linearLayout;
        this.f191768f = context;
        this.f191769g = f16;
        this.f191770h = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m8(this.f191767e, this.f191768f, this.f191769g, this.f191770h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f191766d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            LinearLayout linearLayout = this.f191767e;
            linearLayout.setVisibility(0);
            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
            float f16 = w8.f192945b;
            float f17 = this.f191769g;
            vb5.u uVar = new vb5.u((int) (f16 * f17), (int) (w8.f192946c * f17), w8.f192947d);
            ((com.tencent.mm.feature.finder.live.v4) x0Var).getClass();
            Context context = this.f191768f;
            kotlin.jvm.internal.o.g(context, "context");
            zk2.h2 h2Var = new zk2.h2(context, uVar);
            h2Var.b("MicroMsg.ChattingItemAppMsgFinderProduct", linearLayout);
            int iA = is4.a.a(context, 175.0f);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFinderProduct", "parse showbox " + this.f191770h + " with space " + iA, null);
            List list = this.f191770h;
            LinearLayout linearLayout2 = this.f191767e;
            this.f191766d = 1;
            if (vb5.v.a(h2Var, "MicroMsg.ChattingItemAppMsgFinderProduct", list, false, linearLayout2, iA, null, this, 32, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
