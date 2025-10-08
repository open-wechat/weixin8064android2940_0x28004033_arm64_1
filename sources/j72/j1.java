package j72;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;
import wq4.hb4;

/* loaded from: classes3.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f278231d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o1 f278232e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hb4 f278233f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f278234g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(m82.h hVar, Continuation continuation, o1 o1Var, hb4 hb4Var, kotlin.jvm.internal.c0 c0Var) {
        super(2, continuation);
        this.f278231d = hVar;
        this.f278232e = o1Var;
        this.f278233f = hb4Var;
        this.f278234g = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j1(this.f278231d, continuation, this.f278232e, this.f278233f, this.f278234g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j1 j1Var = (j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        o1 o1Var = this.f278232e;
        m2.j(o1Var.f278290c, "reserveLottery success, modify data", null);
        hb4 hb4Var = this.f278233f;
        if (hb4Var != null) {
            hb4Var.f400712i = 1;
        }
        u7.f(o1Var.f278288a.getContext(), o1Var.f278288a.getContext().getString(R.string.dri), l1.f278255a);
        this.f278234g.f292771d = true;
        return oh5.f0.f319900a;
    }
}
