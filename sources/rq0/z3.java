package rq0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.mj_publisher.finder.widgets.MCReferenceLineView;
import com.tencent.mm.mj_publisher.finder.widgets.MovieComposingPlayerCoverView;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f348540d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f348540d = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z3(this.f348540d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z3 z3Var = (z3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c5 c5Var = this.f348540d;
        if (!(c5Var.o4().f282072a.getParent() != null)) {
            if (c5Var.s4().getWidth() > 0) {
                jq0.n nVarO4 = c5Var.o4();
                FrameLayout frameLayoutP4 = c5Var.p4();
                nVarO4.getClass();
                MCReferenceLineView mCReferenceLineView = nVarO4.f282072a;
                kotlin.jvm.internal.o.g(mCReferenceLineView, "<this>");
                ViewParent parent = mCReferenceLineView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(mCReferenceLineView);
                }
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                mCReferenceLineView.setId(View.generateViewId());
                frameLayoutP4.addView(mCReferenceLineView, layoutParams);
            } else {
                c5Var.s4().post(new y3(c5Var));
            }
            MovieComposingPlayerCoverView movieComposingPlayerCoverViewN4 = c5Var.n4();
            mo0.e handleBoxGesture = c5.U3(c5Var);
            movieComposingPlayerCoverViewN4.getClass();
            kotlin.jvm.internal.o.g(handleBoxGesture, "handleBoxGesture");
            ArrayList arrayList = movieComposingPlayerCoverViewN4.f65585d;
            if (!arrayList.contains(handleBoxGesture)) {
                arrayList.add(handleBoxGesture);
            }
            c5.U3(c5Var).a(c5Var.C3().S3());
            c5.U3(c5Var).a((ep0.h0) ((oh5.n) ((ep0.g0) c5Var.N3(ep0.g0.class)).I).getValue());
            c5.U3(c5Var).a((ep0.h0) ((oh5.n) ((to0.u) c5Var.N3(to0.u.class)).K).getValue());
        }
        return oh5.f0.f319900a;
    }
}
