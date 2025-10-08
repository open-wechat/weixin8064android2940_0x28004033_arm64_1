package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.widget.ImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f191169d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f191170e;

    /* renamed from: f */
    public final /* synthetic */ long f191171f;

    /* renamed from: g */
    public final /* synthetic */ pp2.c f191172g;

    /* renamed from: h */
    public final /* synthetic */ ImageView f191173h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(nx4.c cVar, long j16, pp2.c cVar2, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f191170e = cVar;
        this.f191171f = j16;
        this.f191172g = cVar2;
        this.f191173h = imageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f191170e, this.f191171f, this.f191172g, this.f191173h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f191169d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
            Activity activityG = this.f191170e.g();
            kotlin.jvm.internal.o.f(activityG, "getContext(...)");
            long j16 = this.f191171f;
            String string = this.f191172g.f329411b.getString(12);
            if (string == null) {
                string = "";
            }
            ImageView imageView = this.f191173h;
            this.f191169d = 1;
            if (((com.tencent.mm.feature.finder.live.v4) x0Var).Db(activityG, j16, string, imageView, 2, this) == aVar) {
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
