package d75;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f208668d;

    /* renamed from: e */
    public final /* synthetic */ int f208669e;

    /* renamed from: f */
    public final /* synthetic */ int f208670f;

    /* renamed from: g */
    public final /* synthetic */ i f208671g;

    /* renamed from: h */
    public final /* synthetic */ h3 f208672h;

    public e(View view, int i16, int i17, i iVar, h3 h3Var) {
        this.f208668d = view;
        this.f208669e = i16;
        this.f208670f = i17;
        this.f208671g = iVar;
        this.f208672h = h3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar;
        View view = this.f208668d;
        if (view != null) {
            int i16 = this.f208669e;
            int i17 = this.f208670f;
            h3 h3Var = this.f208672h;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            if (i16 != 0) {
                viewPropertyAnimatorAnimate.translationX(0.0f);
            }
            if (i17 != 0) {
                viewPropertyAnimatorAnimate.translationY(0.0f);
            }
            i iVar = this.f208671g;
            if (iVar.I(h3Var)) {
                View itemView = h3Var.itemView;
                o.f(itemView, "itemView");
                dVar = new d(h3Var, itemView, iVar);
            } else {
                dVar = null;
            }
            if (dVar != null) {
                viewPropertyAnimatorAnimate.setUpdateListener(dVar);
            }
            viewPropertyAnimatorAnimate.setDuration(iVar.f7811e).setInterpolator(iVar.f208683u).setListener(new c(iVar, h3Var, i16, view, i17, viewPropertyAnimatorAnimate)).start();
        }
    }
}
