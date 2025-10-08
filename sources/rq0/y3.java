package rq0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.mj_publisher.finder.widgets.MCReferenceLineView;

/* loaded from: classes6.dex */
public final class y3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f348508d;

    public y3(c5 c5Var) {
        this.f348508d = c5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c5 c5Var = this.f348508d;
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
    }
}
