package com.tencent.mm.pluginsdk.ui.seekbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMImageButton;
import com.tencent.mm.ui.blur.mask.BlurMaskView;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import eq4.a;
import eq4.b;
import eq4.c;
import eq4.d;
import eq4.e;
import eq4.f;
import eq4.i;
import eq4.j;
import eq4.k;
import eq4.m;
import eq4.q;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import n04.r;
import oh5.g;
import oh5.h;
import oh5.n;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00017B\u001b\u0012\u0006\u0010^\u001a\u00020]\u0012\n\b\u0002\u0010`\u001a\u0004\u0018\u00010_\u00a2\u0006\u0004\ba\u0010bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR#\u0010\u0014\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\u0013R#\u0010\u0019\u001a\n \u0010*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\u0018R#\u0010\u001e\u001a\n \u0010*\u0004\u0018\u00010\u001a0\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u001c\u0010\u001dR#\u0010\"\u001a\n \u0010*\u0004\u0018\u00010\u00010\u00018BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b \u0010!R#\u0010%\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\u000b\u001a\u0004\b$\u0010\u0013R#\u0010(\u001a\n \u0010*\u0004\u0018\u00010\u00010\u00018BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010\u000b\u001a\u0004\b'\u0010!R\"\u0010+\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R*\u0010A\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b@\u0010*\u001a\u0004\bA\u0010,\"\u0004\bB\u0010.R\"\u0010D\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bC\u0010*\u001a\u0004\bD\u0010,\"\u0004\bE\u0010.R\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010Q\u001a\u00020F8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bN\u0010H\u001a\u0004\bO\u0010J\"\u0004\bP\u0010LR\"\u0010X\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010\\\u001a\u00020/8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bY\u00101\u001a\u0004\bZ\u00103\"\u0004\b[\u00105\u00a8\u0006c"}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/seekbar/ExpandableHeroSeekBarView;", "Landroid/widget/FrameLayout;", "", "visible", "Loh5/f0;", "setBarVisible", "", "visibility", "setBarVisibleExcludeControlArea", "Lcom/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView;", "d", "Loh5/g;", "getMediaControlBar", "()Lcom/tencent/mm/pluginsdk/ui/seekbar/SuspendableHeroSeekBarView;", "mediaControlBar", "Landroid/view/View;", "kotlin.jvm.PlatformType", "e", "getSeekBarRoot", "()Landroid/view/View;", "seekBarRoot", "Lcom/tencent/mm/ui/blur/mask/BlurMaskView;", "f", "getBarBlurMaskView", "()Lcom/tencent/mm/ui/blur/mask/BlurMaskView;", "barBlurMaskView", "Lcom/tencent/mm/ui/base/MMImageButton;", "g", "getExpandBarBtn", "()Lcom/tencent/mm/ui/base/MMImageButton;", "expandBarBtn", "h", "getExpandableArea", "()Landroid/widget/FrameLayout;", "expandableArea", "i", "getMediaControlDivider", "mediaControlDivider", "m", "getJumperContainer", "jumperContainer", "o", "Z", "isShowJumper", "()Z", "setShowJumper", "(Z)V", "", "p", "J", "getJumperDismissAnimDuring", "()J", "setJumperDismissAnimDuring", "(J)V", "jumperDismissAnimDuring", "Leq4/e;", "q", "Leq4/e;", "getExpandStatusChangeListener", "()Leq4/e;", "setExpandStatusChangeListener", "(Leq4/e;)V", "expandStatusChangeListener", "value", "t", "isCollapseEnable", "setCollapseEnable", "u", "isAccessibilityEnable", "setAccessibilityEnable", "Landroid/graphics/Point;", "y", "Landroid/graphics/Point;", "getBarUnExpandSize", "()Landroid/graphics/Point;", "setBarUnExpandSize", "(Landroid/graphics/Point;)V", "barUnExpandSize", "z", "getBarDynamicExpandSize", "setBarDynamicExpandSize", "barDynamicExpandSize", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "I", "getBarCollapseMoreSpace", "()I", "setBarCollapseMoreSpace", "(I)V", "barCollapseMoreSpace", "B", "getBarAnimatorExpandDuration", "setBarAnimatorExpandDuration", "barAnimatorExpandDuration", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-playvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ExpandableHeroSeekBarView extends FrameLayout {

    /* renamed from: A */
    public int barCollapseMoreSpace;

    /* renamed from: B, reason: from kotlin metadata */
    public long barAnimatorExpandDuration;

    /* renamed from: d, reason: from kotlin metadata */
    public final g mediaControlBar;

    /* renamed from: e, reason: from kotlin metadata */
    public final g seekBarRoot;

    /* renamed from: f, reason: from kotlin metadata */
    public final g barBlurMaskView;

    /* renamed from: g, reason: from kotlin metadata */
    public final g expandBarBtn;

    /* renamed from: h, reason: from kotlin metadata */
    public final g expandableArea;

    /* renamed from: i, reason: from kotlin metadata */
    public final g mediaControlDivider;

    /* renamed from: m, reason: from kotlin metadata */
    public final g jumperContainer;

    /* renamed from: n */
    public final AtomicReference f180668n;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean isShowJumper;

    /* renamed from: p, reason: from kotlin metadata */
    public long jumperDismissAnimDuring;

    /* renamed from: q, reason: from kotlin metadata */
    public e expandStatusChangeListener;

    /* renamed from: r */
    public volatile q2 f180672r;

    /* renamed from: s */
    public final x0 f180673s;

    /* renamed from: t, reason: from kotlin metadata */
    public volatile boolean isCollapseEnable;

    /* renamed from: u, reason: from kotlin metadata */
    public volatile boolean isAccessibilityEnable;

    /* renamed from: v */
    public volatile boolean f180676v;

    /* renamed from: w */
    public Reference f180677w;

    /* renamed from: x */
    public Reference f180678x;

    /* renamed from: y, reason: from kotlin metadata */
    public Point barUnExpandSize;

    /* renamed from: z, reason: from kotlin metadata */
    public Point barDynamicExpandSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableHeroSeekBarView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        o.g(context, "context");
        this.mediaControlBar = h.a(new j(this));
        this.seekBarRoot = h.a(new q(this));
        this.barBlurMaskView = h.a(new f(this));
        this.expandBarBtn = h.a(new eq4.g(this));
        this.expandableArea = h.a(new eq4.h(this));
        this.mediaControlDivider = h.a(new k(this));
        this.jumperContainer = h.a(new i(this));
        this.f180668n = new AtomicReference(null);
        this.jumperDismissAnimDuring = 150L;
        o0 o0Var = p1.f293214a;
        this.f180673s = y0.a(b0.f293133a);
        this.isCollapseEnable = true;
        this.f180676v = true;
        this.barUnExpandSize = new Point(lk.e(context, R.dimen.df), lk.e(context, R.dimen.d7));
        this.barDynamicExpandSize = new Point(0, lk.e(context, R.dimen.df));
        this.barCollapseMoreSpace = lk.e(context, R.dimen.bl);
        this.barAnimatorExpandDuration = 300L;
        LayoutInflater.from(context).inflate(R.layout.e1u, (ViewGroup) this, true);
        setOnClickListener(a.f223186d);
        getMediaControlBar().setUserOperateListener(new b(this));
        Drawable drawableE = gk.e(context, R.raw.arrow_down_regular, is4.a.d(context, R.color.aby));
        MMImageButton expandBarBtn = getExpandBarBtn();
        if (expandBarBtn != null) {
            expandBarBtn.setImageDrawable(drawableE);
        }
        if (this.isAccessibilityEnable) {
            getExpandBarBtn().setRotation(-180.0f);
        }
        getExpandBarBtn().setOnClickListener(new c(this));
        getSeekBarRoot().addOnLayoutChangeListener(new d(this));
        if (Build.VERSION.SDK_INT < 31) {
            getBarBlurMaskView().setBackground(is4.a.i(context, R.drawable.cyr));
        }
    }

    private final BlurMaskView getBarBlurMaskView() {
        return (BlurMaskView) ((n) this.barBlurMaskView).getValue();
    }

    private final MMImageButton getExpandBarBtn() {
        return (MMImageButton) ((n) this.expandBarBtn).getValue();
    }

    private final FrameLayout getExpandableArea() {
        return (FrameLayout) ((n) this.expandableArea).getValue();
    }

    private final FrameLayout getJumperContainer() {
        return (FrameLayout) ((n) this.jumperContainer).getValue();
    }

    private final View getMediaControlDivider() {
        return (View) ((n) this.mediaControlDivider).getValue();
    }

    private final View getSeekBarRoot() {
        return (View) ((n) this.seekBarRoot).getValue();
    }

    public final synchronized void a() {
        q2 q2Var = this.f180672r;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        if (this.isCollapseEnable) {
            this.f180672r = l.b(this.f180673s, null, null, new eq4.l(this, null), 3, null);
        } else {
            m2.j("MicroMsg.ExpandableHeroSeekBarView", "ignore post hide task", null);
        }
    }

    public final void b(boolean z16) {
        AnimatorSet animatorSet;
        Reference reference = this.f180677w;
        if (reference != null && (animatorSet = (AnimatorSet) reference.get()) != null) {
            animatorSet.cancel();
        }
        boolean z17 = !this.f180676v;
        FrameLayout expandableArea = getExpandableArea();
        o.f(expandableArea, "<get-expandableArea>(...)");
        MMImageButton expandBarBtn = getExpandBarBtn();
        o.f(expandBarBtn, "<get-expandBarBtn>(...)");
        Point point = this.barUnExpandSize;
        int i16 = point.x;
        int i17 = point.y;
        Point point2 = this.barDynamicExpandSize;
        int i18 = point2.x;
        int i19 = point2.y;
        int top = ((i19 - i17) / 2) + getSeekBarRoot().getTop() + getSeekBarRoot().getPaddingTop();
        oh5.l lVar = z17 ? new oh5.l(Float.valueOf(expandableArea.getTranslationX()), Float.valueOf((((getSeekBarRoot().getRight() - getSeekBarRoot().getPaddingRight()) - i16) - this.barCollapseMoreSpace) - (getSeekBarRoot().getLeft() + getSeekBarRoot().getPaddingLeft()))) : new oh5.l(Float.valueOf(expandableArea.getTranslationX()), Float.valueOf(0.0f));
        float fFloatValue = ((Number) lVar.f319907d).floatValue();
        float fFloatValue2 = ((Number) lVar.f319908e).floatValue();
        oh5.l lVar2 = z17 ? new oh5.l(Float.valueOf(expandableArea.getTranslationY()), Float.valueOf(top - r10)) : new oh5.l(Float.valueOf(expandableArea.getTranslationY()), Float.valueOf(0.0f));
        float fFloatValue3 = ((Number) lVar2.f319907d).floatValue();
        float fFloatValue4 = ((Number) lVar2.f319908e).floatValue();
        oh5.l lVar3 = z17 ? new oh5.l(Integer.valueOf(expandableArea.getWidth()), Integer.valueOf(i16)) : new oh5.l(Integer.valueOf(expandableArea.getWidth()), Integer.valueOf(i18));
        int iIntValue = ((Number) lVar3.f319907d).intValue();
        int iIntValue2 = ((Number) lVar3.f319908e).intValue();
        oh5.l lVar4 = z17 ? new oh5.l(Integer.valueOf(expandableArea.getHeight()), Integer.valueOf(i17)) : new oh5.l(Integer.valueOf(expandableArea.getHeight()), Integer.valueOf(i19));
        int iIntValue3 = ((Number) lVar4.f319907d).intValue();
        int iIntValue4 = ((Number) lVar4.f319908e).intValue();
        float f16 = z17 ? -this.barCollapseMoreSpace : 0.0f;
        View mediaControlDivider = getMediaControlDivider();
        int i26 = z17 ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i26));
        Collections.reverse(arrayList);
        ie0.a.d(mediaControlDivider, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/ExpandableHeroSeekBarView", "refreshBarByExpandStatus", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        mediaControlDivider.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(mediaControlDivider, "com/tencent/mm/pluginsdk/ui/seekbar/ExpandableHeroSeekBarView", "refreshBarByExpandStatus", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!z16) {
            expandableArea.setTranslationX(fFloatValue2);
            expandableArea.setTranslationY(fFloatValue4);
            expandBarBtn.setTranslationX(f16);
            ViewGroup.LayoutParams layoutParams = expandableArea.getLayoutParams();
            layoutParams.width = iIntValue2;
            layoutParams.height = iIntValue4;
            expandableArea.setLayoutParams(layoutParams);
            getMediaControlBar().setAlpha(z17 ? 0.0f : 1.0f);
            getMediaControlBar().setVisibility(z17 ? 4 : 0);
            c(false);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(expandableArea, "translationX", fFloatValue, fFloatValue2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(expandableArea, "translationY", fFloatValue3, fFloatValue4);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(expandBarBtn, "translationX", expandBarBtn.getTranslationX(), f16);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new eq4.n(iIntValue, iIntValue2, iIntValue3, iIntValue4, expandableArea));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(getMediaControlBar(), "alpha", Float.valueOf(getMediaControlBar().getAlpha()).floatValue(), Float.valueOf(z17 ? 0.0f : 1.0f).floatValue());
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(this.barAnimatorExpandDuration);
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, valueAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet2.setInterpolator(z17 ? new AccelerateInterpolator() : new DecelerateInterpolator());
        animatorSet2.addListener(new m(this, z17, z16));
        this.f180677w = new WeakReference(animatorSet2);
        animatorSet2.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(boolean r7) {
        /*
            r6 = this;
            android.widget.FrameLayout r0 = r6.getJumperContainer()
            if (r0 != 0) goto L7
            return
        L7:
            boolean r1 = r6.isShowJumper
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1e
            int r1 = r6.getVisibility()
            if (r1 != 0) goto L15
            r1 = r2
            goto L16
        L15:
            r1 = r3
        L16:
            if (r1 == 0) goto L1e
            boolean r1 = r6.f180676v
            if (r1 != 0) goto L1e
            r1 = r2
            goto L1f
        L1e:
            r1 = r3
        L1f:
            if (r1 == 0) goto L23
            r4 = r3
            goto L25
        L23:
            r4 = 8
        L25:
            r0.setVisibility(r4)
            java.util.concurrent.atomic.AtomicReference r4 = r6.f180668n
            java.lang.Object r4 = r4.get()
            android.animation.ObjectAnimator r4 = (android.animation.ObjectAnimator) r4
            if (r4 == 0) goto L35
            r4.cancel()
        L35:
            float r4 = r0.getAlpha()
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            if (r1 == 0) goto L42
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L43
        L42:
            r1 = 0
        L43:
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            int r5 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r5 != 0) goto L59
            r5 = r2
            goto L5a
        L59:
            r5 = r3
        L5a:
            if (r5 == 0) goto L5d
            return
        L5d:
            if (r7 != 0) goto L63
            r0.setAlpha(r1)
            return
        L63:
            r7 = 2
            float[] r7 = new float[r7]
            r7[r3] = r4
            r7[r2] = r1
            java.lang.String r1 = "alpha"
            android.animation.ObjectAnimator r7 = android.animation.ObjectAnimator.ofFloat(r0, r1, r7)
            long r0 = r6.jumperDismissAnimDuring
            r7.setDuration(r0)
            eq4.o r0 = new eq4.o
            r0.<init>(r6, r7)
            r7.addListener(r0)
            eq4.p r0 = new eq4.p
            r0.<init>(r6, r7)
            r7.addListener(r0)
            java.util.concurrent.atomic.AtomicReference r0 = r6.f180668n
            r0.set(r7)
            r7.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView.c(boolean):void");
    }

    public final void d(boolean z16, boolean z17) {
        Animator animator;
        this.f180676v = z16;
        if (this.f180676v) {
            getExpandBarBtn().setContentDescription(getContext().getString(R.string.dp));
        } else {
            getExpandBarBtn().setContentDescription(getContext().getString(R.string.c9));
        }
        Reference reference = this.f180678x;
        if (reference != null && (animator = (Animator) reference.get()) != null) {
            animator.cancel();
        }
        float rotation = getExpandBarBtn().getRotation();
        float f16 = !this.f180676v ? -180.0f : 0.0f;
        if (!(rotation == f16)) {
            if (z17) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getExpandBarBtn(), "rotation", rotation, f16);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                this.f180678x = new WeakReference(objectAnimatorOfFloat);
                objectAnimatorOfFloat.start();
            } else {
                getExpandBarBtn().setRotation(f16);
            }
        }
        b(z17);
        if (this.f180676v) {
            c(z17);
        }
        e eVar = this.expandStatusChangeListener;
        if (eVar != null) {
            SnsMethodCalculate.markStartTimeMs("onStatusChange", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$3");
            r rVar = ((n04.k) eVar).f308023a;
            SnsMethodCalculate.markStartTimeMs("access$setBarExpanded$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
            rVar.f308035c = z16;
            SnsMethodCalculate.markEndTimeMs("access$setBarExpanded$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
            SnsMethodCalculate.markEndTimeMs("onStatusChange", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$3");
        }
    }

    public final long getBarAnimatorExpandDuration() {
        return this.barAnimatorExpandDuration;
    }

    public final int getBarCollapseMoreSpace() {
        return this.barCollapseMoreSpace;
    }

    public final Point getBarDynamicExpandSize() {
        return this.barDynamicExpandSize;
    }

    public final Point getBarUnExpandSize() {
        return this.barUnExpandSize;
    }

    public final e getExpandStatusChangeListener() {
        return this.expandStatusChangeListener;
    }

    public final long getJumperDismissAnimDuring() {
        return this.jumperDismissAnimDuring;
    }

    public final SuspendableHeroSeekBarView getMediaControlBar() {
        Object value = ((n) this.mediaControlBar).getValue();
        o.f(value, "getValue(...)");
        return (SuspendableHeroSeekBarView) value;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f180676v) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final void setAccessibilityEnable(boolean z16) {
        this.isAccessibilityEnable = z16;
    }

    public final void setBarAnimatorExpandDuration(long j16) {
        this.barAnimatorExpandDuration = j16;
    }

    public final void setBarCollapseMoreSpace(int i16) {
        this.barCollapseMoreSpace = i16;
    }

    public final void setBarDynamicExpandSize(Point point) {
        o.g(point, "<set-?>");
        this.barDynamicExpandSize = point;
    }

    public final void setBarUnExpandSize(Point point) {
        o.g(point, "<set-?>");
        this.barUnExpandSize = point;
    }

    public final void setBarVisible(boolean z16) {
        getMediaControlBar().setBarVisible(z16);
        if (z16) {
            View seekBarRoot = getSeekBarRoot();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(seekBarRoot, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/ExpandableHeroSeekBarView", "setBarVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            seekBarRoot.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(seekBarRoot, "com/tencent/mm/pluginsdk/ui/seekbar/ExpandableHeroSeekBarView", "setBarVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View seekBarRoot2 = getSeekBarRoot();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(seekBarRoot2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/ExpandableHeroSeekBarView", "setBarVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            seekBarRoot2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(seekBarRoot2, "com/tencent/mm/pluginsdk/ui/seekbar/ExpandableHeroSeekBarView", "setBarVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c(false);
    }

    public final void setBarVisibleExcludeControlArea(int i16) {
        getBarBlurMaskView().setVisibility(i16);
        getExpandBarBtn().setVisibility(i16);
        View mediaControlDivider = getMediaControlDivider();
        if (this.isAccessibilityEnable) {
            i16 = 8;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(mediaControlDivider, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/ExpandableHeroSeekBarView", "setBarVisibleExcludeControlArea", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        mediaControlDivider.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(mediaControlDivider, "com/tencent/mm/pluginsdk/ui/seekbar/ExpandableHeroSeekBarView", "setBarVisibleExcludeControlArea", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c(false);
    }

    public final void setCollapseEnable(boolean z16) {
        q2 q2Var;
        this.isCollapseEnable = z16;
        if (z16 || (q2Var = this.f180672r) == null) {
            return;
        }
        o2.a(q2Var, null, 1, null);
    }

    public final void setExpandStatusChangeListener(e eVar) {
        this.expandStatusChangeListener = eVar;
    }

    public final void setJumperDismissAnimDuring(long j16) {
        this.jumperDismissAnimDuring = j16;
    }

    public final void setShowJumper(boolean z16) {
        this.isShowJumper = z16;
    }
}
