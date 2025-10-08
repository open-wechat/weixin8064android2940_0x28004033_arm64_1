package qt2;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class x4 extends androidx.recyclerview.widget.z0 {

    /* renamed from: c */
    public int f340086c = -1;

    /* renamed from: d */
    public final /* synthetic */ b5 f340087d;

    public x4(b5 b5Var) {
        this.f340087d = b5Var;
    }

    @Override // androidx.recyclerview.widget.z0
    public void a(RecyclerView recyclerView, androidx.recyclerview.widget.h3 h3Var) throws Resources.NotFoundException {
        if (h3Var != null) {
            super.a(recyclerView, h3Var);
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f340087d.f339741e, R.anim.ch);
            animationLoadAnimation.setAnimationListener(new w4(this));
            ((z4) h3Var).f340121n.startAnimation(animationLoadAnimation);
        }
    }

    @Override // androidx.recyclerview.widget.z0
    public float b(androidx.recyclerview.widget.h3 h3Var) {
        return 0.295858f;
    }

    @Override // androidx.recyclerview.widget.z0
    public int c(RecyclerView recyclerView, androidx.recyclerview.widget.h3 h3Var) {
        return androidx.recyclerview.widget.z0.g(51, 0);
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean e() {
        return false;
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean f() {
        return true;
    }

    @Override // androidx.recyclerview.widget.z0
    public void h(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.h3 h3Var, float f16, float f17, int i16, boolean z16) {
        super.h(canvas, recyclerView, h3Var, f16 / 1.3f, f17 / 1.3f, i16, z16);
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean i(RecyclerView recyclerView, androidx.recyclerview.widget.h3 h3Var, androidx.recyclerview.widget.h3 h3Var2) {
        int adapterPosition = h3Var.getAdapterPosition();
        int adapterPosition2 = h3Var2.getAdapterPosition();
        b5 b5Var = this.f340087d;
        b5Var.notifyItemMoved(adapterPosition, adapterPosition2);
        a5 a5Var = b5Var.f339745i;
        if (a5Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUIChangelcai", "[onItemMove]fromPos:%s, toPos:%s, mPosition:%s", Integer.valueOf(adapterPosition), Integer.valueOf(adapterPosition2), ((s3) a5Var).f340028a.f130184p);
        }
        b5Var.f339750q = adapterPosition2;
        return false;
    }

    @Override // androidx.recyclerview.widget.z0
    public void k(androidx.recyclerview.widget.h3 h3Var, int i16) throws Resources.NotFoundException {
        if (h3Var != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f340087d.f339741e, R.anim.ci);
            animationLoadAnimation.setAnimationListener(new v4(this, i16, h3Var));
            ((z4) h3Var).f340121n.startAnimation(animationLoadAnimation);
        }
    }

    @Override // androidx.recyclerview.widget.z0
    public void l(androidx.recyclerview.widget.h3 h3Var, int i16) {
    }
}
