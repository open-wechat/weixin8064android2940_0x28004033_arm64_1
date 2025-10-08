package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class tj extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f113213d;

    /* renamed from: e, reason: collision with root package name */
    public Object f113214e;

    /* renamed from: f, reason: collision with root package name */
    public int f113215f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ uj f113216g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f113217h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f113218i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj(uj ujVar, boolean z16, String str, Continuation continuation) {
        super(2, continuation);
        this.f113216g = ujVar;
        this.f113217h = z16;
        this.f113218i = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new tj(this.f113216g, this.f113217h, this.f113218i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((tj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f113215f;
        uj ujVar = this.f113216g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ujVar.f113319b.t1();
            s65.k2 k2Var = s65.k2.f352543a;
            s65.i2[] i2VarArr = s65.i2.f352507d;
            MMPAGView mMPAGView = ujVar.f113318a;
            boolean z16 = this.f113217h;
            mMPAGView.o(z16);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayPagWidget", "playGiftAnimation launch timer by " + (mMPAGView.c() / 1000), null);
            this.f113213d = ujVar;
            String str = this.f113218i;
            this.f113214e = str;
            this.f113215f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            mMPAGView.a(new sj(new kotlin.jvm.internal.c0(), ujVar, rVar));
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayPagWidget", "start random gift animation, playOnce! useRfx:" + z16, null);
            yi.j jVarC = pe2.d.f326752a.c();
            if (str == null) {
                str = "";
            }
            yi.j.a(jVarC, str, ujVar.f113318a, null, 4, null);
            if (rVar.i() == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ujVar.f113318a.setVisibility(8);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayPagWidget", "start random gift animation, playOnce end!", null);
        return oh5.f0.f319900a;
    }
}
