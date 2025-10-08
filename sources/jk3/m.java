package jk3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class m extends c2 {

    /* renamed from: d */
    public final ArrayList f280660d;

    /* renamed from: e */
    public int f280661e;

    /* renamed from: f */
    public View f280662f;

    /* renamed from: g */
    public boolean f280663g;

    /* renamed from: h */
    public o f280664h;

    /* renamed from: i */
    public final HashMap f280665i;

    public m(ArrayList resourceList) {
        kotlin.jvm.internal.o.g(resourceList, "resourceList");
        this.f280660d = resourceList;
        this.f280661e = -1;
        this.f280663g = true;
        this.f280665i = new HashMap();
    }

    public static final void v(m mVar, View view, float f16) {
        mVar.getClass();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", f16);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", f16);
        view.setPivotX(view.getWidth() / 2.0f);
        view.setPivotY(view.getHeight() / 2.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(100L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f280660d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        k holder = (k) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean z16 = this.f280663g;
        View view = holder.f280656d;
        if (z16 && i16 == this.f280661e) {
            this.f280663g = false;
            view.setScaleX(1.4f);
            view.setScaleY(1.4f);
            this.f280662f = view;
        }
        HashMap map = this.f280665i;
        Integer numValueOf = Integer.valueOf(i16);
        kotlin.jvm.internal.o.f(view, "<get-outerFl>(...)");
        map.put(numValueOf, view);
        View view2 = holder.f280657e;
        GradientDrawable gradientDrawable = (GradientDrawable) (view2 != null ? view2.getBackground() : null);
        if (gradientDrawable != null) {
            gradientDrawable.setShape(1);
        }
        if (gradientDrawable != null) {
            gradientDrawable.setColor(((n) this.f280660d.get(i16)).f280666a);
        }
        view.setOnClickListener(new l(this, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dco, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new k(viewInflate);
    }

    public final void w(int i16) {
        if (this.f280661e != i16) {
            View view = this.f280662f;
            if (view != null) {
                view.setScaleX(1.0f);
            }
            View view2 = this.f280662f;
            if (view2 != null) {
                view2.setScaleY(1.0f);
            }
        }
        this.f280661e = i16;
        View view3 = (View) this.f280665i.get(Integer.valueOf(i16));
        this.f280662f = view3;
        if (view3 != null) {
            view3.setScaleX(1.4f);
        }
        View view4 = this.f280662f;
        if (view4 == null) {
            return;
        }
        view4.setScaleY(1.4f);
    }
}
