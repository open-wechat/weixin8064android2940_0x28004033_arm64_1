package com.tencent.mm.plugin.finder.live.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.seekbar.BothSidesSeekBar;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0004DEFGB'\b\u0007\u0012\u0006\u0010>\u001a\u00020=\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?\u0012\b\b\u0002\u0010A\u001a\u00020\u0002\u00a2\u0006\u0004\bB\u0010CJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002R.\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R0\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR0\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR6\u0010,\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R6\u00100\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010'\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R*\u00104\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b1\u0010\u0013\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017R*\u00108\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b5\u0010\u0013\u001a\u0004\b6\u0010\u0015\"\u0004\b7\u0010\u0017R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0007098F\u00a2\u0006\u0006\u001a\u0004\b:\u0010;\u00a8\u0006H"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2;", "Landroid/widget/RelativeLayout;", "", "progress", "Loh5/f0;", "setAndMoveSeekValueText", "setAndMoveDefaultValueIcon", "Lvi0/i;", "value", "f", "Lvi0/i;", "getSelectedEffect", "()Lvi0/i;", "setSelectedEffect", "(Lvi0/i;)V", "selectedEffect", "Lkotlin/Function0;", "", "g", "Ldi5/a;", "getOnRequestCheckIsDefault", "()Ldi5/a;", "setOnRequestCheckIsDefault", "(Ldi5/a;)V", "onRequestCheckIsDefault", "Lkotlin/Function1;", "h", "Ldi5/l;", "getOnRequestSeekByKey", "()Ldi5/l;", "setOnRequestSeekByKey", "(Ldi5/l;)V", "onRequestSeekByKey", "i", "getOnRequestDefaultSeekByKey", "setOnRequestDefaultSeekByKey", "onRequestDefaultSeekByKey", "Lkotlin/Function2;", "m", "Ldi5/p;", "getOnSeekChanging", "()Ldi5/p;", "setOnSeekChanging", "(Ldi5/p;)V", "onSeekChanging", "n", "getOnSeekDone", "setOnSeekDone", "onSeekDone", "o", "getOnRequestReset", "setOnRequestReset", "onRequestReset", "p", "getOnBackClick", "setOnBackClick", "onBackClick", "", "getEffectItems", "()Ljava/util/List;", "effectItems", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/live/view/f3", "com/tencent/mm/plugin/finder/live/view/j3", "com/tencent/mm/plugin/finder/live/view/k3", "com/tencent/mm/plugin/finder/live/view/l3", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderLiveCameraOptBeautyPowerfulDetailsViewV2 extends RelativeLayout {
    public final TextView A;
    public final Object B;
    public final int C;

    /* renamed from: d, reason: collision with root package name */
    public final f3 f109420d;

    /* renamed from: e, reason: collision with root package name */
    public Animator f109421e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public vi0.i selectedEffect;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public di5.a onRequestCheckIsDefault;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public di5.l onRequestSeekByKey;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public di5.l onRequestDefaultSeekByKey;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public di5.p onSeekChanging;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public di5.p onSeekDone;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public di5.a onRequestReset;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public di5.a onBackClick;

    /* renamed from: q, reason: collision with root package name */
    public final View f109430q;

    /* renamed from: r, reason: collision with root package name */
    public final View f109431r;

    /* renamed from: s, reason: collision with root package name */
    public final View f109432s;

    /* renamed from: t, reason: collision with root package name */
    public final BothSidesSeekBar f109433t;

    /* renamed from: u, reason: collision with root package name */
    public final RecyclerView f109434u;

    /* renamed from: v, reason: collision with root package name */
    public final j3 f109435v;

    /* renamed from: w, reason: collision with root package name */
    public final RecyclerView f109436w;

    /* renamed from: x, reason: collision with root package name */
    public final g4.u f109437x;

    /* renamed from: y, reason: collision with root package name */
    public kotlinx.coroutines.q2 f109438y;

    /* renamed from: z, reason: collision with root package name */
    public final ImageView f109439z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveCameraOptBeautyPowerfulDetailsViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public static final void a(FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2, boolean z16, float f16) {
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setTranslationX((1 - f16) * finderLiveCameraOptBeautyPowerfulDetailsViewV2.getMeasuredWidth());
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setAlpha(z16 ? Math.max(1.0f, f16 * 10) : Math.min(1.0f, f16 * 10));
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setAndMoveSeekValueText(finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109433t.getProgress());
    }

    public static final void i(FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2, int i16) {
        int width = finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109433t.getWidth();
        ImageView imageView = finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109439z;
        int width2 = width - imageView.getWidth();
        BothSidesSeekBar bothSidesSeekBar = finderLiveCameraOptBeautyPowerfulDetailsViewV2.f109433t;
        float max = ((i16 / bothSidesSeekBar.getMax()) * ((bothSidesSeekBar.getMeasuredWidth() - bothSidesSeekBar.getPaddingStart()) - bothSidesSeekBar.getPaddingEnd())) + bothSidesSeekBar.getThumbOffset();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#setAndMoveDefaultValueIcon progress:" + i16 + " translationX:" + max, null);
        float f16 = (float) width2;
        if (max > f16) {
            max = f16;
        }
        imageView.setTranslationX(max);
    }

    private final void setAndMoveDefaultValueIcon(int i16) {
        i(this, i16);
        this.f109433t.postDelayed(new p3(this, i16), 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAndMoveSeekValueText(int i16) {
        String strValueOf;
        vi0.i iVar = this.selectedEffect;
        boolean z16 = (iVar != null ? iVar.f382012j : 0) < 0;
        BothSidesSeekBar bothSidesSeekBar = this.f109433t;
        int iJ = j(i16, z16, bothSidesSeekBar.getMax());
        if (iJ > 0) {
            strValueOf = "+" + iJ;
        } else {
            strValueOf = String.valueOf(iJ);
        }
        TextView textView = this.A;
        textView.setText(strValueOf);
        int width = bothSidesSeekBar.getWidth() - textView.getWidth();
        float f16 = 2;
        float max = ((i16 / bothSidesSeekBar.getMax()) * ((bothSidesSeekBar.getMeasuredWidth() - bothSidesSeekBar.getPaddingStart()) - bothSidesSeekBar.getPaddingEnd())) - (Math.abs(bothSidesSeekBar.getThumb().getIntrinsicWidth() - textView.getWidth()) / f16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#setAndMoveSeekValueText progress:" + i16 + " translationX:" + max, null);
        float f17 = (float) width;
        if (max > f17) {
            max = f17;
        }
        float intrinsicWidth = (bothSidesSeekBar.getThumb().getIntrinsicWidth() - textView.getWidth()) / f16;
        if (max < intrinsicWidth) {
            max = intrinsicWidth;
        }
        textView.setTranslationX(max);
    }

    public final void c(boolean z16) {
        float f16 = z16 ? 1.0f : 0.0f;
        float f17 = z16 ? 0.0f : 1.0f;
        Animator animator = this.f109421e;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, f17);
        valueAnimatorOfFloat.addUpdateListener(new m3(this, z16));
        valueAnimatorOfFloat.addListener(new n3(f16, this, z16, f17));
        valueAnimatorOfFloat.setDuration(360L);
        valueAnimatorOfFloat.start();
        this.f109421e = valueAnimatorOfFloat;
    }

    public final void d(boolean z16) {
        kotlinx.coroutines.q2 q2Var = this.f109438y;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#hideSelf isAnimator=" + z16, null);
        Animator animator = this.f109421e;
        if (animator != null && animator.isRunning()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#hideSelf visibilityAnimator isRunning", null);
        } else if (z16) {
            c(true);
        } else {
            setAlpha(0.0f);
            setVisibility(8);
        }
    }

    public final boolean e(vi0.i iVar, Integer num) {
        if (num == null) {
            di5.l lVar = this.onRequestSeekByKey;
            num = lVar != null ? (Integer) lVar.invoke(iVar) : null;
        }
        di5.l lVar2 = this.onRequestDefaultSeekByKey;
        return num != null && (lVar2 != null ? ((Number) lVar2.invoke(iVar)).intValue() : -1) == num.intValue();
    }

    public final void f() {
        n82.b bVar;
        qb2.nc ncVar = qb2.nc.f334681a;
        tb2.e eVar = qb2.nc.E;
        kotlinx.coroutines.q2 q2VarD = null;
        if (eVar != null && (bVar = eVar.f363005i) != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            q2VarD = kotlinx.coroutines.l.d(bVar, kotlinx.coroutines.internal.b0.f293133a, null, new o3(this, null), 2, null);
        }
        this.f109438y = q2VarD;
    }

    public final void g() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#reload", null);
        setSelectedEffect(this.selectedEffect);
        h();
    }

    public final List<vi0.i> getEffectItems() {
        vi0.h hVarA;
        List list;
        ArrayList arrayList = new ArrayList();
        vi0.d0 d0Var = vi0.d0.f381965a;
        vi0.k kVar = vi0.d0.f381967c;
        if (kVar != null && (hVarA = kVar.a(qb2.d.f334249a.c())) != null && (list = hVarA.f381996g) != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public final di5.a getOnBackClick() {
        return this.onBackClick;
    }

    public final di5.a getOnRequestCheckIsDefault() {
        return this.onRequestCheckIsDefault;
    }

    public final di5.l getOnRequestDefaultSeekByKey() {
        return this.onRequestDefaultSeekByKey;
    }

    public final di5.a getOnRequestReset() {
        return this.onRequestReset;
    }

    public final di5.l getOnRequestSeekByKey() {
        return this.onRequestSeekByKey;
    }

    public final di5.p getOnSeekChanging() {
        return this.onSeekChanging;
    }

    public final di5.p getOnSeekDone() {
        return this.onSeekDone;
    }

    public final vi0.i getSelectedEffect() {
        return this.selectedEffect;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() {
        /*
            r11 = this;
            android.view.View r8 = r11.f109432s
            di5.a r0 = r11.onRequestCheckIsDefault
            r9 = 0
            if (r0 == 0) goto L15
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            if (r0 != r1) goto L15
            goto L16
        L15:
            r1 = r9
        L16:
            if (r1 == 0) goto L1c
            r0 = 1050253722(0x3e99999a, float:0.3)
            goto L1e
        L1c:
            r0 = 1065353216(0x3f800000, float:1.0)
        L1e:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.ThreadLocal r1 = je0.c.f279565a
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r10.add(r0)
            java.util.Collections.reverse(r10)
            java.lang.Object[] r1 = r10.toArray()
            java.lang.String r2 = "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2"
            java.lang.String r3 = "reloadResetTextLayout"
            java.lang.String r4 = "()V"
            java.lang.String r5 = "android/view/View_EXEC_"
            java.lang.String r6 = "setAlpha"
            java.lang.String r7 = "(F)V"
            r0 = r8
            ie0.a.d(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r0 = r10.get(r9)
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r8.setAlpha(r0)
            java.lang.String r1 = "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2"
            java.lang.String r2 = "reloadResetTextLayout"
            java.lang.String r3 = "()V"
            java.lang.String r4 = "android/view/View_EXEC_"
            java.lang.String r5 = "setAlpha"
            java.lang.String r6 = "(F)V"
            r0 = r8
            ie0.a.f(r0, r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptBeautyPowerfulDetailsViewV2.h():void");
    }

    public final int j(int i16, boolean z16, int i17) {
        Number numberValueOf;
        float f16 = i17;
        float f17 = f16 / 2.0f;
        if (z16) {
            float f18 = i16;
            numberValueOf = f18 < f17 ? Float.valueOf(((f18 / f17) * 100.0f) - 100.0f) : f18 > f17 ? Float.valueOf(((f18 - f17) / f17) * 100.0f) : 0;
        } else {
            numberValueOf = Float.valueOf((i16 / f16) * 100.0f);
        }
        return numberValueOf.intValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kotlinx.coroutines.q2 q2Var = this.f109438y;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    public final void setOnBackClick(di5.a aVar) {
        this.onBackClick = aVar;
    }

    public final void setOnRequestCheckIsDefault(di5.a aVar) {
        this.onRequestCheckIsDefault = aVar;
    }

    public final void setOnRequestDefaultSeekByKey(di5.l lVar) {
        this.onRequestDefaultSeekByKey = lVar;
    }

    public final void setOnRequestReset(di5.a aVar) {
        this.onRequestReset = aVar;
    }

    public final void setOnRequestSeekByKey(di5.l lVar) {
        this.onRequestSeekByKey = lVar;
    }

    public final void setOnSeekChanging(di5.p pVar) {
        this.onSeekChanging = pVar;
    }

    public final void setOnSeekDone(di5.p pVar) {
        this.onSeekDone = pVar;
    }

    public final void setSelectedEffect(vi0.i iVar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#selectedEffect set " + iVar, null);
        this.selectedEffect = iVar;
        this.f109420d.notifyDataSetChanged();
        this.A.setVisibility(0);
        kotlinx.coroutines.q2 q2Var = this.f109438y;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        f();
        vi0.i iVar2 = this.selectedEffect;
        if (iVar2 != null) {
            di5.l lVar = this.onRequestSeekByKey;
            BothSidesSeekBar bothSidesSeekBar = this.f109433t;
            int i16 = iVar2.f382012j;
            if (lVar != null) {
                int iIntValue = ((Number) lVar.invoke(iVar2)).intValue();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#selectedEffect set onRequestSeekByKey " + iIntValue, null);
                bothSidesSeekBar.setBothSidesMode(i16 < 0);
                boolean z16 = i16 < 0;
                float max = bothSidesSeekBar.getMax();
                float f16 = max / 2.0f;
                if (z16) {
                    float f17 = f16 / 100.0f;
                    if (iIntValue != 0) {
                        f16 += iIntValue * f17;
                    }
                } else {
                    f16 = (max / 100.0f) * iIntValue;
                }
                bothSidesSeekBar.setProgress((int) f16);
                setAndMoveSeekValueText(bothSidesSeekBar.getProgress());
            }
            di5.l lVar2 = this.onRequestDefaultSeekByKey;
            if (lVar2 != null) {
                int iIntValue2 = ((Number) lVar2.invoke(iVar2)).intValue();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#selectedEffect set onRequestDefaultSeekByKey " + iIntValue2, null);
                boolean z17 = i16 < 0;
                float max2 = bothSidesSeekBar.getMax();
                float f18 = max2 / 2.0f;
                if (z17) {
                    float f19 = f18 / 100.0f;
                    if (iIntValue2 != 0) {
                        f18 += iIntValue2 * f19;
                    }
                } else {
                    f18 = (max2 / 100.0f) * iIntValue2;
                }
                setAndMoveDefaultValueIcon((int) f18);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCameraOptBeautyPowerfulDetailsViewV2(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        f3 f3Var = new f3(this);
        this.f109420d = f3Var;
        View viewInflate = View.inflate(context, R.layout.aoe, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f109430q = viewInflate;
        this.f109439z = (ImageView) findViewById(R.id.epr);
        this.B = context.getSystemService("vibrator");
        this.C = (is4.a.B(context) / 2) - is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36520d1);
        d(false);
        View viewFindViewById = findViewById(R.id.eps);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.A = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.epv);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.f109434u = recyclerView;
        j3 j3Var = new j3(this);
        this.f109435v = j3Var;
        recyclerView.setLayoutManager(new LinearLayoutManager(viewInflate.getContext(), 0, false));
        recyclerView.setAdapter(j3Var);
        View viewFindViewById3 = findViewById(R.id.epo);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f109432s = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.epq);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        BothSidesSeekBar bothSidesSeekBar = (BothSidesSeekBar) viewFindViewById4;
        this.f109433t = bothSidesSeekBar;
        View viewFindViewById5 = findViewById(R.id.epp);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewFindViewById5;
        this.f109436w = recyclerView2;
        recyclerView2.setAdapter(f3Var);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        recyclerView2.setLayoutManager(linearLayoutManager);
        recyclerView2.f(new v2(linearLayoutManager, this));
        bothSidesSeekBar.setOnSeekBarChangeListener(new w2(this));
        View viewFindViewById6 = findViewById(R.id.epo);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f109431r = viewFindViewById6;
        vc4.c.f380935a.f(viewFindViewById6);
        md2.k4 k4Var = md2.k4.f304092a;
        md2.k4.b3(k4Var, viewFindViewById6, 0, 0, 6, null);
        viewFindViewById6.setOnClickListener(new z2(this, context));
        View viewFindViewById7 = findViewById(R.id.epm);
        viewFindViewById7.setOnClickListener(new a3(this));
        md2.k4.b3(k4Var, viewFindViewById7, 0, 0, 6, null);
        this.f109437x = new g4.u(context, new c3(this));
        viewInflate.setLongClickable(true);
        viewInflate.setOnTouchListener(new d3(this));
    }
}
