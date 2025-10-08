package qi3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import di5.p;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f337463d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f337464e;

    /* renamed from: f, reason: collision with root package name */
    public int f337465f;

    /* renamed from: g, reason: collision with root package name */
    public View f337466g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f337467h;

    /* renamed from: i, reason: collision with root package name */
    public p f337468i;

    /* renamed from: m, reason: collision with root package name */
    public View f337469m;

    public c(Context context) {
        o.g(context, "context");
        this.f337463d = context;
        ArrayList arrayList = new ArrayList();
        this.f337464e = arrayList;
        this.f337465f = 2;
        this.f337467h = true;
        arrayList.add(-1);
        arrayList.add(-16777216);
        arrayList.add(-707825);
        arrayList.add(-352965);
        arrayList.add(-17592);
        arrayList.add(-7220480);
        arrayList.add(-16535286);
        arrayList.add(-15683841);
        arrayList.add(-15172610);
        arrayList.add(-7054596);
        arrayList.add(-8421505);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f337464e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        a holder = (a) h3Var;
        o.g(holder, "holder");
        boolean z16 = this.f337467h;
        View view = holder.f337459d;
        if (z16 && i16 == this.f337465f) {
            this.f337467h = false;
            view.setScaleX(1.4f);
            view.setScaleY(1.4f);
            this.f337466g = view;
        }
        if (i16 == 2) {
            this.f337469m = view;
        }
        View view2 = holder.f337460e;
        GradientDrawable gradientDrawable = (GradientDrawable) (view2 != null ? view2.getBackground() : null);
        if (gradientDrawable != null) {
            gradientDrawable.setShape(1);
        }
        if (gradientDrawable != null) {
            Object obj = this.f337464e.get(i16);
            o.f(obj, "get(...)");
            gradientDrawable.setColor(((Number) obj).intValue());
        }
        view.setOnClickListener(new b(this, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dco, (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    public final void v(View view, float f16) {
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
}
