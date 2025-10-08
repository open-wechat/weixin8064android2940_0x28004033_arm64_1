package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.ViewGroup;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class yg extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f125372d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f125373e;

    /* renamed from: f */
    public final /* synthetic */ Context f125374f;

    /* renamed from: g */
    public final /* synthetic */ float f125375g;

    /* renamed from: h */
    public final /* synthetic */ List f125376h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg(ViewGroup viewGroup, Context context, float f16, List list, Continuation continuation) {
        super(2, continuation);
        this.f125373e = viewGroup;
        this.f125374f = context;
        this.f125375g = f16;
        this.f125376h = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new yg(this.f125373e, this.f125374f, this.f125375g, this.f125376h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((yg) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f125372d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ViewGroup viewGroup = this.f125373e;
            viewGroup.setVisibility(0);
            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
            float f16 = ah.f123809d;
            float f17 = this.f125375g;
            vb5.u uVar = new vb5.u((int) (f16 * f17), (int) (ah.f123807b * f17), (int) (ah.f123808c * f17));
            ((com.tencent.mm.feature.finder.live.v4) x0Var).getClass();
            Context context = this.f125374f;
            kotlin.jvm.internal.o.g(context, "context");
            zk2.h2 h2Var = new zk2.h2(context, uVar);
            h2Var.b("FinderQuickShareProductDialog", viewGroup);
            int iA = is4.a.a(context, 162.0f);
            com.tencent.mm.sdk.platformtools.m2.j("FinderQuickShareProductDialog", "parse showbox " + this.f125376h + " with space " + iA, null);
            List list = this.f125376h;
            ViewGroup viewGroup2 = this.f125373e;
            this.f125372d = 1;
            if (vb5.v.a(h2Var, "FinderQuickShareProductDialog", list, false, viewGroup2, iA, null, this, 32, null) == aVar) {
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
