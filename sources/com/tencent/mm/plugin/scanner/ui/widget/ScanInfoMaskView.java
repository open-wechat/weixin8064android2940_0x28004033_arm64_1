package com.tencent.mm.plugin.scanner.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import fo3.q0;
import fo3.s0;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rB#\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\b\f\u0010\u0010J\u0010\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\u0007\u001a\u00020\u0003\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView;", "Landroid/widget/LinearLayout;", "", "Landroid/view/View;", "successMark", "Loh5/f0;", "setAnchorView", "getInfoLayout", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-scan_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ScanInfoMaskView extends LinearLayout {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f150367z = 0;

    /* renamed from: d, reason: collision with root package name */
    public View f150368d;

    /* renamed from: e, reason: collision with root package name */
    public View f150369e;

    /* renamed from: f, reason: collision with root package name */
    public View f150370f;

    /* renamed from: g, reason: collision with root package name */
    public View f150371g;

    /* renamed from: h, reason: collision with root package name */
    public View f150372h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f150373i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f150374m;

    /* renamed from: n, reason: collision with root package name */
    public final int[] f150375n;

    /* renamed from: o, reason: collision with root package name */
    public Animation f150376o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f150377p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f150378q;

    /* renamed from: r, reason: collision with root package name */
    public final int[] f150379r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f150380s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f150381t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f150382u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f150383v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f150384w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f150385x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f150386y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanInfoMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a(boolean z16) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator updateListener;
        this.f150381t = false;
        this.f150382u = true;
        setVisibility(0);
        View view = this.f150372h;
        if (view == null) {
            o.o("infoLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showInfoViewInternal", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showInfoViewInternal", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f150370f;
        if (view2 == null) {
            o.o("loadingLayout");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showInfoViewInternal", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showInfoViewInternal", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f150369e;
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showInfoViewInternal", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showInfoViewInternal", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (!z16) {
            setVisibility(0);
            View view4 = this.f150372h;
            if (view4 == null) {
                o.o("infoLayout");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList4);
            a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showInfoViewInternal", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view4.setAlpha(((Float) arrayList4.get(0)).floatValue());
            a.f(view4, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showInfoViewInternal", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            return;
        }
        View view5 = this.f150369e;
        if (view5 == null) {
            return;
        }
        float translationX = view5.getTranslationX();
        int[] iArr = this.f150379r;
        o.d(this.f150369e);
        float paddingLeft = (translationX - iArr[0]) + r7.getPaddingLeft();
        View view6 = this.f150369e;
        o.d(view6);
        float translationY = view6.getTranslationY() - iArr[1];
        o.d(this.f150369e);
        float paddingTop = translationY + r8.getPaddingTop();
        ImageView imageView = this.f150373i;
        if (imageView == null) {
            o.o("infoIcon");
            throw null;
        }
        imageView.setTranslationX(paddingLeft);
        ImageView imageView2 = this.f150373i;
        if (imageView2 == null) {
            o.o("infoIcon");
            throw null;
        }
        imageView2.setTranslationY(paddingTop);
        View view7 = this.f150372h;
        if (view7 == null) {
            o.o("infoLayout");
            throw null;
        }
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList5);
        a.d(view7, arrayList5.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showInfoViewWithAnimation", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view7.setAlpha(((Float) arrayList5.get(0)).floatValue());
        a.f(view7, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showInfoViewWithAnimation", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view8 = this.f150369e;
        o.d(view8);
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        a.d(view8, arrayList6.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showInfoViewWithAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view8.setVisibility(((Integer) arrayList6.get(0)).intValue());
        a.f(view8, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showInfoViewWithAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList7);
        a.d(view8, arrayList7.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showInfoViewWithAnimation", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view8.setAlpha(((Float) arrayList7.get(0)).floatValue());
        a.f(view8, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showInfoViewWithAnimation", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view8.setScaleX(1.0f);
        view8.setScaleY(1.0f);
        View view9 = this.f150369e;
        o.d(view9);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view9.animate();
        if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null) {
            return;
        }
        float f16 = iArr[1];
        o.d(this.f150369e);
        ViewPropertyAnimator viewPropertyAnimatorTranslationY = viewPropertyAnimatorAlpha.translationY(f16 - r4.getPaddingTop());
        if (viewPropertyAnimatorTranslationY != null) {
            float f17 = iArr[0];
            o.d(this.f150369e);
            ViewPropertyAnimator viewPropertyAnimatorTranslationX = viewPropertyAnimatorTranslationY.translationX(f17 - r3.getPaddingLeft());
            if (viewPropertyAnimatorTranslationX == null || (duration = viewPropertyAnimatorTranslationX.setDuration(300L)) == null || (listener = duration.setListener(null)) == null || (updateListener = listener.setUpdateListener(new s0(this, paddingLeft, paddingTop))) == null) {
                return;
            }
            updateListener.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r32) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.widget.ScanInfoMaskView.b(boolean):void");
    }

    public final View getInfoLayout() {
        View view = this.f150372h;
        if (view != null) {
            return view;
        }
        o.o("infoLayout");
        throw null;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        boolean z16 = this.f150380s;
        int[] iArr = this.f150379r;
        if (!z16) {
            ImageView imageView = this.f150373i;
            if (imageView == null) {
                o.o("infoIcon");
                throw null;
            }
            imageView.getLocationInWindow(iArr);
        }
        boolean z17 = this.f150377p;
        int[] iArr2 = this.f150375n;
        if (!z17) {
            View view = this.f150371g;
            if (view == null) {
                o.o("loadingIcon");
                throw null;
            }
            view.getLocationInWindow(iArr2);
        }
        int i18 = iArr[0];
        int i19 = iArr[1];
        int i26 = iArr2[0];
        int i27 = iArr2[1];
        if (iArr[0] != 0 || iArr[1] != 0) {
            this.f150380s = true;
            if (this.f150381t) {
                a(true);
            } else if (!this.f150382u) {
                View view2 = this.f150372h;
                if (view2 == null) {
                    o.o("infoLayout");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "onMeasure", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view2, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "onMeasure", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (iArr2[0] == 0 && iArr2[1] == 0) {
            return;
        }
        this.f150377p = true;
        if (this.f150383v) {
            b(this.f150384w);
            return;
        }
        if (this.f150385x) {
            return;
        }
        View view3 = this.f150370f;
        if (view3 == null) {
            o.o("loadingLayout");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "onMeasure", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view3, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "onMeasure", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void setAnchorView(View view) {
        this.f150369e = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanInfoMaskView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f150375n = new int[2];
        this.f150379r = new int[2];
        this.f150386y = true;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.box, this);
        View viewFindViewById = viewInflate.findViewById(R.id.m7j);
        o.f(viewFindViewById, "findViewById(...)");
        this.f150368d = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.m_j);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f150370f = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.m_i);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f150371g = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.m_x);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f150372h = viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.m_w);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f150373i = (ImageView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.m_y);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f150374m = (TextView) viewFindViewById6;
        View view = this.f150368d;
        if (view == null) {
            o.o("root");
            throw null;
        }
        view.setOnTouchListener(q0.f232459d);
        View view2 = this.f150372h;
        if (view2 == null) {
            o.o("infoLayout");
            throw null;
        }
        TextView textView = (TextView) view2.findViewById(R.id.f42998ma0);
        if (textView != null) {
            oj.o0(textView.getPaint(), 0.8f);
        }
        TextView textView2 = this.f150374m;
        if (textView2 != null) {
            oj.o0(textView2.getPaint(), 0.8f);
        } else {
            o.o("opButton");
            throw null;
        }
    }
}
