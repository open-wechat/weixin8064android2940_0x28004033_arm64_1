package com.tencent.mm.plugin.scanner.ui.scangoods.widget;

import an3.s;
import an3.u;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.media.g6;
import com.tencent.mm.plugin.scanner.api.BaseScanRequest;
import com.tencent.mm.plugin.scanner.api.ScanGoodsRequest;
import com.tencent.mm.plugin.scanner.model.j1;
import com.tencent.mm.plugin.scanner.model.l2;
import com.tencent.mm.plugin.scanner.model.q1;
import com.tencent.mm.plugin.scanner.model.r1;
import com.tencent.mm.plugin.scanner.model.s1;
import com.tencent.mm.plugin.scanner.view.BaseScanMaskView;
import com.tencent.mm.plugin.scanner.view.w0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.w6;
import de5.c;
import eo3.a0;
import eo3.b;
import eo3.e;
import eo3.g;
import eo3.g0;
import eo3.h0;
import eo3.j0;
import eo3.k;
import eo3.l;
import eo3.n;
import eo3.p;
import eo3.q;
import eo3.v;
import eo3.x;
import eo3.z;
import go3.z2;
import ie0.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n4.r;
import n4.t;
import rd5.t0;
import rd5.u0;
import tw4.e1;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u001b\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\b\u0019\u0010\u001aB#\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u00a2\u0006\u0004\b\u0019\u0010\u001dJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0003J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0012\u0010\u0014\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView;", "Lcom/tencent/mm/plugin/scanner/view/BaseScanMaskView;", "Lcom/tencent/mm/plugin/scanner/api/ScanGoodsRequest;", "Lan3/s;", "Lan3/u;", "Landroid/graphics/Point;", "getPreviewImageSize", "request", "Loh5/f0;", "setCustomTipsWording", "Landroid/graphics/Bitmap;", "bitmap", "setCustomBackgroundBitmap", "", "translationY", "setBackgroundTransY", "getBackgroundTransY", "setMarkViewTransY", "getMarkViewTransY", "getMarkViewHeight", "setScanRequest", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-scan_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ScanGoodsMaskView extends BaseScanMaskView<ScanGoodsRequest> implements s, u {

    /* renamed from: v1 */
    public static final /* synthetic */ int f150290v1 = 0;
    public ImageView A;
    public ImageView B;
    public ImageView C;
    public View D;
    public boolean E;
    public ImageView F;
    public ImageView G;
    public LinearLayout H;
    public LinearLayout I;

    /* renamed from: J */
    public ImageView f150291J;
    public TextView K;
    public final ArrayList L;
    public long M;
    public int N;
    public int P;
    public int Q;
    public final int R;
    public boolean S;
    public boolean T;
    public boolean U;
    public Bitmap V;
    public Bitmap W;

    /* renamed from: l1 */
    public final boolean f150292l1;

    /* renamed from: p0 */
    public w0 f150293p0;

    /* renamed from: p1 */
    public final boolean f150294p1;

    /* renamed from: q1 */
    public r3 f150295q1;

    /* renamed from: r1 */
    public Vibrator f150296r1;

    /* renamed from: s1 */
    public TimerTask f150297s1;

    /* renamed from: t1 */
    public c f150298t1;

    /* renamed from: u1 */
    public t f150299u1;

    /* renamed from: w */
    public ScanAnimationDotsView f150300w;

    /* renamed from: x */
    public View f150301x;

    /* renamed from: x0 */
    public final LinearInterpolator f150302x0;

    /* renamed from: y */
    public ImageView f150303y;

    /* renamed from: y0 */
    public final DecelerateInterpolator f150304y0;

    /* renamed from: z */
    public View f150305z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanGoodsMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final Point getPreviewImageSize() {
        Bitmap bitmap = this.W;
        if (bitmap != null) {
            o.d(bitmap);
            if (!bitmap.isRecycled()) {
                try {
                    o.d(this.W);
                    o.d(this.W);
                    float width = (r0.getWidth() * 1.0f) / r3.getHeight();
                    if (width < (getMeasuredWidth() * 1.0f) / getMeasuredHeight()) {
                        int measuredHeight = getMeasuredHeight();
                        return new Point((int) (width * measuredHeight), measuredHeight);
                    }
                    int measuredWidth = getMeasuredWidth();
                    return new Point(measuredWidth, (int) (measuredWidth / width));
                } catch (Exception e16) {
                    m2.n("MicroMsg.ScanGoodsMaskView", e16, "getPreviewImageSize exception", new Object[0]);
                    return new Point(0, 0);
                }
            }
        }
        return new Point(0, 0);
    }

    private final void setCustomBackgroundBitmap(Bitmap bitmap) {
        g0 g0Var = new g0(bitmap, this);
        if (this.N == 0 || this.P == 0) {
            this.L.add(g0Var);
        } else {
            g0Var.run();
        }
    }

    private final void setCustomTipsWording(ScanGoodsRequest scanGoodsRequest) {
        String str = scanGoodsRequest.f149335s;
        if (str == null || str.length() == 0) {
            TextView textView = this.K;
            if (textView != null) {
                textView.setText(getContext().getResources().getString(R.string.i9t));
                return;
            } else {
                o.o("customTipsWording");
                throw null;
            }
        }
        TextView textView2 = this.K;
        if (textView2 != null) {
            textView2.setText(scanGoodsRequest.f149335s);
        } else {
            o.o("customTipsWording");
            throw null;
        }
    }

    public static final void u(ScanGoodsMaskView scanGoodsMaskView, String str) {
        scanGoodsMaskView.getClass();
        Bitmap bitmapA = s1.f149694a.a(str);
        if (bitmapA == null || bitmapA.isRecycled()) {
            scanGoodsMaskView.y();
        } else {
            scanGoodsMaskView.setCustomBackgroundBitmap(bitmapA);
        }
    }

    @Override // an3.u
    public void a(int i16, float f16, float f17) {
    }

    @Override // an3.u
    public void b() {
    }

    @Override // an3.u
    public void c() {
    }

    @Override // an3.u
    public void d(int i16, float f16, float f17) {
        boolean z16;
        float fMax = Math.max(0.0f, Math.min(1.0f, f17));
        if (i16 == 1 || i16 == 2) {
            DecelerateInterpolator decelerateInterpolator = this.f150304y0;
            if (fMax >= 0.5f && i16 == 1) {
                z16 = this.S;
                float f18 = (fMax - 0.5f) / 0.5f;
                ImageView imageView = this.C;
                if (imageView == null) {
                    o.o("blurView");
                    throw null;
                }
                imageView.setAlpha(decelerateInterpolator.getInterpolation(f18));
                View view = this.f150301x;
                if (view == null) {
                    o.o("successMarkView");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(1.0f - f18));
                Collections.reverse(arrayList);
                a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "onDialogVerticalMoved", "(IFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                a.f(view, "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "onDialogVerticalMoved", "(IFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                ImageView imageView2 = this.B;
                if (imageView2 == null) {
                    o.o(g6.NAME);
                    throw null;
                }
                ImageView imageView3 = this.C;
                if (imageView3 == null) {
                    o.o("blurView");
                    throw null;
                }
                imageView2.setAlpha(1.0f - imageView3.getAlpha());
            } else if (i16 == 2) {
                z16 = this.S;
                ImageView imageView4 = this.C;
                if (imageView4 == null) {
                    o.o("blurView");
                    throw null;
                }
                imageView4.setAlpha(decelerateInterpolator.getInterpolation(fMax));
                View view2 = this.f150301x;
                if (view2 == null) {
                    o.o("successMarkView");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(1.0f - fMax));
                Collections.reverse(arrayList2);
                a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "onDialogVerticalMoved", "(IFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                a.f(view2, "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "onDialogVerticalMoved", "(IFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                ImageView imageView5 = this.B;
                if (imageView5 == null) {
                    o.o(g6.NAME);
                    throw null;
                }
                ImageView imageView6 = this.C;
                if (imageView6 == null) {
                    o.o("blurView");
                    throw null;
                }
                imageView5.setAlpha(1.0f - imageView6.getAlpha());
            } else {
                View view3 = this.f150301x;
                if (view3 == null) {
                    o.o("successMarkView");
                    throw null;
                }
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList3);
                a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "onDialogVerticalMoved", "(IFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
                a.f(view3, "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "onDialogVerticalMoved", "(IFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                ImageView imageView7 = this.B;
                if (imageView7 == null) {
                    o.o(g6.NAME);
                    throw null;
                }
                imageView7.setAlpha(1.0f);
                z16 = false;
            }
            View view4 = this.f150305z;
            if (view4 == null) {
                o.o("maskView");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Float.valueOf(0.5f));
            Collections.reverse(arrayList4);
            a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "onDialogVerticalMoved", "(IFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view4.setAlpha(((Float) arrayList4.get(0)).floatValue());
            a.f(view4, "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "onDialogVerticalMoved", "(IFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        } else {
            View view5 = this.f150305z;
            if (view5 == null) {
                o.o("maskView");
                throw null;
            }
            float fMax2 = Math.max(0.0f, Math.min(0.5f, 1.0f - fMax));
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList5.add(Float.valueOf(fMax2));
            Collections.reverse(arrayList5);
            a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "onDialogVerticalMoved", "(IFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view5.setAlpha(((Float) arrayList5.get(0)).floatValue());
            a.f(view5, "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "onDialogVerticalMoved", "(IFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            if (this.T) {
                if (this.U) {
                    float fMax3 = Math.max(0.0f, Math.min(1.0f, (f17 - 0.5f) / 0.5f));
                    ImageView imageView8 = this.B;
                    if (imageView8 == null) {
                        o.o(g6.NAME);
                        throw null;
                    }
                    imageView8.setAlpha(1.0f - fMax3);
                    ImageView imageView9 = this.B;
                    if (imageView9 == null) {
                        o.o(g6.NAME);
                        throw null;
                    }
                    imageView9.getAlpha();
                } else {
                    ImageView imageView10 = this.B;
                    if (imageView10 == null) {
                        o.o(g6.NAME);
                        throw null;
                    }
                    imageView10.setAlpha(1.0f);
                }
            }
            z16 = false;
        }
        ImageView imageView11 = this.C;
        if (imageView11 == null) {
            o.o("blurView");
            throw null;
        }
        imageView11.setVisibility(z16 ? 0 : 8);
        View view6 = this.f150305z;
        if (view6 == null) {
            o.o("maskView");
            throw null;
        }
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "onDialogVerticalMoved", "(IFF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        a.f(view6, "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "onDialogVerticalMoved", "(IFF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ImageView imageView12 = this.C;
        if (imageView12 == null) {
            o.o("blurView");
            throw null;
        }
        imageView12.getAlpha();
        View view7 = this.f150301x;
        if (view7 == null) {
            o.o("successMarkView");
            throw null;
        }
        view7.getAlpha();
        View view8 = this.f150305z;
        if (view8 == null) {
            o.o("maskView");
            throw null;
        }
        view8.getAlpha();
        ImageView imageView13 = this.B;
        if (imageView13 != null) {
            imageView13.getAlpha();
        } else {
            o.o(g6.NAME);
            throw null;
        }
    }

    @Override // an3.u
    public void e() {
    }

    @Override // an3.u
    public void f() {
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView, com.tencent.mm.plugin.scanner.view.b
    public void g(Animator.AnimatorListener animatorListener) {
        super.g(animatorListener);
        w();
        z2.a(this, 1.0f, 0.0f, 200L, animatorListener);
    }

    @Override // an3.s
    public float getBackgroundTransY() {
        View view = this.D;
        if (view != null) {
            return view.getTranslationY();
        }
        return 0.0f;
    }

    @Override // an3.s
    public float getMarkViewHeight() {
        return this.Q;
    }

    @Override // an3.s
    public float getMarkViewTransY() {
        View view = this.f150301x;
        if (view != null) {
            return view.getTranslationY();
        }
        o.o("successMarkView");
        throw null;
    }

    @Override // an3.u
    public void h() {
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void i(View view) {
        this.D = view;
        getMScanSource();
        if (view instanceof TextureView) {
            if (getMScanSource() == 1) {
                ((t0) t0.f344539d).g(new j0(this, (TextureView) view));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0081  */
    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(boolean r9) {
        /*
            r8 = this;
            super.m(r9)
            eo3.y r0 = new eo3.y
            r0.<init>(r8, r9)
            android.widget.ImageView r9 = r8.C
            java.lang.String r1 = "blurView"
            r2 = 0
            if (r9 == 0) goto Lc3
            int r9 = r9.getVisibility()
            java.lang.String r3 = "bottomBlurView"
            java.lang.String r4 = "previewImage"
            if (r9 == 0) goto L3b
            android.widget.ImageView r9 = r8.B
            if (r9 == 0) goto L37
            int r9 = r9.getVisibility()
            if (r9 == 0) goto L3b
            android.widget.ImageView r9 = r8.A
            if (r9 == 0) goto L33
            int r9 = r9.getVisibility()
            if (r9 != 0) goto L2e
            goto L3b
        L2e:
            r0.invoke()
            goto Lb6
        L33:
            kotlin.jvm.internal.o.o(r3)
            throw r2
        L37:
            kotlin.jvm.internal.o.o(r4)
            throw r2
        L3b:
            android.widget.ImageView r9 = r8.B
            if (r9 == 0) goto Lbf
            float r9 = r9.getAlpha()
            r5 = 1065353216(0x3f800000, float:1.0)
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            r6 = 1
            r7 = 0
            if (r9 != 0) goto L4d
            r9 = r6
            goto L4e
        L4d:
            r9 = r7
        L4e:
            if (r9 == 0) goto L60
            android.widget.ImageView r9 = r8.B
            if (r9 == 0) goto L5c
            int r9 = r9.getVisibility()
            if (r9 != 0) goto L60
            r9 = r6
            goto L61
        L5c:
            kotlin.jvm.internal.o.o(r4)
            throw r2
        L60:
            r9 = r7
        L61:
            android.widget.ImageView r4 = r8.A
            if (r4 == 0) goto Lbb
            float r4 = r4.getAlpha()
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L6f
            r4 = r6
            goto L70
        L6f:
            r4 = r7
        L70:
            if (r4 == 0) goto L81
            android.widget.ImageView r4 = r8.A
            if (r4 == 0) goto L7d
            int r3 = r4.getVisibility()
            if (r3 != 0) goto L81
            goto L82
        L7d:
            kotlin.jvm.internal.o.o(r3)
            throw r2
        L81:
            r6 = r7
        L82:
            android.widget.ImageView r3 = r8.C
            if (r3 == 0) goto Lb7
            android.view.ViewPropertyAnimator r1 = r3.animate()
            if (r1 == 0) goto Lb6
            r2 = 0
            android.view.ViewPropertyAnimator r1 = r1.alpha(r2)
            if (r1 == 0) goto Lb6
            r2 = 300(0x12c, double:1.48E-321)
            android.view.ViewPropertyAnimator r1 = r1.setDuration(r2)
            if (r1 == 0) goto Lb6
            android.view.animation.LinearInterpolator r2 = r8.f150302x0
            android.view.ViewPropertyAnimator r1 = r1.setInterpolator(r2)
            if (r1 == 0) goto Lb6
            eo3.r r2 = new eo3.r
            r2.<init>(r0)
            android.view.ViewPropertyAnimator r0 = r1.setListener(r2)
            if (r0 == 0) goto Lb6
            eo3.s r1 = new eo3.s
            r1.<init>(r8, r9, r6)
            r0.setUpdateListener(r1)
        Lb6:
            return
        Lb7:
            kotlin.jvm.internal.o.o(r1)
            throw r2
        Lbb:
            kotlin.jvm.internal.o.o(r3)
            throw r2
        Lbf:
            kotlin.jvm.internal.o.o(r4)
            throw r2
        Lc3:
            kotlin.jvm.internal.o.o(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView.m(boolean):void");
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void o(Object data, w0 w0Var) {
        PointF pointF;
        o.g(data, "data");
        m2.j("MicroMsg.ScanGoodsMaskView", "onScanSuccess", null);
        this.f150293p0 = w0Var;
        if (data instanceof j1) {
            j1 j1Var = (j1) data;
            v(false);
            ImageView imageView = this.G;
            if (imageView == null) {
                o.o("customSuccessView");
                throw null;
            }
            imageView.setVisibility(this.E ? 0 : 8);
            ImageView imageView2 = this.f150303y;
            if (imageView2 == null) {
                o.o("successDecorationView");
                throw null;
            }
            imageView2.setVisibility(this.E ? 0 : 8);
            w();
            float f16 = j1Var.f149626b;
            float f17 = j1Var.f149627c;
            if (getMScanSource() == 1) {
                pointF = new PointF(f16 * getMeasuredWidth(), f17 * getMeasuredHeight());
            } else {
                Point previewImageSize = getPreviewImageSize();
                pointF = new PointF(((getMeasuredWidth() - previewImageSize.x) / 2) + (previewImageSize.x * f16), ((getMeasuredHeight() - previewImageSize.y) / 2) + (previewImageSize.y * f17));
            }
            View view = this.f150301x;
            if (view == null) {
                o.o("successMarkView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "showSuccessView", "(Lcom/tencent/mm/plugin/scanner/model/ScanGoodsRemoteResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "showSuccessView", "(Lcom/tencent/mm/plugin/scanner/model/ScanGoodsRemoteResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setPivotX(this.Q / 2.0f);
            view.setPivotY(this.Q / 2.0f);
            view.setTranslationX(pointF.x - (this.Q / 2));
            view.setTranslationY(pointF.y - (this.Q / 2));
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
            if (this.E) {
                View view2 = this.f150301x;
                if (view2 == null) {
                    o.o("successMarkView");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList2);
                a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanAnimationHelper", "animateCustomSuccessView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                a.f(view2, "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanAnimationHelper", "animateCustomSuccessView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                t tVar = new t(view2, r.f308616m, 1.0f);
                tVar.f308633s.b(200.0f);
                tVar.f308633s.a(0.5f);
                tVar.f308623b = 0.0f;
                tVar.f308624c = true;
                t tVar2 = new t(view2, r.f308617n, 1.0f);
                tVar2.f308633s.b(200.0f);
                tVar2.f308633s.a(0.5f);
                tVar2.f308623b = 0.0f;
                tVar2.f308624c = true;
                tVar.d();
                tVar2.d();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(15.0f, 0.0f);
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new l(view2));
                valueAnimatorOfFloat.start();
                ImageView imageView3 = this.f150303y;
                if (imageView3 == null) {
                    o.o("successDecorationView");
                    throw null;
                }
                imageView3.setVisibility(0);
                int i16 = this.R;
                float f18 = i16 / 2.0f;
                imageView3.setPivotX(f18);
                imageView3.setPivotY(f18);
                float f19 = i16 / 2;
                imageView3.setTranslationX(pointF.x - f19);
                imageView3.setTranslationY(pointF.y - f19);
                imageView3.setScaleX(0.5f);
                imageView3.setScaleY(0.5f);
                imageView3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L).setInterpolator(new LinearInterpolator()).setListener(new p(this)).setUpdateListener(new q(this)).start();
            } else {
                View view3 = this.f150301x;
                if (view3 == null) {
                    o.o("successMarkView");
                    throw null;
                }
                n.a(view3, this.f150293p0);
            }
            View view4 = this.f150305z;
            if (view4 == null) {
                o.o("maskView");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList3);
            a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "showSuccessView", "(Lcom/tencent/mm/plugin/scanner/model/ScanGoodsRemoteResult;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view4.setAlpha(((Float) arrayList3.get(0)).floatValue());
            a.f(view4, "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "showSuccessView", "(Lcom/tencent/mm/plugin/scanner/model/ScanGoodsRemoteResult;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "showSuccessView", "(Lcom/tencent/mm/plugin/scanner/model/ScanGoodsRemoteResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(view4, "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView", "showSuccessView", "(Lcom/tencent/mm/plugin/scanner/model/ScanGoodsRemoteResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ImageView imageView4 = this.C;
            if (imageView4 == null) {
                o.o("blurView");
                throw null;
            }
            imageView4.setVisibility(8);
            t(false);
            TextView scanTips = getScanTips();
            if (scanTips != null) {
                scanTips.setAlpha(1.0f);
            }
        }
        if (this.f150292l1) {
            ((t0) t0.f344539d).g(new z(this));
        }
        if (this.f150294p1) {
            postDelayed(new a0(this), 100L);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.N = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.P = measuredHeight;
        if (this.N == 0 || measuredHeight == 0) {
            return;
        }
        ArrayList arrayList = this.L;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        arrayList.clear();
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void r() {
        super.r();
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView, com.tencent.mm.plugin.scanner.view.b
    public void release() {
        ScanAnimationDotsView scanAnimationDotsView = this.f150300w;
        if (scanAnimationDotsView == null) {
            o.o("animationDotsView");
            throw null;
        }
        g gVar = scanAnimationDotsView.f150287d;
        if (gVar != null) {
            ((b) gVar).stopAnimation();
            ArrayList arrayList = b.f222484o;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                k kVar = (k) ((e) it.next());
                kVar.f222518i = 0;
                kVar.f222519j.clear();
            }
            arrayList.clear();
        }
        s1 s1Var = s1.f149694a;
        long j16 = this.M;
        HashMap map = s1.f149696c;
        ScanGoodsRequest scanGoodsRequest = (ScanGoodsRequest) map.get(Long.valueOf(j16));
        map.remove(Long.valueOf(j16));
        s1.f149695b.remove(Long.valueOf(j16));
        if (scanGoodsRequest != null) {
            String str = String.format("deco:%s,succ:%s,tips:%s", Arrays.copyOf(new Object[]{scanGoodsRequest.f149332p, scanGoodsRequest.f149333q, scanGoodsRequest.f149334r}, 3));
            o.f(str, "format(...)");
            s1.f149698e.put(str, Boolean.TRUE);
            u0 u0Var = t0.f344539d;
            r1 r1Var = new r1(str, scanGoodsRequest);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.w(r1Var, 10000L, "ScanResourceTag");
        }
        w();
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void s(boolean z16, DialogInterface.OnCancelListener onCancelListener) {
        if (z16) {
            r3 r3Var = this.f150295q1;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            this.f150295q1 = e1.P(getContext(), "", getResources().getString(R.string.i_q), false, true, onCancelListener);
            return;
        }
        r3 r3Var2 = this.f150295q1;
        if (r3Var2 != null) {
            r3Var2.dismiss();
        }
    }

    @Override // an3.s
    public void setBackgroundTransY(float f16) {
        View view = this.D;
        if (view != null) {
            view.setTranslationY(f16);
        }
        ImageView imageView = this.C;
        if (imageView == null) {
            o.o("blurView");
            throw null;
        }
        imageView.setTranslationY(f16);
        ImageView imageView2 = this.B;
        if (imageView2 == null) {
            o.o(g6.NAME);
            throw null;
        }
        imageView2.setTranslationY(f16);
        ImageView imageView3 = this.A;
        if (imageView3 != null) {
            imageView3.setTranslationY(f16);
        } else {
            o.o("bottomBlurView");
            throw null;
        }
    }

    @Override // an3.s
    public void setMarkViewTransY(float f16) {
        View view = this.f150301x;
        if (view != null) {
            view.setTranslationY(f16);
        } else {
            o.o("successMarkView");
            throw null;
        }
    }

    public final void v(boolean z16) {
        ScanAnimationDotsView scanAnimationDotsView = this.f150300w;
        if (scanAnimationDotsView == null) {
            o.o("animationDotsView");
            throw null;
        }
        scanAnimationDotsView.setVisibility(z16 ? 0 : 8);
        if (z16) {
            ScanAnimationDotsView scanAnimationDotsView2 = this.f150300w;
            if (scanAnimationDotsView2 != null) {
                scanAnimationDotsView2.startAnimation();
                return;
            } else {
                o.o("animationDotsView");
                throw null;
            }
        }
        ScanAnimationDotsView scanAnimationDotsView3 = this.f150300w;
        if (scanAnimationDotsView3 != null) {
            scanAnimationDotsView3.stopAnimation();
        } else {
            o.o("animationDotsView");
            throw null;
        }
    }

    public final void w() {
        try {
            t tVar = this.f150299u1;
            if (tVar != null) {
                tVar.c();
            }
            TimerTask timerTask = this.f150297s1;
            if (timerTask != null) {
                timerTask.cancel();
            }
            c cVar = this.f150298t1;
            if (cVar != null) {
                cVar.cancel(false);
            }
        } catch (Exception unused) {
        }
    }

    public final void x(Bitmap bitmap) {
        z();
        if (bitmap != null && !bitmap.isRecycled()) {
            m2.j("MicroMsg.ScanGoodsMaskView", "updatePreview bitmap width: %d, height: %d, showPreviewImage: %b, animateShowPreviewImage: %b", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), Boolean.valueOf(this.T), Boolean.valueOf(this.U));
            this.W = bitmap;
            ImageView imageView = this.B;
            if (imageView == null) {
                o.o(g6.NAME);
                throw null;
            }
            imageView.setImageBitmap(bitmap);
            if (this.T) {
                ImageView imageView2 = this.B;
                if (imageView2 == null) {
                    o.o(g6.NAME);
                    throw null;
                }
                imageView2.setVisibility(0);
                if (this.U) {
                    ImageView imageView3 = this.B;
                    if (imageView3 == null) {
                        o.o(g6.NAME);
                        throw null;
                    }
                    imageView3.setAlpha(0.0f);
                } else {
                    ImageView imageView4 = this.B;
                    if (imageView4 == null) {
                        o.o(g6.NAME);
                        throw null;
                    }
                    imageView4.setAlpha(1.0f);
                }
            } else {
                ImageView imageView5 = this.B;
                if (imageView5 == null) {
                    o.o(g6.NAME);
                    throw null;
                }
                imageView5.setVisibility(8);
            }
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        m2.j("MicroMsg.ScanGoodsMaskView", "setPreviewBitmap width: %d, height: %d", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        new v(this, bitmap, false).invoke();
    }

    public final void y() {
        m2.e("MicroMsg.ScanGoodsMaskView", "onShowCustomViewFailed", null);
        this.E = false;
        LinearLayout linearLayout = this.I;
        if (linearLayout == null) {
            o.o("customTipsImageContainer");
            throw null;
        }
        linearLayout.setVisibility(8);
        ImageView imageView = this.F;
        if (imageView == null) {
            o.o("customMaskView");
            throw null;
        }
        imageView.setVisibility(8);
        ImageView imageView2 = this.F;
        if (imageView2 == null) {
            o.o("customMaskView");
            throw null;
        }
        imageView2.setImageBitmap(null);
        if (getRequest() instanceof ScanGoodsRequest) {
            BaseScanRequest request = getRequest();
            o.e(request, "null cannot be cast to non-null type com.tencent.mm.plugin.scanner.api.ScanGoodsRequest");
            l2 l2Var = l2.f149650a;
            if (((ScanGoodsRequest) request).f149329m == 5) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 110);
            }
        }
    }

    public final void z() {
        Bitmap bitmap = this.V;
        if (bitmap != null) {
            o.d(bitmap);
            if (bitmap.isRecycled()) {
                return;
            }
            Bitmap bitmap2 = this.V;
            o.d(bitmap2);
            bitmap2.recycle();
            this.V = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanGoodsMaskView(Context context, AttributeSet attributeSet, int i16) {
        Object systemService;
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.L = new ArrayList();
        this.Q = getResources().getDimensionPixelSize(R.dimen.a9f);
        this.R = getResources().getDimensionPixelSize(R.dimen.a9a);
        this.f150302x0 = new LinearInterpolator();
        this.f150304y0 = new DecelerateInterpolator();
        this.f150292l1 = true;
        this.f150294p1 = true;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bou, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.m_a);
        o.f(viewFindViewById, "findViewById(...)");
        this.f150300w = (ScanAnimationDotsView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.ma3);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f150301x = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.l3s);
        o.f(viewFindViewById3, "findViewById(...)");
        this.A = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.l3r);
        o.f(viewFindViewById4, "findViewById(...)");
        this.C = (ImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.jcb);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f150305z = viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.l44);
        o.f(viewFindViewById6, "findViewById(...)");
        this.B = (ImageView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.cox);
        o.f(viewFindViewById7, "findViewById(...)");
        this.F = (ImageView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.cpd);
        o.f(viewFindViewById8, "findViewById(...)");
        this.G = (ImageView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.nro);
        o.f(viewFindViewById9, "findViewById(...)");
        this.f150303y = (ImageView) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R.id.cp2);
        o.f(viewFindViewById10, "findViewById(...)");
        this.H = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R.id.cp4);
        o.f(viewFindViewById11, "findViewById(...)");
        this.I = (LinearLayout) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R.id.cp3);
        o.f(viewFindViewById12, "findViewById(...)");
        this.f150291J = (ImageView) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R.id.cp5);
        o.f(viewFindViewById13, "findViewById(...)");
        this.K = (TextView) viewFindViewById13;
        if (this.f150296r1 == null && (systemService = context.getSystemService("vibrator")) != null) {
            this.f150296r1 = (Vibrator) systemService;
        }
        LinearLayout linearLayout = this.H;
        ViewGroup.LayoutParams layoutParams = null;
        if (linearLayout == null) {
            o.o("customTipsContainer");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
        if (layoutParams2 != null) {
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = is4.a.b(context, 154) + getMBottomExtraHeight();
            }
            layoutParams = layoutParams2;
        }
        linearLayout.setLayoutParams(layoutParams);
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void setScanRequest(ScanGoodsRequest scanGoodsRequest) {
        long j16;
        super.setScanRequest((ScanGoodsMaskView) scanGoodsRequest);
        if (scanGoodsRequest == null) {
            return;
        }
        if (!(w6.k(scanGoodsRequest.f149332p) && w6.k(scanGoodsRequest.f149333q) && w6.k(scanGoodsRequest.f149334r))) {
            m2.s("MicroMsg.ScanGoodsMaskView", "setScanRequest request is not valid and ignore", null);
            l2 l2Var = l2.f149650a;
            if (scanGoodsRequest.f149329m == 5) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 109);
                return;
            }
            return;
        }
        LinearLayout linearLayout = this.H;
        if (linearLayout == null) {
            o.o("customTipsContainer");
            throw null;
        }
        linearLayout.setVisibility(0);
        setCustomTipsWording(scanGoodsRequest);
        s1 s1Var = s1.f149694a;
        h0 h0Var = new h0(this, scanGoodsRequest);
        if (w6.k(scanGoodsRequest.f149332p) && w6.k(scanGoodsRequest.f149333q) && w6.k(scanGoodsRequest.f149334r)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            m2.j("MicroMsg.ScanGoodsResourceManager", "loadResource requestId: %d", Long.valueOf(jCurrentTimeMillis));
            s1.f149695b.put(Long.valueOf(jCurrentTimeMillis), h0Var);
            s1.f149696c.put(Long.valueOf(jCurrentTimeMillis), scanGoodsRequest);
            ((t0) t0.f344539d).b(new q1(scanGoodsRequest, jCurrentTimeMillis), "ScanResourceTag");
            j16 = jCurrentTimeMillis;
        } else {
            m2.e("MicroMsg.ScanGoodsResourceManager", "prepare request not valid", null);
            j16 = -1;
        }
        this.M = j16;
        if (scanGoodsRequest.f149338v) {
            scanGoodsRequest.f149338v = false;
            this.f150297s1 = new x(this);
            u0 u0Var = t0.f344539d;
            TimerTask timerTask = this.f150297s1;
            o.d(timerTask);
            this.f150298t1 = ((t0) u0Var).j(timerTask, 15000L);
        }
    }
}
