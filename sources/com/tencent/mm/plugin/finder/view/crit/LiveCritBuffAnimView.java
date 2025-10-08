package com.tencent.mm.plugin.finder.view.crit;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.transition.ChangeBounds;
import androidx.transition.Fade;
import androidx.transition.Slide;
import androidx.transition.TransitionSet;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n5.g1;
import oh5.g;
import oh5.h;
import s65.a1;
import vn2.a;
import vn2.b;
import vn2.c;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rB#\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\b\f\u0010\u0010R\u001b\u0010\u0007\u001a\u00020\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/crit/LiveCritBuffAnimView;", "Landroid/widget/LinearLayout;", "", "f", "Loh5/g;", "getTRAN_Y", "()F", "TRAN_Y", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class LiveCritBuffAnimView extends LinearLayout {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f123955g = 0;

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f123956d;

    /* renamed from: e, reason: collision with root package name */
    public final String f123957e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g TRAN_Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCritBuffAnimView(Context context) {
        super(context);
        o.g(context, "context");
        this.f123957e = "LiveCritBuffAnimView";
        this.TRAN_Y = h.a(a.f385015d);
        b();
    }

    public final void a(String str) {
        o.g(str, "str");
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.b0(0);
        transitionSet.Y(new Slide());
        transitionSet.Y(new Fade(1));
        transitionSet.Y(new ChangeBounds());
        LinearLayout linearLayout = this.f123956d;
        if (linearLayout == null) {
            o.o("root");
            throw null;
        }
        g1.a(linearLayout, transitionSet);
        LinearLayout linearLayout2 = this.f123956d;
        if (linearLayout2 == null) {
            o.o("root");
            throw null;
        }
        int childCount = linearLayout2.getChildCount();
        if (childCount > 0) {
            for (int i16 = 0; i16 < childCount; i16++) {
                LinearLayout linearLayout3 = this.f123956d;
                if (linearLayout3 == null) {
                    o.o("root");
                    throw null;
                }
                View childAt = linearLayout3.getChildAt(i16);
                o.f(childAt, "getChildAt(...)");
                Object tag = childAt.getTag();
                if (!o.b(tag instanceof Boolean ? (Boolean) tag : null, Boolean.TRUE)) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(childAt, "alpha", 1.0f, 0.2f);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(childAt, "scaleX", 1.0f, 0.8f);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(childAt, "scaleY", 1.0f, 0.8f);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                    animatorSet.setDuration(600L);
                    animatorSet.addListener(new c(this, childAt));
                    animatorSet.start();
                }
            }
        }
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        sj.a(textView);
        textView.setShadowLayer(1.0f, 0.0f, 1.0f, Color.parseColor("#FF6146"));
        textView.setTextColor(textView.getContext().getColor(R.color.f35393an));
        textView.invalidate();
        LinearLayout linearLayout4 = this.f123956d;
        if (linearLayout4 == null) {
            o.o("root");
            throw null;
        }
        linearLayout4.addView(textView, linearLayout4.getChildCount());
    }

    public final void b() {
        View viewFindViewById = View.inflate(getContext(), R.layout.awy, this).findViewById(R.id.i98);
        o.f(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        this.f123956d = linearLayout;
        linearLayout.setGravity(80);
        LinearLayout linearLayout2 = this.f123956d;
        if (linearLayout2 != null) {
            a1.h(linearLayout2, new b(this));
        } else {
            o.o("root");
            throw null;
        }
    }

    public final float getTRAN_Y() {
        return ((Number) this.TRAN_Y.getValue()).floatValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LinearLayout linearLayout = this.f123956d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        } else {
            o.o("root");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCritBuffAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f123957e = "LiveCritBuffAnimView";
        this.TRAN_Y = h.a(a.f385015d);
        b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCritBuffAnimView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f123957e = "LiveCritBuffAnimView";
        this.TRAN_Y = h.a(a.f385015d);
        b();
    }
}
