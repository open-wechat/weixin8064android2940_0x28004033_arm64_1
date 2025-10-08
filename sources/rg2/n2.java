package rg2;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import wq4.r22;
import wq4.t22;

/* loaded from: classes2.dex */
public final class n2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f345759d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m82.h f345760e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t2 f345761f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f345762g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f345763h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(m82.h hVar, Continuation continuation, t2 t2Var, ArrayList arrayList, ArrayList arrayList2) {
        super(2, continuation);
        this.f345760e = hVar;
        this.f345761f = t2Var;
        this.f345762g = arrayList;
        this.f345763h = arrayList2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n2(this.f345760e, continuation, this.f345761f, this.f345762g, this.f345763h);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f345759d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t22 t22Var = (t22) ((m82.i) this.f345760e).f303345b;
            t2 t2Var = this.f345761f;
            com.tencent.mm.sdk.platformtools.m2.e(t2Var.f345818d, "requestCgi success " + ((r22) t22Var.getCustom(5)), null);
            t2Var.N3((r22) t22Var.getCustom(5));
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            p2 p2Var = new p2(this.f345761f, this.f345762g, this.f345763h, t22Var, null);
            this.f345759d = 1;
            if (kotlinx.coroutines.l.g(f3Var, p2Var, this) == aVar) {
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
