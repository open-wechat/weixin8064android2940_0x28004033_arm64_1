package com.tencent.mm.plugin.mmsight.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f140585d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, Continuation continuation) {
        super(2, continuation);
        this.f140585d = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f140585d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        q qVar = this.f140585d;
        a aVar2 = qVar.f140606k;
        if (aVar2 == null) {
            return null;
        }
        float f16 = qVar.f140601f;
        d dVar = (d) aVar2;
        if (f16 <= 100.0f) {
            ImproveMMSightCircularProgressBar improveMMSightCircularProgressBar = dVar.f140509a;
            improveMMSightCircularProgressBar.f140339n = f16;
            improveMMSightCircularProgressBar.invalidate();
        }
        return oh5.f0.f319900a;
    }
}
