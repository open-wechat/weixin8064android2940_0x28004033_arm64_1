package p62;

import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f324626e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f324627f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(i0 i0Var, c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f324626e = i0Var;
        this.f324627f = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f324626e, this.f324627f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324625d;
        i0 i0Var = this.f324626e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (i0Var.f324820p == 1) {
                MMPAGView mMPAGViewZ = i0Var.z();
                if (mMPAGViewZ != null) {
                    hd2.t tVar = hd2.t.f260675a;
                    hd2.h hVar = hd2.h.f260644x;
                    this.f324625d = 1;
                    obj = tVar.d(hVar, mMPAGViewZ, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                }
            } else {
                MMPAGView mMPAGViewZ2 = i0Var.z();
                if (mMPAGViewZ2 != null) {
                    hd2.t tVar2 = hd2.t.f260675a;
                    hd2.h hVar2 = hd2.h.f260645y;
                    this.f324625d = 2;
                    obj = tVar2.d(hVar2, mMPAGViewZ2, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                }
            }
        } else if (i16 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MMPAGView mMPAGViewZ3 = i0Var.z();
        if (mMPAGViewZ3 != null) {
            mMPAGViewZ3.i(this.f324627f);
        }
        MMPAGView mMPAGViewZ4 = i0Var.z();
        if (mMPAGViewZ4 != null) {
            mMPAGViewZ4.setRepeatCount(0);
        }
        MMPAGView mMPAGViewZ5 = i0Var.z();
        if (mMPAGViewZ5 != null) {
            mMPAGViewZ5.g();
        }
        return oh5.f0.f319900a;
    }
}
