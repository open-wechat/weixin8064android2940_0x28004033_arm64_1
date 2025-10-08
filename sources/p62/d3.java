package p62;

import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324690d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j3 f324691e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e3 f324692f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(j3 j3Var, e3 e3Var, Continuation continuation) {
        super(2, continuation);
        this.f324691e = j3Var;
        this.f324692f = e3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d3(this.f324691e, this.f324692f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324690d;
        j3 j3Var = this.f324691e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (j3Var.f324856p == 1) {
                MMPAGView mMPAGView = j3Var.f324853m;
                if (mMPAGView != null) {
                    hd2.t tVar = hd2.t.f260675a;
                    hd2.h hVar = hd2.h.f260644x;
                    this.f324690d = 1;
                    obj = tVar.d(hVar, mMPAGView, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                }
            } else {
                MMPAGView mMPAGView2 = j3Var.f324853m;
                if (mMPAGView2 != null) {
                    hd2.t tVar2 = hd2.t.f260675a;
                    hd2.h hVar2 = hd2.h.f260645y;
                    this.f324690d = 2;
                    obj = tVar2.d(hVar2, mMPAGView2, this);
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
        MMPAGView mMPAGView3 = j3Var.f324853m;
        if (mMPAGView3 != null) {
            mMPAGView3.i(this.f324692f);
        }
        MMPAGView mMPAGView4 = j3Var.f324853m;
        if (mMPAGView4 != null) {
            mMPAGView4.setRepeatCount(0);
        }
        MMPAGView mMPAGView5 = j3Var.f324853m;
        if (mMPAGView5 != null) {
            mMPAGView5.g();
        }
        return oh5.f0.f319900a;
    }
}
