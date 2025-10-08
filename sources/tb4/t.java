package tb4;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class t extends androidx.recyclerview.widget.z0 {

    /* renamed from: c, reason: collision with root package name */
    public final uw4.d f363315c;

    /* renamed from: d, reason: collision with root package name */
    public int f363316d;

    /* renamed from: e, reason: collision with root package name */
    public int f363317e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f363318f;

    public t(x xVar, uw4.d adapter) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        this.f363318f = xVar;
        this.f363315c = adapter;
        this.f363316d = -1;
        this.f363317e = -1;
    }

    @Override // androidx.recyclerview.widget.z0
    public void a(RecyclerView recyclerView, androidx.recyclerview.widget.h3 viewHolder) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        super.a(recyclerView, viewHolder);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(recyclerView.getContext(), R.anim.f34684cv);
        animationLoadAnimation.setAnimationListener(new r(viewHolder, this, this.f363318f));
        viewHolder.itemView.startAnimation(animationLoadAnimation);
    }

    @Override // androidx.recyclerview.widget.z0
    public float b(androidx.recyclerview.widget.h3 viewHolder) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        return 0.295858f;
    }

    @Override // androidx.recyclerview.widget.z0
    public int c(RecyclerView recyclerView, androidx.recyclerview.widget.h3 viewHolder) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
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
    public void h(Canvas c16, RecyclerView recyclerView, androidx.recyclerview.widget.h3 viewHolder, float f16, float f17, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        super.h(c16, recyclerView, viewHolder, f16 / 1.3f, f17 / 1.3f, i16, z16);
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean i(RecyclerView recyclerView, androidx.recyclerview.widget.h3 viewHolder, androidx.recyclerview.widget.h3 target) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        kotlin.jvm.internal.o.g(target, "target");
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = target.getAdapterPosition();
        st2.a0.r(this.f363318f.f363345g, adapterPosition, adapterPosition2);
        this.f363315c.notifyItemMoved(adapterPosition, adapterPosition2);
        this.f363317e = adapterPosition2;
        return true;
    }

    @Override // androidx.recyclerview.widget.z0
    public void k(androidx.recyclerview.widget.h3 h3Var, int i16) throws Resources.NotFoundException {
        if (h3Var != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(h3Var.itemView.getContext(), R.anim.f34685cw);
            animationLoadAnimation.setAnimationListener(new s(h3Var, i16, this));
            h3Var.itemView.startAnimation(animationLoadAnimation);
        }
    }

    @Override // androidx.recyclerview.widget.z0
    public void l(androidx.recyclerview.widget.h3 viewHolder, int i16) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
    }
}
