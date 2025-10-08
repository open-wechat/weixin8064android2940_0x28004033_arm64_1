package com.tencent.mm.plugin.finder.live.plugin;

import android.widget.ImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class qt extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f108013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bu f108014e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt(bu buVar, Continuation continuation) {
        super(2, continuation);
        this.f108014e = buVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qt(this.f108014e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((qt) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108013d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            md2.k4 k4Var = md2.k4.f304092a;
            bu buVar = this.f108014e;
            if (k4Var.W1(buVar.S0()) && ((zd2.v0) buVar.P0(zd2.v0.class)).f444217s3) {
                hd2.t tVar = hd2.t.f260675a;
                hd2.h hVar = hd2.h.f260639s;
                ImageView imageView = buVar.E;
                this.f108013d = 1;
                if (tVar.c(hVar, imageView, this) == aVar) {
                    return aVar;
                }
            } else {
                hd2.t tVar2 = hd2.t.f260675a;
                hd2.h hVar2 = hd2.h.f260640t;
                ImageView imageView2 = buVar.E;
                this.f108013d = 2;
                if (tVar2.c(hVar2, imageView2, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1 && i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
