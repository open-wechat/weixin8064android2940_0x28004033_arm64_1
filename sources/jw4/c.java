package jw4;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final View f284452d;

    public c(View view) {
        o.g(view, "view");
        this.f284452d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f284452d;
        view.setSelected(false);
        Drawable drawable = view.getContext().getDrawable(R.color.f36142vt);
        o.d(drawable);
        view.setBackground(drawable);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(240);
        valueAnimatorOfInt.addUpdateListener(new a(drawable));
        valueAnimatorOfInt.setDuration(100L);
        valueAnimatorOfInt.addListener(new b(drawable, this));
        valueAnimatorOfInt.start();
    }
}
