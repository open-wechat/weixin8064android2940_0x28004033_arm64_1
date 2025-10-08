package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m60 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107409d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y60 f107410e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f107411f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m60(y60 y60Var, MotionEvent motionEvent, Continuation continuation) {
        super(2, continuation);
        this.f107410e = y60Var;
        this.f107411f = motionEvent;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m60(this.f107410e, this.f107411f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m60) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107409d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout();
            this.f107409d = 1;
            if (kotlinx.coroutines.j1.b(doubleTapTimeout, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        y60.z1(this.f107410e, null, this.f107411f, 1, null);
        return oh5.f0.f319900a;
    }
}
