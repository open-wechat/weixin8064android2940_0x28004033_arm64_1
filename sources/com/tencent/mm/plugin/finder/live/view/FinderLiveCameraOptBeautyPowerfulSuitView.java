package com.tencent.mm.plugin.finder.live.view;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\"\u001a\u00020!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010%\u001a\u00020\r\u00a2\u0006\u0004\b&\u0010'R0\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR0\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u000bR*\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010 \u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00048\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f\u00a8\u0006("}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView;", "Landroid/widget/RelativeLayout;", "Lvb5/p;", "Lkotlin/Function1;", "", "Loh5/f0;", "d", "Ldi5/l;", "getOnModeSwitch", "()Ldi5/l;", "setOnModeSwitch", "(Ldi5/l;)V", "onModeSwitch", "", "e", "getOnSuitSwitch", "setOnSuitSwitch", "onSuitSwitch", "value", "g", "I", "getSuit", "()I", "setSuit", "(I)V", "suit", "h", "Z", "getSuitMode", "()Z", "setSuitMode", "(Z)V", "suitMode", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveCameraOptBeautyPowerfulSuitView extends RelativeLayout implements vb5.p {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public di5.l onModeSwitch;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public di5.l onSuitSwitch;

    /* renamed from: f, reason: collision with root package name */
    public Animator f109442f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int suit;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean suitMode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveCameraOptBeautyPowerfulSuitView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public static final void a(FinderLiveCameraOptBeautyPowerfulSuitView finderLiveCameraOptBeautyPowerfulSuitView, int i16, int i17, int i18, float f16) {
        int iB;
        int iB2;
        if (finderLiveCameraOptBeautyPowerfulSuitView.suitMode) {
            iB = fi5.d.b(i16 * f16);
            iB2 = fi5.d.b(i17 * f16);
        } else {
            float f17 = 1 - f16;
            iB = fi5.d.b(i16 * f17);
            iB2 = fi5.d.b(i17 * f17);
        }
        int i19 = iB2 + i18;
        ViewGroup.LayoutParams layoutParams = finderLiveCameraOptBeautyPowerfulSuitView.findViewById(R.id.es5).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = iB;
        layoutParams2.rightMargin = i19;
        finderLiveCameraOptBeautyPowerfulSuitView.findViewById(R.id.es5).setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = finderLiveCameraOptBeautyPowerfulSuitView.findViewById(R.id.es6).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.topMargin = iB;
        finderLiveCameraOptBeautyPowerfulSuitView.findViewById(R.id.es6).setLayoutParams(layoutParams4);
        ViewGroup.LayoutParams layoutParams5 = finderLiveCameraOptBeautyPowerfulSuitView.findViewById(R.id.es7).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        layoutParams6.topMargin = iB;
        layoutParams6.leftMargin = i19;
        finderLiveCameraOptBeautyPowerfulSuitView.findViewById(R.id.es7).setLayoutParams(layoutParams6);
    }

    public static final void b(FinderLiveCameraOptBeautyPowerfulSuitView finderLiveCameraOptBeautyPowerfulSuitView, float f16) {
        View viewFindViewById = finderLiveCameraOptBeautyPowerfulSuitView.findViewById(R.id.erz);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "_set_suitMode_$lambda$2$execute$1", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "_set_suitMode_$lambda$2$execute$1", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public static final void c(FinderLiveCameraOptBeautyPowerfulSuitView finderLiveCameraOptBeautyPowerfulSuitView, int i16, int i17, float f16) {
        float f17 = ((i17 - i16) * f16) + i16;
        ((TextView) finderLiveCameraOptBeautyPowerfulSuitView.findViewById(R.id.es5)).setTextSize(0, f17);
        ((TextView) finderLiveCameraOptBeautyPowerfulSuitView.findViewById(R.id.es6)).setTextSize(0, f17);
        ((TextView) finderLiveCameraOptBeautyPowerfulSuitView.findViewById(R.id.es7)).setTextSize(0, f17);
    }

    public static final void d(FinderLiveCameraOptBeautyPowerfulSuitView finderLiveCameraOptBeautyPowerfulSuitView, float f16) {
        View viewFindViewById = finderLiveCameraOptBeautyPowerfulSuitView.findViewById(R.id.esb);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "_set_suitMode_$lambda$6$execute$5", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "_set_suitMode_$lambda$6$execute$5", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View viewFindViewById2 = finderLiveCameraOptBeautyPowerfulSuitView.findViewById(R.id.ern);
        float f17 = 1 - f16;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(f17));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "_set_suitMode_$lambda$6$execute$5", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "_set_suitMode_$lambda$6$execute$5", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View viewFindViewById3 = finderLiveCameraOptBeautyPowerfulSuitView.findViewById(R.id.erp);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Float.valueOf(f17));
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "_set_suitMode_$lambda$6$execute$5", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById3.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "_set_suitMode_$lambda$6$execute$5", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View viewFindViewById4 = finderLiveCameraOptBeautyPowerfulSuitView.findViewById(R.id.err);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Float.valueOf(f17));
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "_set_suitMode_$lambda$6$execute$5", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById4.setAlpha(((Float) arrayList4.get(0)).floatValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "_set_suitMode_$lambda$6$execute$5", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public static final void e(FinderLiveCameraOptBeautyPowerfulSuitView finderLiveCameraOptBeautyPowerfulSuitView) {
        boolean z16 = !finderLiveCameraOptBeautyPowerfulSuitView.getSuitMode();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulSuitView", "#switchModeByUser mode=" + z16, null);
        finderLiveCameraOptBeautyPowerfulSuitView.setSuitMode(z16);
        di5.l onModeSwitch = finderLiveCameraOptBeautyPowerfulSuitView.getOnModeSwitch();
        if (onModeSwitch != null) {
            onModeSwitch.invoke(Boolean.valueOf(finderLiveCameraOptBeautyPowerfulSuitView.getSuitMode()));
        }
    }

    public static final void f(FinderLiveCameraOptBeautyPowerfulSuitView finderLiveCameraOptBeautyPowerfulSuitView, int i16) {
        finderLiveCameraOptBeautyPowerfulSuitView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulSuitView", "#switchSuitByUser suitSelect=" + i16, null);
        if (finderLiveCameraOptBeautyPowerfulSuitView.getSuit() == i16 && finderLiveCameraOptBeautyPowerfulSuitView.getSuitMode()) {
            int i17 = xb5.f.f422275a;
            i16 = -1;
        }
        finderLiveCameraOptBeautyPowerfulSuitView.setSuit(i16);
        di5.l onSuitSwitch = finderLiveCameraOptBeautyPowerfulSuitView.getOnSuitSwitch();
        if (onSuitSwitch != null) {
            onSuitSwitch.invoke(Integer.valueOf(finderLiveCameraOptBeautyPowerfulSuitView.getSuit()));
        }
    }

    public final void g() throws Resources.NotFoundException {
        int color = getContext().getResources().getColor(getSuitMode() ? R.color.f36083u6 : R.color.f36079u2);
        int color2 = getContext().getResources().getColor(getSuitMode() ? R.color.f35876o8 : R.color.f36084u7);
        TextView textView = (TextView) findViewById(R.id.es5);
        int suit = getSuit();
        int i16 = xb5.f.f422275a;
        textView.setTextColor(suit == 0 ? color2 : color);
        ((TextView) findViewById(R.id.es6)).setTextColor(getSuit() == 1 ? color2 : color);
        TextView textView2 = (TextView) findViewById(R.id.es7);
        if (getSuit() == 2) {
            color = color2;
        }
        textView2.setTextColor(color);
        if (getSuitMode()) {
            View viewFindViewById = findViewById(R.id.es5);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            sj.c((TextView) viewFindViewById);
            View viewFindViewById2 = findViewById(R.id.es6);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            sj.c((TextView) viewFindViewById2);
            View viewFindViewById3 = findViewById(R.id.es7);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            sj.c((TextView) viewFindViewById3);
        } else {
            TextView textView3 = (TextView) findViewById(R.id.es5);
            if (textView3 != null) {
                textView3.setTypeface(textView3.getTypeface(), getSuit() == 0 ? 1 : 0);
            }
            TextView textView4 = (TextView) findViewById(R.id.es6);
            if (textView4 != null) {
                textView4.setTypeface(textView4.getTypeface(), getSuit() == 1 ? 1 : 0);
            }
            TextView textView5 = (TextView) findViewById(R.id.es7);
            if (textView5 != null) {
                textView5.setTypeface(textView5.getTypeface(), getSuit() != 2 ? 0 : 1);
            }
        }
        View viewFindViewById4 = findViewById(R.id.es5);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        sj.a((TextView) viewFindViewById4);
    }

    public di5.l getOnModeSwitch() {
        return this.onModeSwitch;
    }

    public di5.l getOnSuitSwitch() {
        return this.onSuitSwitch;
    }

    @Override // vb5.p
    public int getSuit() {
        return this.suit;
    }

    public boolean getSuitMode() {
        return this.suitMode;
    }

    public final void h(TextView textView, float f16) {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        textView.setTextSize(1, (f16 * displayMetrics.density) / context.getResources().getDisplayMetrics().density);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.f109442f;
        if (animator != null) {
            animator.cancel();
        }
    }

    @Override // vb5.p
    public void setOnModeSwitch(di5.l lVar) {
        this.onModeSwitch = lVar;
    }

    @Override // vb5.p
    public void setOnSuitSwitch(di5.l lVar) {
        this.onSuitSwitch = lVar;
    }

    @Override // vb5.p
    public void setSuit(int i16) throws Resources.NotFoundException {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        StringBuilder sb6 = new StringBuilder("#suit set value=");
        sb6.append(i16);
        sb6.append(" field=");
        sb6.append(this.suit);
        sb6.append(" isAnimatorRunning=");
        Animator animator = this.f109442f;
        sb6.append(animator != null ? Boolean.valueOf(animator.isRunning()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulSuitView", sb6.toString(), null);
        if (i16 != this.suit) {
            Animator animator2 = this.f109442f;
            if (animator2 != null && animator2.isRunning()) {
                return;
            }
            this.suit = i16;
            View viewFindViewById4 = findViewById(R.id.f41144es4);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById4, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById5 = findViewById(R.id.ero);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById5, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById6 = findViewById(R.id.erq);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById6, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById7 = findViewById(R.id.ers);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(4);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById7, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById7.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            findViewById(R.id.f41141es1).setBackgroundResource(R.drawable.ayw);
            findViewById(R.id.f41142es2).setBackgroundResource(R.drawable.ayw);
            findViewById(R.id.f41143es3).setBackgroundResource(R.drawable.ayw);
            View viewFindViewById8 = findViewById(R.id.ert);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(4);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById8, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById8.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById9 = findViewById(R.id.erv);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(4);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById9, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById9.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById9, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById10 = findViewById(R.id.erx);
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(4);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById10, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById10.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById10, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int i17 = this.suit;
            int i18 = xb5.f.f422275a;
            if (i17 == 0) {
                viewFindViewById3 = findViewById(R.id.ero);
                viewFindViewById = findViewById(R.id.f41141es1);
                viewFindViewById2 = findViewById(R.id.ert);
            } else if (i17 == 1) {
                viewFindViewById3 = findViewById(R.id.erq);
                viewFindViewById = findViewById(R.id.f41142es2);
                viewFindViewById2 = findViewById(R.id.erv);
            } else if (i17 == 2) {
                viewFindViewById3 = findViewById(R.id.ers);
                viewFindViewById = findViewById(R.id.f41143es3);
                viewFindViewById2 = findViewById(R.id.erx);
            } else {
                viewFindViewById = null;
                viewFindViewById2 = null;
                viewFindViewById3 = null;
            }
            if (this.suit == -1) {
                View viewFindViewById11 = findViewById(R.id.f41144es4);
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(0);
                Collections.reverse(arrayList8);
                ie0.a.d(viewFindViewById11, arrayList8.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById11.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(viewFindViewById11, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                if (viewFindViewById3 != null) {
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(0);
                    Collections.reverse(arrayList9);
                    ie0.a.d(viewFindViewById3, arrayList9.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (viewFindViewById != null) {
                    viewFindViewById.setBackgroundResource(R.drawable.ayx);
                }
                if (viewFindViewById2 != null) {
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.add(0);
                    Collections.reverse(arrayList10);
                    ie0.a.d(viewFindViewById2, arrayList10.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList10.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulSuitView", "setSuit", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    @Override // vb5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setSuitMode(boolean r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptBeautyPowerfulSuitView.setSuitMode(boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCameraOptBeautyPowerfulSuitView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        int i17 = xb5.f.f422275a;
        this.suit = -1000;
        this.suitMode = true;
        View.inflate(context, R.layout.aog, this);
        View viewFindViewById = findViewById(R.id.ert);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new q3(this));
        }
        View viewFindViewById2 = findViewById(R.id.erv);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new r3(this));
        }
        View viewFindViewById3 = findViewById(R.id.erx);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new s3(this));
        }
        View viewFindViewById4 = findViewById(R.id.f41141es1);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(new t3(this));
        }
        View viewFindViewById5 = findViewById(R.id.f41142es2);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(new u3(this));
        }
        View viewFindViewById6 = findViewById(R.id.f41143es3);
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(new v3(this));
        }
        View viewFindViewById7 = findViewById(R.id.ern);
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(new w3(this));
        }
        View viewFindViewById8 = findViewById(R.id.erp);
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(new x3(this));
        }
        View viewFindViewById9 = findViewById(R.id.err);
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(new y3(this));
        }
        View viewFindViewById10 = findViewById(R.id.eru);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        h((TextView) viewFindViewById10, 14.0f);
        View viewFindViewById11 = findViewById(R.id.erw);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        h((TextView) viewFindViewById11, 14.0f);
        View viewFindViewById12 = findViewById(R.id.ery);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        h((TextView) viewFindViewById12, 14.0f);
        View viewFindViewById13 = findViewById(R.id.es5);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        h((TextView) viewFindViewById13, 24.0f);
        View viewFindViewById14 = findViewById(R.id.es6);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        h((TextView) viewFindViewById14, 24.0f);
        View viewFindViewById15 = findViewById(R.id.es7);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        h((TextView) viewFindViewById15, 24.0f);
    }
}
