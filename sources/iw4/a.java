package iw4;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.tencent.mm.ui.anim.content.AnimTextView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ int f274831d;

    /* renamed from: e */
    public final /* synthetic */ int f274832e;

    /* renamed from: f */
    public final /* synthetic */ AnimTextView f274833f;

    /* renamed from: g */
    public final /* synthetic */ int f274834g;

    /* renamed from: h */
    public final /* synthetic */ int f274835h;

    /* renamed from: i */
    public final /* synthetic */ int f274836i;

    /* renamed from: m */
    public final /* synthetic */ int f274837m;

    /* renamed from: n */
    public final /* synthetic */ int f274838n;

    /* renamed from: o */
    public final /* synthetic */ int f274839o;

    public a(int i16, int i17, AnimTextView animTextView, int i18, int i19, int i26, int i27, int i28, int i29) {
        this.f274831d = i16;
        this.f274832e = i17;
        this.f274833f = animTextView;
        this.f274834g = i18;
        this.f274835h = i19;
        this.f274836i = i26;
        this.f274837m = i27;
        this.f274838n = i28;
        this.f274839o = i29;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        float f16 = this.f274831d + ((this.f274832e - r0) * animatedFraction);
        AnimTextView animTextView = this.f274833f;
        ViewGroup.LayoutParams layoutParams = animTextView.getLayoutParams();
        layoutParams.width = (int) f16;
        animTextView.setLayoutParams(layoutParams);
        float f17 = this.f274834g + ((this.f274835h - r1) * animatedFraction);
        float f18 = this.f274836i + ((this.f274837m - r1) * animatedFraction);
        float f19 = this.f274838n + ((this.f274839o - r1) * animatedFraction);
        animTextView.setPadding((int) f17, animTextView.getPaddingTop(), (int) f18, animTextView.getPaddingBottom());
        Drawable background = animTextView.getBackground();
        if (background == null) {
            return;
        }
        background.setAlpha((int) f19);
    }
}
