package rt2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;
import qt2.s2;
import tw4.e7;
import y45.j3;
import y45.k3;

/* loaded from: classes4.dex */
public final class k1 implements k3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f349476a;

    public k1(l1 l1Var) {
        this.f349476a = l1Var;
    }

    @Override // y45.k3
    public void a() {
    }

    @Override // y45.k3
    public void onDoubleTap(float f16, float f17) {
        Object tag;
        l1 l1Var = this.f349476a;
        AppCompatActivity activity = l1Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.gallery.ui.ImagePreviewUI");
        s2 s2Var = ((ImagePreviewUI) activity).f130176f;
        View viewE = s2Var.e(s2Var.f340022u);
        TouchMediaPreviewLayout touchMediaPreviewLayout = l1Var.f349480d;
        if (viewE != null && (tag = viewE.getTag(R.id.t7m)) != null) {
            if (((Integer) tag).intValue() == 6) {
                if (!touchMediaPreviewLayout.getAddTouchView()) {
                    e7 e7VarA = j3.f429866a.a(viewE);
                    if (e7VarA != null) {
                        e7VarA.setInterceptDetach(true);
                        touchMediaPreviewLayout.setEnable(true);
                    }
                    l1.I3(l1Var, viewE);
                }
                touchMediaPreviewLayout.e(f16, f17);
                return;
            }
        }
        touchMediaPreviewLayout.setEnable(false);
    }
}
