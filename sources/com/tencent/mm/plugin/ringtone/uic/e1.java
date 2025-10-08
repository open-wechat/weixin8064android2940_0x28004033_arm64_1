package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f149058d;

    /* renamed from: e, reason: collision with root package name */
    public int f149059e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k1 f149060f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Continuation f149061g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(k1 k1Var, Continuation continuation, Continuation continuation2) {
        super(2, continuation2);
        this.f149060f = k1Var;
        this.f149061g = continuation;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e1(this.f149060f, this.f149061g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        cm3.i iVarF;
        Object objD;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f149059e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            iVarF = tl3.i0.f();
            this.f149058d = iVarF;
            this.f149059e = 1;
            objD = em3.h.f222118a.d(2, 1, 0, 0L, "", 0, 0, 0, "", this);
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cm3.i iVar = (cm3.i) this.f149058d;
            ResultKt.throwOnFailure(obj);
            iVarF = iVar;
            objD = obj;
        }
        boolean z16 = ((ch0.i) objD).f23794a;
        Continuation continuation = this.f149061g;
        if (z16) {
            tl3.i0.k("", null);
            boolean z17 = (iVarF.f25293r == null || iVarF.i().f298767b == null || !ua4.c.b(iVarF.i())) ? false : true;
            AppCompatActivity activity = this.f149060f.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((c3) d05.z.f207384a.a(activity).a(c3.class)).C3(iVarF, null, z17);
            String strS = nt0.w1.s();
            kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
            tl3.i0.m(strS, null, 0L, 4, null);
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
        return oh5.f0.f319900a;
    }
}
