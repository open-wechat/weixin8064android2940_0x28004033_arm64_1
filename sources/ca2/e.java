package ca2;

import android.content.Context;
import com.tencent.mm.view.MMPAGView;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes3.dex */
public final class e extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f21275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f21276e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f21277f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(j jVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.f21276e = jVar;
        this.f21277f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f21276e, this.f21277f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f21275d;
        j jVar = this.f21276e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMPAGView mMPAGView = jVar.f21301p;
            if (mMPAGView != null) {
                mMPAGView.setVisibility(8);
            }
            o0 o0Var = p1.f293216c;
            d dVar = new d(jVar, this.f21277f, null);
            this.f21275d = 1;
            if (kotlinx.coroutines.l.g(o0Var, dVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MMPAGView mMPAGView2 = jVar.f21301p;
        if (mMPAGView2 != null) {
            mMPAGView2.setVisibility(0);
        }
        MMPAGView mMPAGView3 = jVar.f21301p;
        if (mMPAGView3 != null) {
            mMPAGView3.g();
        }
        MMPAGView mMPAGView4 = jVar.f21301p;
        if (mMPAGView4 != null) {
            mMPAGView4.setScaleY(1.5f);
        }
        MMPAGView mMPAGView5 = jVar.f21301p;
        if (mMPAGView5 != null) {
            mMPAGView5.setScaleX(1.5f);
        }
        return f0.f319900a;
    }
}
