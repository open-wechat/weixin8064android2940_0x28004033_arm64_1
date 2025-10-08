package b92;

import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.libpag.PAGFile;
import s65.i2;
import s65.k2;

/* loaded from: classes3.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f13393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f13394e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o0 f13395f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(c1 c1Var, o0 o0Var, Continuation continuation) {
        super(2, continuation);
        this.f13394e = c1Var;
        this.f13395f = o0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f13394e, this.f13395f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f13393d;
        c1 c1Var = this.f13394e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f13393d = 1;
            obj = c1.f(c1Var, this.f13395f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (obj != null) {
            if (obj instanceof PAGFile) {
                k2 k2Var = k2.f352543a;
                MMPAGView mMPAGView = c1Var.f13237i;
                i2[] i2VarArr = i2.f352507d;
                MMPAGView mMPAGView2 = c1Var.f13237i;
                mMPAGView2.o(false);
                mMPAGView2.setComposition((PAGFile) obj);
            } else if (obj instanceof RfxPagFile) {
                k2 k2Var2 = k2.f352543a;
                MMPAGView mMPAGView3 = c1Var.f13237i;
                i2[] i2VarArr2 = i2.f352507d;
                MMPAGView mMPAGView4 = c1Var.f13237i;
                mMPAGView4.o(true);
                mMPAGView4.setComposition((RfxPagFile) obj);
            }
            c1Var.f13237i.setProgress(0.0d);
            MMPAGView mMPAGView5 = c1Var.f13237i;
            mMPAGView5.setRepeatCount(1);
            q0 q0Var = c1Var.C;
            mMPAGView5.i(q0Var);
            mMPAGView5.a(q0Var);
            mMPAGView5.g();
        }
        return oh5.f0.f319900a;
    }
}
