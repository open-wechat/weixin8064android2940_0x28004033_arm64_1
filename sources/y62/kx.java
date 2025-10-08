package y62;

import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.libpag.PAGFile;

/* loaded from: classes3.dex */
public final class kx extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f431145d;

    /* renamed from: e, reason: collision with root package name */
    public Object f431146e;

    /* renamed from: f, reason: collision with root package name */
    public Object f431147f;

    /* renamed from: g, reason: collision with root package name */
    public Object f431148g;

    /* renamed from: h, reason: collision with root package name */
    public Object f431149h;

    /* renamed from: i, reason: collision with root package name */
    public int f431150i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f431151m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ sx f431152n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx(kotlinx.coroutines.q qVar, sx sxVar, Continuation continuation) {
        super(2, continuation);
        this.f431151m = qVar;
        this.f431152n = sxVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new kx(this.f431151m, this.f431152n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((kx) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        us4.n nVar;
        MMPAGView mMPAGViewQ3;
        MMPAGView mMPAGView;
        sx sxVar;
        MMPAGView mMPAGView2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431150i;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            nVar = new us4.n(this.f431151m);
            sx sxVar2 = this.f431152n;
            if (sxVar2.f431739n.size() > 1) {
                mMPAGViewQ3 = sxVar2.Q3();
                if (mMPAGViewQ3 != null) {
                    if (mMPAGViewQ3.getUseRfx()) {
                        this.f431145d = nVar;
                        this.f431146e = mMPAGViewQ3;
                        this.f431147f = sxVar2;
                        this.f431148g = mMPAGViewQ3;
                        this.f431149h = mMPAGViewQ3;
                        this.f431150i = 1;
                        Object objO3 = sx.O3(sxVar2, 1, this);
                        if (objO3 == aVar) {
                            return aVar;
                        }
                        mMPAGView2 = mMPAGViewQ3;
                        sxVar = sxVar2;
                        obj = objO3;
                        mMPAGView2.setComposition((RfxPagFile) obj);
                    } else {
                        this.f431145d = nVar;
                        this.f431146e = mMPAGViewQ3;
                        this.f431147f = sxVar2;
                        this.f431148g = mMPAGViewQ3;
                        this.f431149h = mMPAGViewQ3;
                        this.f431150i = 2;
                        Object objN3 = sx.N3(sxVar2, 1, this);
                        if (objN3 == aVar) {
                            return aVar;
                        }
                        mMPAGView = mMPAGViewQ3;
                        sxVar = sxVar2;
                        obj = objN3;
                        mMPAGView.setComposition((PAGFile) obj);
                    }
                }
            } else {
                sx.P3(sxVar2);
                nVar.a(f0Var);
            }
            return f0Var;
        }
        if (i16 == 1) {
            mMPAGView2 = (MMPAGView) this.f431149h;
            mMPAGViewQ3 = (MMPAGView) this.f431148g;
            sxVar = (sx) this.f431147f;
            nVar = (us4.n) this.f431145d;
            ResultKt.throwOnFailure(obj);
            mMPAGView2.setComposition((RfxPagFile) obj);
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mMPAGView = (MMPAGView) this.f431149h;
            mMPAGViewQ3 = (MMPAGView) this.f431148g;
            sxVar = (sx) this.f431147f;
            nVar = (us4.n) this.f431145d;
            ResultKt.throwOnFailure(obj);
            mMPAGView.setComposition((PAGFile) obj);
        }
        mMPAGViewQ3.d();
        mMPAGViewQ3.setRepeatCount(1);
        mMPAGViewQ3.setProgress(0.0d);
        mMPAGViewQ3.g();
        mMPAGViewQ3.a(new jx(mMPAGViewQ3, sxVar, nVar));
        return f0Var;
    }
}
