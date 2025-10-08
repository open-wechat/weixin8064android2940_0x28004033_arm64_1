package rq0;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.mj_publisher.finder.widgets.MCReferenceLineView;
import com.tencent.mm.mj_publisher.finder.widgets.MovieComposingPlayerCoverView;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f347897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f347897d = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e4(this.f347897d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e4 e4Var = (e4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c5 c5Var = this.f347897d;
        MCReferenceLineView mCReferenceLineView = c5Var.o4().f282072a;
        kotlin.jvm.internal.o.g(mCReferenceLineView, "<this>");
        ViewParent parent = mCReferenceLineView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(mCReferenceLineView);
        }
        MovieComposingPlayerCoverView movieComposingPlayerCoverViewN4 = c5Var.n4();
        mo0.e handleBoxGesture = c5.U3(c5Var);
        movieComposingPlayerCoverViewN4.getClass();
        kotlin.jvm.internal.o.g(handleBoxGesture, "handleBoxGesture");
        ArrayList arrayList = movieComposingPlayerCoverViewN4.f65585d;
        if (arrayList.contains(handleBoxGesture)) {
            arrayList.remove(handleBoxGesture);
        }
        c5.U3(c5Var).f306036f.clear();
        return oh5.f0.f319900a;
    }
}
