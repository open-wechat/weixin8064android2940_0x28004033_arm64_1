package rt2;

import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;
import qt2.s2;
import tw4.e7;
import y45.j3;
import y45.m3;

/* loaded from: classes4.dex */
public final class j1 implements m3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f349474d;

    public j1(l1 l1Var) {
        this.f349474d = l1Var;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        kotlin.jvm.internal.o.g(scaleGestureDetector, "scaleGestureDetector");
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        Object tag;
        kotlin.jvm.internal.o.g(scaleGestureDetector, "scaleGestureDetector");
        l1 l1Var = this.f349474d;
        AppCompatActivity activity = l1Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.gallery.ui.ImagePreviewUI");
        s2 s2Var = ((ImagePreviewUI) activity).f130176f;
        View viewE = s2Var.e(s2Var.f340022u);
        TouchMediaPreviewLayout touchMediaPreviewLayout = l1Var.f349480d;
        if (viewE != null && (tag = viewE.getTag(R.id.t7m)) != null) {
            if (((Integer) tag).intValue() == 6) {
                e7 e7VarA = j3.f429866a.a(viewE);
                if (e7VarA != null) {
                    e7VarA.setInterceptDetach(true);
                    touchMediaPreviewLayout.setEnable(true);
                }
                l1.I3(l1Var, viewE);
                return true;
            }
        }
        touchMediaPreviewLayout.setEnable(false);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        kotlin.jvm.internal.o.g(scaleGestureDetector, "scaleGestureDetector");
    }
}
