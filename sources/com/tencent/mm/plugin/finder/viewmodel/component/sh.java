package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderNewStyleTimelineUI;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class sh extends HorizontalVideoPreviewLayout {
    public final View N;
    public View P;
    public final View Q;
    public AnimatorSet R;
    public final View S;
    public float T;
    public final /* synthetic */ di U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh(di diVar, Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.U = diVar;
        int dimension = (int) getResources().getDimension(R.dimen.f36530db);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimension, dimension);
        layoutParams.topMargin = (int) getResources().getDimension(R.dimen.f36506cn);
        layoutParams.setMarginStart((int) getResources().getDimension(R.dimen.f36535df));
        layoutParams.gravity = 8388611;
        getIconLayout().setLayoutParams(layoutParams);
        getIconLayout().setOnClickListener(new ih(diVar));
        getIconLayout();
        float f16 = dimension / 2.0f;
        getIconLayout().setPivotX(f16);
        getIconLayout().setPivotY(f16);
        View view = new View(getContext());
        this.N = view;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, 1);
        layoutParams2.topMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.f36550dv);
        addView(view, layoutParams2);
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.b9m, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.Q = viewInflate;
        addView(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.g3_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        com.tencent.mm.ui.sj.a((TextView) viewFindViewById);
        if (getContext() instanceof FinderNewStyleTimelineUI) {
            View viewInflate2 = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.dmp, (ViewGroup) null);
            this.P = viewInflate2;
            addView(viewInflate2, new FrameLayout.LayoutParams(-1, -1));
            View view2 = this.P;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$HDRHorizontalVideoPreviewLayout", "<init>", "(Lcom/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC;Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$HDRHorizontalVideoPreviewLayout", "<init>", "(Lcom/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC;Landroid/content/Context;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        getIconLayout().bringToFront();
        View viewInflate3 = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.e3f, (ViewGroup) null);
        this.S = viewInflate3;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        addView(viewInflate3, layoutParams3);
        this.T = 1.0f;
    }

    public final View getBulletStubView() {
        return this.N;
    }

    public final View getEntHintLayout() {
        return this.P;
    }

    @Override // com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout
    public void j(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout
    public void k() {
        di diVar = this.U;
        View view = diVar.f126112i;
        FinderThumbPlayerProxy finderThumbPlayerProxy = view instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) view : null;
        if (finderThumbPlayerProxy != null) {
            AppCompatActivity activity = diVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((FinderSpeedControlUIC) d05.z.f207384a.a(activity).a(FinderSpeedControlUIC.class)).D3(finderThumbPlayerProxy);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    @Override // com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o() {
        /*
            r11 = this;
            android.view.View r8 = r11.P
            if (r8 == 0) goto L78
            com.tencent.mm.plugin.finder.viewmodel.component.di r0 = r11.U
            c75.s0 r1 = r0.f126115o
            if (r1 == 0) goto L78
            androidx.appcompat.app.AppCompatActivity r0 = r0.getActivity()
            java.lang.String r2 = "activity"
            kotlin.jvm.internal.o.g(r0, r2)
            d05.z r2 = d05.z.f207384a
            d05.v r0 = r2.a(r0)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.yq> r2 = com.tencent.mm.plugin.finder.viewmodel.component.yq.class
            d05.b0 r0 = r0.e(r2)
            com.tencent.mm.plugin.finder.viewmodel.component.yq r0 = (com.tencent.mm.plugin.finder.viewmodel.component.yq) r0
            r9 = 0
            if (r0 == 0) goto L2c
            boolean r0 = r0.C3(r1)
            r1 = 1
            if (r0 != r1) goto L2c
            goto L2d
        L2c:
            r1 = r9
        L2d:
            if (r1 == 0) goto L78
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.ThreadLocal r0 = je0.c.f279565a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            r10.add(r0)
            java.util.Collections.reverse(r10)
            java.lang.Object[] r1 = r10.toArray()
            java.lang.String r2 = "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$HDRHorizontalVideoPreviewLayout"
            java.lang.String r3 = "showEndHintLayout"
            java.lang.String r4 = "()V"
            java.lang.String r5 = "android/view/View_EXEC_"
            java.lang.String r6 = "setVisibility"
            java.lang.String r7 = "(I)V"
            r0 = r8
            ie0.a.d(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r0 = r10.get(r9)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r8.setVisibility(r0)
            java.lang.String r1 = "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$HDRHorizontalVideoPreviewLayout"
            java.lang.String r2 = "showEndHintLayout"
            java.lang.String r3 = "()V"
            java.lang.String r4 = "android/view/View_EXEC_"
            java.lang.String r5 = "setVisibility"
            java.lang.String r6 = "(I)V"
            r0 = r8
            ie0.a.f(r0, r1, r2, r3, r4, r5, r6)
            android.widget.FrameLayout r0 = r11.getIconLayout()
            r0.setVisibility(r9)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.sh.o():void");
    }

    @Override // com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout
    public void p(c75.s0 holder) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        di diVar = this.U;
        View view = diVar.f126112i;
        FinderThumbPlayerProxy finderThumbPlayerProxy = view instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) view : null;
        if (finderThumbPlayerProxy != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(getLongVideoSeekBarLayout());
            arrayList.add(getIconLayout());
            View playIconLayout = getPlayIconLayout();
            kotlin.jvm.internal.o.f(playIconLayout, "<get-playIconLayout>(...)");
            arrayList.add(playIconLayout);
            arrayList.add(getTopMask());
            arrayList.add(getBottomMask());
            AppCompatActivity activity = diVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(FinderSpeedControlUIC.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            FinderSpeedControlUIC.P3((FinderSpeedControlUIC) c1VarA, holder, arrayList, finderThumbPlayerProxy, 0, false, new mh(this, finderThumbPlayerProxy), 24, null);
            fk2.p5 p5Var = fk2.p5.f230556a;
            AppCompatActivity context = diVar.getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            JSONObject jSONObject = new JSONObject();
            xm2.ha f118002p = finderThumbPlayerProxy.getF118002p();
            if (f118002p != null) {
                jSONObject.put("feedid", ah0.v.t(f118002p.f424940f.getFeedId()));
            }
            fk2.p5.e(p5Var, al2VarJ3, "accelerate_play", 1, jSONObject, false, 16, null);
        }
    }

    public final void setEntHintLayout(View view) {
        this.P = view;
    }

    @Override // com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout
    public boolean t(boolean z16) {
        boolean zT = super.t(z16);
        StringBuilder sb6 = new StringBuilder("triggerLongPressSpeedPlay: result=");
        sb6.append(zT);
        sb6.append(", isStart=");
        sb6.append(z16);
        sb6.append(", currPlaySpeedRatio=");
        di diVar = this.U;
        View view = diVar.f126112i;
        FinderThumbPlayerProxy finderThumbPlayerProxy = view instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) view : null;
        sb6.append(finderThumbPlayerProxy != null ? Float.valueOf(finderThumbPlayerProxy.getPlaySpeedRatio()) : null);
        sb6.append("feedId=");
        c75.s0 s0Var = diVar.f126115o;
        sf2.j5 j5Var = s0Var != null ? (sf2.j5) s0Var.f20435i : null;
        if (!(j5Var instanceof sf2.j5)) {
            j5Var = null;
        }
        sb6.append(ah0.v.t(j5Var != null ? j5Var.getItemId() : 0L));
        com.tencent.mm.sdk.platformtools.m2.j("HorizontalVideoPreviewLayout", sb6.toString(), null);
        if (!zT) {
            return false;
        }
        View view2 = diVar.f126112i;
        FinderThumbPlayerProxy finderThumbPlayerProxy2 = view2 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) view2 : null;
        if (finderThumbPlayerProxy2 != null) {
            if (z16) {
                n(true, 1);
                xm2.n9 fullSeekBar = getFullSeekBar();
                if (fullSeekBar != null) {
                    fullSeekBar.v("HorizontalPlaySpeedChange");
                }
                finderThumbPlayerProxy2.play();
                float playSpeedRatio = finderThumbPlayerProxy2.getPlaySpeedRatio();
                this.T = playSpeedRatio;
                float f16 = 2.0f;
                if (playSpeedRatio == 2.0f) {
                    f16 = 3.0f;
                } else {
                    if (playSpeedRatio == 3.0f) {
                        f16 = 4.0f;
                    }
                }
                finderThumbPlayerProxy2.setPlaySpeed(f16);
                fk2.p5 p5Var = fk2.p5.f230556a;
                Context context = getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                fk2.p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "transpose_video_card", 4, null, false, 24, null);
            } else {
                finderThumbPlayerProxy2.setPlaySpeed(this.T);
            }
            View view3 = this.Q;
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$HDRHorizontalVideoPreviewLayout", "showSpeedPlayAnim", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$HDRHorizontalVideoPreviewLayout", "showSpeedPlayAnim", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (z16) {
                AnimatorSet animatorSet = this.R;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                View view4 = this.Q;
                View viewFindViewById = view4.findViewById(R.id.g3a);
                View viewFindViewById2 = view4.findViewById(R.id.g3b);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(0.1f));
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$HDRHorizontalVideoPreviewLayout", "showSpeedPlayAnim", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$HDRHorizontalVideoPreviewLayout", "showSpeedPlayAnim", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Float.valueOf(0.1f));
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$HDRHorizontalVideoPreviewLayout", "showSpeedPlayAnim", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById2.setAlpha(((Float) arrayList3.get(0)).floatValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHDRVideoOrientationUIC$HDRHorizontalVideoPreviewLayout", "showSpeedPlayAnim", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(new nh(viewFindViewById));
                valueAnimatorOfFloat.setDuration(250L);
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.addUpdateListener(new oh(viewFindViewById));
                valueAnimatorOfFloat2.setStartDelay(250L);
                valueAnimatorOfFloat2.setDuration(250L);
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat3.addUpdateListener(new ph(viewFindViewById2));
                valueAnimatorOfFloat3.setStartDelay(400L);
                valueAnimatorOfFloat3.setDuration(250L);
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat4.addUpdateListener(new qh(viewFindViewById2));
                valueAnimatorOfFloat4.setStartDelay(650L);
                valueAnimatorOfFloat4.setDuration(250L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                animatorSet2.addListener(new rh(this));
                this.R = animatorSet2;
                animatorSet2.start();
            } else {
                AnimatorSet animatorSet3 = this.R;
                if (animatorSet3 != null) {
                    animatorSet3.cancel();
                }
                this.R = null;
            }
            j42.a1.v(finderThumbPlayerProxy2);
        }
        return true;
    }
}
