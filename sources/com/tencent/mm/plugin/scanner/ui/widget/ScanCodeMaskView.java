package com.tencent.mm.plugin.scanner.ui.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.api.BaseScanRequest;
import com.tencent.mm.plugin.scanner.model.m2;
import com.tencent.mm.plugin.scanner.view.BaseScanMaskView;
import com.tencent.mm.plugin.scanner.view.w0;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.qbar.ScanDecodeFrameData;
import fo3.h;
import fo3.i;
import fo3.j;
import fo3.k;
import fo3.l;
import fo3.m;
import fo3.p;
import fo3.s;
import fo3.t;
import fo3.v;
import go3.z2;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.n0;
import rd5.t0;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010@\u001a\u00020?\u0012\b\u0010B\u001a\u0004\u0018\u00010A\u00a2\u0006\u0004\bC\u0010DB#\b\u0016\u0012\u0006\u0010@\u001a\u00020?\u0012\b\u0010B\u001a\u0004\u0018\u00010A\u0012\u0006\u0010E\u001a\u00020\u0003\u00a2\u0006\u0004\bC\u0010FJ\b\u0010\u0004\u001a\u00020\u0003H\u0014J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010J\u0012\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016R\"\u0010\u001e\u001a\u00020\u00168\u0004@\u0004X\u0084.\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\"\u001a\u00020\u00168\u0004@\u0004X\u0084.\u00a2\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR2\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00160#j\b\u0012\u0004\u0012\u00020\u0016`$8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00102\u001a\u00020\u00038\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010:\u001a\u0004\u0018\u0001038\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010>\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b;\u0010-\u001a\u0004\b<\u0010/\"\u0004\b=\u00101\u00a8\u0006G"}, d2 = {"Lcom/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView;", "Lcom/tencent/mm/plugin/scanner/view/BaseScanMaskView;", "Lcom/tencent/mm/plugin/scanner/api/BaseScanRequest;", "", "getLayoutId", "", "visible", "Loh5/f0;", "setMyQrCodeButtonVisible", "Landroid/graphics/Rect;", "rect", "setAnimationRect", "bottomHeight", "setBottomExtraHeight", "needRotate", "setNeedRotate", "Lcom/tencent/mm/plugin/scanner/model/m2;", "successMarkClickListener", "setSuccessMarkClickListener", "Lcom/tencent/qbar/ScanDecodeFrameData;", "frameData", "setDecodeSuccessFrameData", "Landroid/view/View;", "getTargetSuccessMarkView", "x", "Landroid/view/View;", "getMyQrCodeButton", "()Landroid/view/View;", "setMyQrCodeButton", "(Landroid/view/View;)V", "myQrCodeButton", "y", "getIvMyQrCodeButton", "setIvMyQrCodeButton", "ivMyQrCodeButton", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "D", "Ljava/util/ArrayList;", "getSuccessMarkViewList", "()Ljava/util/ArrayList;", "setSuccessMarkViewList", "(Ljava/util/ArrayList;)V", "successMarkViewList", ExifInterface.LONGITUDE_EAST, "I", "getSuccessMarkViewSize", "()I", "setSuccessMarkViewSize", "(I)V", "successMarkViewSize", "Lcom/tencent/mm/plugin/scanner/view/w0;", "K", "Lcom/tencent/mm/plugin/scanner/view/w0;", "getSuccessAnimationListener", "()Lcom/tencent/mm/plugin/scanner/view/w0;", "setSuccessAnimationListener", "(Lcom/tencent/mm/plugin/scanner/view/w0;)V", "successAnimationListener", "y0", "getProductListBottomMarginDelta", "setProductListBottomMarginDelta", "productListBottomMarginDelta", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-scan_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class ScanCodeMaskView extends BaseScanMaskView<BaseScanRequest> {

    /* renamed from: l1 */
    public static final /* synthetic */ int f150347l1 = 0;
    public TextView A;
    public ImageView B;
    public Bitmap C;

    /* renamed from: D, reason: from kotlin metadata */
    public ArrayList successMarkViewList;

    /* renamed from: E */
    public int successMarkViewSize;
    public final int F;
    public int G;
    public final ValueAnimator H;
    public final ValueAnimator I;

    /* renamed from: J */
    public float f150348J;

    /* renamed from: K, reason: from kotlin metadata */
    public w0 successAnimationListener;
    public final Rect L;
    public boolean M;
    public boolean N;
    public int P;
    public m2 Q;
    public int R;
    public final e4 S;
    public ValueAnimator T;
    public final AccelerateInterpolator U;
    public final DecelerateInterpolator V;
    public int W;

    /* renamed from: p0 */
    public final PointF f150349p0;

    /* renamed from: w */
    public ImageView f150350w;

    /* renamed from: x, reason: from kotlin metadata */
    public View myQrCodeButton;

    /* renamed from: x0 */
    public boolean f150352x0;

    /* renamed from: y, reason: from kotlin metadata */
    public View ivMyQrCodeButton;

    /* renamed from: y0, reason: from kotlin metadata */
    public int productListBottomMarginDelta;

    /* renamed from: z */
    public View f150355z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanCodeMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void A(float f16, float f17, Interpolator interpolator, Animator.AnimatorListener animatorListener) {
        u();
        ValueAnimator valueAnimator = new ValueAnimator();
        this.T = valueAnimator;
        valueAnimator.setFloatValues(f16, f17);
        valueAnimator.setInterpolator(interpolator);
        valueAnimator.setDuration(300L);
        valueAnimator.addUpdateListener(new p(this));
        valueAnimator.addListener(animatorListener);
        valueAnimator.start();
    }

    public final void B(int i16) {
        TextView textView = this.A;
        if (textView == null) {
            o.o("multiCodeTips");
            throw null;
        }
        if (textView == null) {
            o.o("multiCodeTips");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            this.W = i16;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = a.b(getContext(), i16) + getMBottomExtraHeight();
        }
        textView.setLayoutParams(layoutParams);
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView, com.tencent.mm.plugin.scanner.view.b
    public void g(Animator.AnimatorListener animatorListener) {
        super.g(animatorListener);
        this.I.cancel();
        Bitmap bitmap = this.C;
        if (bitmap != null && !bitmap.isRecycled()) {
            Bitmap bitmap2 = this.C;
            o.d(bitmap2);
            bitmap2.recycle();
        }
        z2.a(this, 1.0f, 0.0f, 200L, new k(animatorListener, this));
    }

    public final View getIvMyQrCodeButton() {
        View view = this.ivMyQrCodeButton;
        if (view != null) {
            return view;
        }
        o.o("ivMyQrCodeButton");
        throw null;
    }

    public int getLayoutId() {
        return R.layout.bop;
    }

    public final View getMyQrCodeButton() {
        View view = this.myQrCodeButton;
        if (view != null) {
            return view;
        }
        o.o("myQrCodeButton");
        throw null;
    }

    public final int getProductListBottomMarginDelta() {
        return this.productListBottomMarginDelta;
    }

    public final w0 getSuccessAnimationListener() {
        return this.successAnimationListener;
    }

    public final ArrayList<View> getSuccessMarkViewList() {
        return this.successMarkViewList;
    }

    public final int getSuccessMarkViewSize() {
        return this.successMarkViewSize;
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public View getTargetSuccessMarkView() {
        return this.N ? (View) n0.Y(this.successMarkViewList, this.R) : (View) n0.Y(this.successMarkViewList, 0);
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void l() {
        this.I.cancel();
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void m(boolean z16) {
        super.m(z16);
        View myQrCodeButton = getMyQrCodeButton();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(myQrCodeButton, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "onPreviewReady", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        myQrCodeButton.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(myQrCodeButton, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "onPreviewReady", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        for (View view : this.successMarkViewList) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "onPreviewReady", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "onPreviewReady", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = this.A;
        if (textView == null) {
            o.o("multiCodeTips");
            throw null;
        }
        textView.setVisibility(8);
        View view2 = this.f150355z;
        if (view2 == null) {
            o.o("multiCodeBgMask");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "onPreviewReady", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "onPreviewReady", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ImageView imageView = this.B;
        if (imageView == null) {
            o.o("frameImage");
            throw null;
        }
        imageView.setVisibility(8);
        this.N = false;
        this.G = 0;
        this.successAnimationListener = null;
        if (!z16) {
            t(true);
            TextView scanTips = getScanTips();
            if (scanTips != null) {
                scanTips.setAlpha(1.0f);
            }
        }
        if (true ^ (this instanceof ScanCodeProductMergeMaskView)) {
            z2.a(this, 0.0f, 1.0f, 50L, null);
        }
        this.S.d();
        u();
        ValueAnimator valueAnimator = this.H;
        valueAnimator.removeAllListeners();
        valueAnimator.removeAllUpdateListeners();
        valueAnimator.cancel();
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void n() {
        ValueAnimator valueAnimator = this.I;
        valueAnimator.cancel();
        ImageView imageView = this.f150350w;
        if (imageView == null) {
            o.o("scanLineImageView");
            throw null;
        }
        imageView.setVisibility(0);
        valueAnimator.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:241:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x042c  */
    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(java.lang.Object r33, com.tencent.mm.plugin.scanner.view.w0 r34) {
        /*
            Method dump skipped, instructions count: 1650
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView.o(java.lang.Object, com.tencent.mm.plugin.scanner.view.w0):void");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (getMeasuredWidth() != 0 && getMeasuredWidth() != this.P) {
            this.P = getMeasuredWidth();
            w();
        }
        if (this.f150352x0) {
            PointF pointF = this.f150349p0;
            TextView textView = this.A;
            if (textView == null) {
                o.o("multiCodeTips");
                throw null;
            }
            pointF.x = textView.getX();
            TextView textView2 = this.A;
            if (textView2 != null) {
                pointF.y = textView2.getY();
            } else {
                o.o("multiCodeTips");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void p(boolean z16) {
        if (z16) {
            v();
        }
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void q(boolean z16) {
        if (z16) {
            v();
        }
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void r() {
        super.r();
        hashCode();
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView, com.tencent.mm.plugin.scanner.view.b
    public void release() {
        this.S.d();
        u();
        ValueAnimator valueAnimator = this.I;
        valueAnimator.removeAllListeners();
        valueAnimator.removeAllUpdateListeners();
        if (valueAnimator.isStarted() || valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
    }

    public final void setAnimationRect(Rect rect) {
        o.g(rect, "rect");
        Rect rect2 = this.L;
        rect2.set(rect);
        ImageView imageView = this.f150350w;
        ViewGroup.LayoutParams layoutParams = null;
        if (imageView == null) {
            o.o("scanLineImageView");
            throw null;
        }
        if (imageView == null) {
            o.o("scanLineImageView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        if (layoutParams2 != null) {
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = rect2.left;
            }
            layoutParams = layoutParams2;
        }
        imageView.setLayoutParams(layoutParams);
        this.I.setFloatValues(rect2.top, rect2.bottom);
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void setBottomExtraHeight(int i16) {
        super.setBottomExtraHeight(i16);
        View myQrCodeButton = getMyQrCodeButton();
        ViewGroup.LayoutParams layoutParams = getMyQrCodeButton().getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = a.b(getContext(), 16) + getMBottomExtraHeight();
        }
        myQrCodeButton.setLayoutParams(layoutParams);
        post(new t(this));
        B(120);
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void setDecodeSuccessFrameData(ScanDecodeFrameData scanDecodeFrameData) {
        super.setDecodeSuccessFrameData(scanDecodeFrameData);
        ((t0) t0.f344539d).g(new v(this, scanDecodeFrameData));
    }

    public final void setIvMyQrCodeButton(View view) {
        o.g(view, "<set-?>");
        this.ivMyQrCodeButton = view;
    }

    public final void setMyQrCodeButton(View view) {
        o.g(view, "<set-?>");
        this.myQrCodeButton = view;
    }

    public final void setMyQrCodeButtonVisible(boolean z16) {
        View myQrCodeButton = getMyQrCodeButton();
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(myQrCodeButton, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "setMyQrCodeButtonVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        myQrCodeButton.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(myQrCodeButton, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "setMyQrCodeButtonVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void setNeedRotate(boolean z16) {
        this.M = z16;
    }

    public final void setProductListBottomMarginDelta(int i16) {
        this.productListBottomMarginDelta = i16;
    }

    public final void setSuccessAnimationListener(w0 w0Var) {
        this.successAnimationListener = w0Var;
    }

    public final void setSuccessMarkClickListener(m2 successMarkClickListener) {
        o.g(successMarkClickListener, "successMarkClickListener");
        this.Q = successMarkClickListener;
    }

    public final void setSuccessMarkViewList(ArrayList<View> arrayList) {
        o.g(arrayList, "<set-?>");
        this.successMarkViewList = arrayList;
    }

    public final void setSuccessMarkViewSize(int i16) {
        this.successMarkViewSize = i16;
    }

    public final void u() {
        ValueAnimator valueAnimator = this.T;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.T;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator3 = this.T;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.T = null;
    }

    public final void v() {
        if (this.N) {
            View view = this.f150355z;
            if (view == null) {
                o.o("multiCodeBgMask");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "dismissMultiCodeView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "dismissMultiCodeView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            for (View view2 : this.successMarkViewList) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "dismissMultiCodeView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "dismissMultiCodeView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            this.S.d();
            u();
            TextView textView = this.A;
            if (textView == null) {
                o.o("multiCodeTips");
                throw null;
            }
            z2.a(textView, 1.0f, 0.0f, 200L, null);
        }
    }

    public final void w() {
        int measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        setAnimationRect(new Rect(0, (int) (0.15f * measuredHeight), measuredWidth, (int) (measuredHeight * 0.6f)));
    }

    public void x(View view) {
        o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.m_h);
        o.f(viewFindViewById, "findViewById(...)");
        this.f150350w = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.k3c);
        o.f(viewFindViewById2, "findViewById(...)");
        setMyQrCodeButton(viewFindViewById2);
        View viewFindViewById3 = view.findViewById(R.id.hmx);
        o.f(viewFindViewById3, "findViewById(...)");
        setIvMyQrCodeButton(viewFindViewById3);
        View viewFindViewById4 = view.findViewById(R.id.juk);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f150355z = viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.juo);
        o.f(viewFindViewById5, "findViewById(...)");
        this.A = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.gdq);
        o.f(viewFindViewById6, "findViewById(...)");
        this.B = (ImageView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.ma3);
        if (viewFindViewById7 != null) {
            this.successMarkViewList.clear();
            this.successMarkViewList.add(viewFindViewById7);
        }
        getMyQrCodeButton().setOnClickListener(new j(this));
        w();
        this.f150348J = 0.16f;
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        ValueAnimator valueAnimator = this.I;
        valueAnimator.setInterpolator(linearInterpolator);
        valueAnimator.setDuration(2500L);
        valueAnimator.addListener(new h(this));
        valueAnimator.addUpdateListener(new i(this));
        valueAnimator.setRepeatMode(1);
        valueAnimator.setRepeatCount(-1);
    }

    public final Bitmap y(Bitmap bitmap, int i16, int i17, int i18) {
        Bitmap bitmapCreateBitmap;
        if (bitmap == null) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCodeMaskView", "rotateAndScaleBitmap rotation: %d, targetWidth: %d, targetHeight: %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        Matrix matrix = new Matrix();
        matrix.postRotate(i16);
        boolean z16 = i16 % 180 != 0;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int height2 = z16 ? bitmap.getHeight() : bitmap.getWidth();
        int width2 = z16 ? bitmap.getWidth() : bitmap.getHeight();
        if (i17 != 0 && i18 != 0) {
            float f16 = height2;
            float f17 = width2;
            float f18 = (i17 * 1.0f) / i18;
            if ((f16 * 1.0f) / f17 > f18) {
                width = (int) (f18 * f17);
                height = width2;
            } else {
                height = (int) (f16 / f18);
                width = height2;
            }
        }
        int iMax = Math.max(0, (height2 - width) / 2);
        int iMax2 = Math.max(0, (width2 - height) / 2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCodeMaskView", "rotateAndScaleBitmap finalWidth: %d, finalHeight: %d, x: %d, y: %d", Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(iMax), Integer.valueOf(iMax2));
        if (z16) {
            je0.a aVar = new je0.a();
            ThreadLocal threadLocal = c.f279565a;
            aVar.c(Boolean.TRUE);
            aVar.c(matrix);
            aVar.c(Integer.valueOf(width));
            aVar.c(Integer.valueOf(height));
            aVar.c(Integer.valueOf(iMax));
            aVar.c(Integer.valueOf(iMax2));
            aVar.c(bitmap);
            Object obj = new Object();
            ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "rotateAndScaleBitmap", "(Landroid/graphics/Bitmap;III)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "rotateAndScaleBitmap", "(Landroid/graphics/Bitmap;III)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        } else {
            je0.a aVar2 = new je0.a();
            ThreadLocal threadLocal2 = c.f279565a;
            aVar2.c(Boolean.TRUE);
            aVar2.c(matrix);
            aVar2.c(Integer.valueOf(height));
            aVar2.c(Integer.valueOf(width));
            aVar2.c(Integer.valueOf(iMax2));
            aVar2.c(Integer.valueOf(iMax));
            aVar2.c(bitmap);
            Object obj2 = new Object();
            ie0.a.d(obj2, aVar2.b(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "rotateAndScaleBitmap", "(Landroid/graphics/Bitmap;III)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar2.a(0), ((Integer) aVar2.a(1)).intValue(), ((Integer) aVar2.a(2)).intValue(), ((Integer) aVar2.a(3)).intValue(), ((Integer) aVar2.a(4)).intValue(), (Matrix) aVar2.a(5), ((Boolean) aVar2.a(6)).booleanValue());
            ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView", "rotateAndScaleBitmap", "(Landroid/graphics/Bitmap;III)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        }
        o.d(bitmapCreateBitmap);
        if (!o.b(bitmapCreateBitmap, bitmap) && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    public final void z(long j16, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        boolean z16 = getMyQrCodeButton().getAlpha() == 1.0f;
        ValueAnimator valueAnimator = this.H;
        valueAnimator.removeAllUpdateListeners();
        valueAnimator.removeAllListeners();
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setDuration(j16);
        valueAnimator.addListener(new l(this));
        valueAnimator.addUpdateListener(new m(z16, this, animatorUpdateListener));
        valueAnimator.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanCodeMaskView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.successMarkViewList = new ArrayList();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.a9g);
        this.successMarkViewSize = dimensionPixelSize;
        this.F = (dimensionPixelSize - (getResources().getDimensionPixelSize(R.dimen.i_) * 2)) + (getResources().getDimensionPixelSize(R.dimen.j_) * 2);
        this.H = new ValueAnimator();
        this.I = new ValueAnimator();
        this.L = new Rect(0, 0, 0, 0);
        this.R = -1;
        this.S = new e4(Looper.getMainLooper(), (d4) new s(this), true);
        this.U = new AccelerateInterpolator(1.5f);
        this.V = new DecelerateInterpolator(1.5f);
        this.W = 120;
        this.f150349p0 = new PointF();
        this.f150352x0 = true;
        View viewInflate = LayoutInflater.from(context).inflate(getLayoutId(), (ViewGroup) this, true);
        o.d(viewInflate);
        x(viewInflate);
    }
}
