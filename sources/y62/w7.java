package y62;

import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class w7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f432052d;

    /* renamed from: e, reason: collision with root package name */
    public int f432053e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b8 f432054f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(b8 b8Var, Continuation continuation) {
        super(2, continuation);
        this.f432054f = b8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w7(this.f432054f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432053e;
        b8 b8Var = this.f432054f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMPAGView mMPAGView = b8Var.f430282s;
            if (mMPAGView != null) {
                mMPAGView.setVisibility(0);
            }
            this.f432052d = b8Var;
            this.f432053e = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            MMPAGView mMPAGView2 = b8Var.f430282s;
            if (mMPAGView2 != null) {
                mMPAGView2.a(new v7(b8Var, c0Var, rVar));
            }
            com.tencent.mm.sdk.platformtools.m2.j(b8Var.f430276m, "start hot comment animation, playOnce!", null);
            MMPAGView mMPAGView3 = b8Var.f430282s;
            if (mMPAGView3 != null) {
                mMPAGView3.g();
            }
            if (rVar.i() == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j(b8Var.f430276m, "stop hot comment animation", null);
        MMPAGView mMPAGView4 = b8Var.f430282s;
        if (mMPAGView4 != null) {
            mMPAGView4.n();
        }
        MMPAGView mMPAGView5 = b8Var.f430282s;
        if (mMPAGView5 != null) {
            mMPAGView5.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
