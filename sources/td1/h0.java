package td1;

import android.animation.Animator;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView;
import com.tencent.mm.plugin.appbrand.widget.desktop.DragRecyclerView;

/* loaded from: classes9.dex */
public class h0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DragFeatureView f363648d;

    public h0(DragFeatureView dragFeatureView) {
        this.f363648d = dragFeatureView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        float f16 = DragFeatureView.F;
        DragFeatureView dragFeatureView = this.f363648d;
        dragFeatureView.i();
        dragFeatureView.requestLayout();
        dragFeatureView.post(new Runnable() { // from class: td1.h0$$a
            @Override // java.lang.Runnable
            public final void run() {
                DragFeatureView dragFeatureView2 = this.f363649d.f363648d;
                dragFeatureView2.f85866u.a();
                dragFeatureView2.f85867v.a();
            }
        });
        if (dragFeatureView.A) {
            RecyclerView recyclerView = dragFeatureView.f85855g;
            if (recyclerView instanceof DragRecyclerView) {
                ((DragRecyclerView) recyclerView).setLongPress(false);
                dragFeatureView.A = false;
                dragFeatureView.f85870y = false;
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
