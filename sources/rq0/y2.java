package rq0;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f348507e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f348507e = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y2(this.f348507e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348506d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f348507e.f347832w != p1.f348239m) {
                c5 c5Var = this.f348507e;
                String strB = js4.m.b(c5Var.getContext(), R.string.lli);
                this.f348506d = 1;
                if (c5Var.L4(strB, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                if (i16 != 3) {
                    if (i16 == 4) {
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                c5.d4(this.f348507e);
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        switch (this.f348507e.f347832w.ordinal()) {
            case 0:
                c5 c5Var2 = this.f348507e;
                c5Var2.getClass();
                c5Var2.J4(p1.f348234e);
                c5Var2.f347835y = kotlinx.coroutines.l.d(c5Var2.getLifecycleScope(), null, null, new t1(c5Var2, null), 3, null);
                return f0Var;
            case 1:
                return f0Var;
            case 2:
                c5.d4(this.f348507e);
                return f0Var;
            case 3:
            case 5:
            case 7:
                kotlinx.coroutines.q2 q2Var = this.f348507e.f347835y;
                if (q2Var != null) {
                    c5 c5Var3 = this.f348507e;
                    this.f348506d = 3;
                    if (c5.W3(c5Var3, q2Var, "initializeTimelineAndStartupPlayback", this) == aVar) {
                        return aVar;
                    }
                }
                c5.d4(this.f348507e);
                return f0Var;
            case 4:
                c5 c5Var4 = this.f348507e;
                this.f348506d = 2;
                return c5Var4.h4(this) == aVar ? aVar : f0Var;
            case 6:
                return f0Var;
            case 8:
                com.tencent.mm.sdk.platformtools.m2.j("MovieComp.MainComposingUIC", "initializeTimelineAndStartupPlayback >> but state is " + this.f348507e.f347832w, null);
                c5 c5Var5 = this.f348507e;
                this.f348506d = 4;
                return c5Var5.h4(this) == aVar ? aVar : f0Var;
            default:
                return f0Var;
        }
    }
}
