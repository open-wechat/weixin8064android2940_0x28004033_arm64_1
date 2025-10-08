package tb4;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout;
import com.tencent.mm.plugin.vlog.ui.widget.MultiEditCropLayout;
import com.tencent.mm.plugin.vlog.ui.widget.MultiEditCropOperationLayout;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.cropview.CropLayout;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class k0 extends ki3.a implements View.OnClickListener {
    public boolean A;
    public final cj3.o B;
    public final c0 C;
    public c0 D;
    public long E;
    public final x2 F;
    public b3 G;
    public int H;
    public final com.tencent.mm.plugin.vlog.model.c0 I;

    /* renamed from: J */
    public long f363147J;

    /* renamed from: f */
    public final MultiEditCropLayout f363148f;

    /* renamed from: g */
    public final MultiEditCropOperationLayout f363149g;

    /* renamed from: h */
    public final Context f363150h;

    /* renamed from: i */
    public final ViewGroup f363151i;

    /* renamed from: m */
    public VideoCompositionPlayView f363152m;

    /* renamed from: n */
    public com.tencent.mm.plugin.vlog.model.h1 f363153n;

    /* renamed from: o */
    public final RectF f363154o;

    /* renamed from: p */
    public final LinkedList f363155p;

    /* renamed from: q */
    public final bc4.a f363156q;

    /* renamed from: r */
    public j55.h f363157r;

    /* renamed from: s */
    public long f363158s;

    /* renamed from: t */
    public long f363159t;

    /* renamed from: u */
    public final RectF f363160u;

    /* renamed from: v */
    public com.tencent.mm.plugin.vlog.model.u0 f363161v;

    /* renamed from: w */
    public int f363162w;

    /* renamed from: x */
    public final TextView f363163x;

    /* renamed from: y */
    public String f363164y;

    /* renamed from: z */
    public final Rect f363165z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(MultiEditCropLayout layout, MultiEditCropOperationLayout operationLayout, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(operationLayout, "operationLayout");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363148f = layout;
        this.f363149g = operationLayout;
        this.f363150h = layout.getContext();
        ViewParent parent = layout.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        this.f363151i = viewGroup;
        this.f363154o = new RectF();
        this.f363155p = new LinkedList();
        this.f363156q = new bc4.a();
        this.f363159t = -1L;
        this.f363160u = new RectF();
        this.f363163x = new TextView(viewGroup.getContext());
        this.f363164y = "";
        this.f363165z = new Rect();
        this.B = cj3.o.f24218e;
        this.C = new j0(this, status);
        this.H = -1;
        this.I = new com.tencent.mm.plugin.vlog.model.c0();
        layout.setHasBorder(false);
        layout.setEnableScale(true);
        layout.setEnableFling(true);
        layout.setEnableTouch(true);
        layout.setEnableOverScroll(false);
        layout.setBackgroundColor(0);
        x2 x2Var = new x2(new y(this, status));
        this.F = x2Var;
        L(x2Var);
        operationLayout.showGridLine = false;
        operationLayout.setVisibility(8);
        operationLayout.setBlockOutsideTouch(true);
    }

    public static /* synthetic */ void K(k0 k0Var, boolean z16, boolean z17, boolean z18, long j16, int i16, Object obj) throws Resources.NotFoundException {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        if ((i16 & 4) != 0) {
            z18 = false;
        }
        if ((i16 & 8) != 0) {
            j16 = -1;
        }
        k0Var.J(z16, z17, z18, j16);
    }

    public final void A() {
        if (this.f363152m == null) {
            Context context = this.f363150h;
            kotlin.jvm.internal.o.f(context, "context");
            VideoCompositionPlayView videoCompositionPlayView = new VideoCompositionPlayView(context);
            this.f363152m = videoCompositionPlayView;
            videoCompositionPlayView.setPlayerCallback(new d0(this));
            VideoCompositionPlayView videoCompositionPlayView2 = this.f363152m;
            if (videoCompositionPlayView2 != null) {
                videoCompositionPlayView2.setPlayerProfileCallback(new e0(this));
            }
        }
    }

    public final void B() {
        VideoCompositionPlayView videoCompositionPlayView = this.f363152m;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.e();
        }
    }

    public final Rect C() {
        Rect rect;
        b3 b3Var = this.G;
        if (b3Var != null) {
            x2 x2Var = (x2) b3Var;
            rect = new Rect();
            ((y) x2Var.f363351d).f363365a.f363148f.getVisibilityRect().round(rect);
            RectF rectF = x2Var.f363356i;
            rect.offset(-((int) rectF.left), -((int) rectF.top));
        } else {
            rect = null;
        }
        if (rect != null) {
            return rect;
        }
        MultiEditCropLayout multiEditCropLayout = this.f363148f;
        Rect contentRect = multiEditCropLayout.getContentRect();
        RectF visibilityRect = multiEditCropLayout.getVisibilityRect();
        Rect rect2 = new Rect();
        visibilityRect.round(rect2);
        float fWidth = (contentRect.width() * 1.0f) / multiEditCropLayout.getContentOriginalRect().width();
        return new Rect((int) ((rect2.left - contentRect.left) / fWidth), (int) ((rect2.top - contentRect.top) / fWidth), (int) ((rect2.width() + r0) / fWidth), (int) ((rect2.height() + r4) / fWidth));
    }

    public final com.tencent.mm.plugin.vlog.model.y D(String path) {
        LinkedList linkedList;
        Object next;
        com.tencent.mm.plugin.vlog.model.y yVar;
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.plugin.vlog.model.u0 u0Var = this.f363161v;
        if (u0Var != null && (linkedList = u0Var.f165661g) != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((com.tencent.mm.plugin.vlog.model.i1) next).f165545a, path)) {
                    break;
                }
            }
            com.tencent.mm.plugin.vlog.model.i1 i1Var = (com.tencent.mm.plugin.vlog.model.i1) next;
            if (i1Var != null && (yVar = i1Var.f165553i) != null) {
                return yVar;
            }
        }
        return new com.tencent.mm.plugin.vlog.model.y();
    }

    public final RectF E() {
        return this.f363154o;
    }

    public final void F() {
        this.f363149g.setVisibility(8);
    }

    public final void G() {
        this.f363149g.setVisibility(0);
    }

    public final com.tencent.mm.plugin.vlog.model.y H(s65.v2 drawingView, String mediaPath, boolean z16) throws Resources.NotFoundException {
        com.tencent.mm.plugin.vlog.model.i1 i1Var;
        LinkedList linkedList;
        Object next;
        kotlin.jvm.internal.o.g(drawingView, "drawingView");
        kotlin.jvm.internal.o.g(mediaPath, "mediaPath");
        this.G = null;
        com.tencent.mm.plugin.vlog.model.u0 u0Var = this.f363161v;
        if (u0Var == null || (linkedList = u0Var.f165661g) == null) {
            i1Var = null;
        } else {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((com.tencent.mm.plugin.vlog.model.i1) next).f165545a, mediaPath)) {
                    break;
                }
            }
            i1Var = (com.tencent.mm.plugin.vlog.model.i1) next;
        }
        this.f363164y = mediaPath;
        long j16 = i1Var != null ? i1Var.f165548d : 0L;
        if ((j16 != this.f363159t || z16) && i1Var != null) {
            this.f363159t = j16;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditMultiPreviewPlugin", "onPreviewImage", null);
            MultiEditCropLayout multiEditCropLayout = this.f363148f;
            multiEditCropLayout.C(true);
            if (!this.A) {
                multiEditCropLayout.setEnableScale(true);
            }
            WxCropOperationLayout.d(this.f363149g, 0, 0L, 2, null);
            int i16 = i1Var.f165550f;
            int i17 = i1Var.f165551g;
            RectF visibilityRect = multiEditCropLayout.getVisibilityRect();
            RectF rectF = this.f363160u;
            visibilityRect.set(rectF);
            boolean z17 = this.A;
            MultiEditCropOperationLayout multiEditCropOperationLayout = this.f363149g;
            if (!z17) {
                multiEditCropOperationLayout.getVisibilityRect().set(rectF);
            }
            if (0 == this.f363158s) {
                this.f363158s = j16;
            }
            long j17 = this.f363158s;
            if (j17 == j16 || j17 == 0) {
                multiEditCropOperationLayout.setStyle(this.B);
            } else {
                multiEditCropOperationLayout.setStyle(cj3.o.f24219f);
            }
            com.tencent.mm.plugin.vlog.model.y yVar = i1Var.f165553i;
            multiEditCropLayout.setMaxScaleValue(yVar.f165717f);
            multiEditCropLayout.setMinScaleValue(yVar.f165718g);
            this.f363148f.E(drawingView, i16, i17, yVar.f165712a, j55.k.f277377d, new f0(multiEditCropLayout.getContentRect().isEmpty()));
            if (yVar.f165716e > 0.0f) {
                ((qq4.n) drawingView.getPresenter()).f339129a.getBaseBoardView().setInitScale(1 / yVar.f165716e);
            }
            multiEditCropOperationLayout.setOnOperationCallback(new g0(this, j16, i1Var));
            multiEditCropLayout.setOnChangeListener(new h0(i1Var, drawingView, this));
            multiEditCropLayout.setClickListener(this);
            if (!this.A) {
                multiEditCropOperationLayout.setVisibility(0);
            }
            z();
            P();
            return yVar;
        }
        return D(mediaPath);
    }

    public final void I(boolean z16) throws Resources.NotFoundException {
        K(this, z16, true, false, 0L, 12, null);
    }

    public final void J(boolean z16, boolean z17, boolean z18, long j16) throws Resources.NotFoundException {
        int i16;
        c0 c0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditMultiPreviewPlugin", "onUpdateVideo, playAfterUpdate:" + z17 + ", seekToOriginPosition:" + z18 + ", seekTo:" + j16, null);
        this.f363164y = "";
        A();
        this.f363159t = -1L;
        com.tencent.mm.plugin.vlog.model.u0 u0Var = this.f363161v;
        com.tencent.mm.plugin.vlog.model.h1 h1Var = u0Var != null ? u0Var.f165671t : null;
        this.f363153n = h1Var;
        if (h1Var != null) {
            h1Var.d(!z16);
        }
        com.tencent.mm.plugin.vlog.model.h1 h1Var2 = this.f363153n;
        if (h1Var2 != null) {
            for (z zVar : this.f363155p) {
                if (zVar instanceof b0) {
                    ((b0) zVar).d(h1Var2, j16, z18);
                }
            }
        }
        b3 b3Var = this.G;
        if (b3Var != null) {
            ((x2) b3Var).f363358n = false;
        }
        x2 x2Var = this.F;
        this.G = x2Var;
        com.tencent.mm.plugin.vlog.model.u0 u0Var2 = this.f363161v;
        if (u0Var2 != null) {
            new Size(u0Var2.f165664m, u0Var2.f165665n);
        }
        x2Var.f363360p = this.D;
        b3 b3Var2 = this.G;
        if (b3Var2 != null) {
            ((x2) b3Var2).f363358n = true;
        }
        i0 i0Var = new i0(this);
        MultiEditCropOperationLayout multiEditCropOperationLayout = this.f363149g;
        multiEditCropOperationLayout.setOnOperationCallback(i0Var);
        MultiEditCropLayout multiEditCropLayout = this.f363148f;
        multiEditCropLayout.setClickListener(this);
        b3 b3Var3 = this.G;
        multiEditCropLayout.setOnChangeListener(b3Var3 != null ? ((x2) b3Var3).f363362r : null);
        com.tencent.mm.plugin.vlog.model.h1 h1Var3 = this.f363153n;
        if (h1Var3 != null) {
            int i17 = this.H;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VLogComposition", "setFpsUpperLimit:" + i17, null);
            if (i17 > 0) {
                h1Var3.f165533j = i17;
            }
        }
        b3 b3Var4 = this.G;
        if (b3Var4 != null) {
            com.tencent.mm.plugin.vlog.model.h1 h1Var4 = this.f363153n;
            kotlin.jvm.internal.o.d(h1Var4);
            x2 x2Var2 = (x2) b3Var4;
            StringBuilder sb6 = new StringBuilder("onUpdate: playRange:");
            sb6.append(h1Var4.i());
            sb6.append(", trackList.size:");
            ArrayList arrayList = h1Var4.f165526c;
            sb6.append(arrayList.size());
            sb6.append(", playAfterUpdate:");
            sb6.append(z17);
            String string = sb6.toString();
            String str = x2Var2.f363352e;
            com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
            y yVar = (y) x2Var2.f363351d;
            VideoCompositionPlayView videoCompositionPlayViewA = yVar.a();
            ViewParent parent = videoCompositionPlayViewA.getParent();
            k0 k0Var = yVar.f363365a;
            if (!kotlin.jvm.internal.o.b(parent, k0Var.f363151i)) {
                ViewParent parent2 = videoCompositionPlayViewA.getParent();
                ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup != null) {
                    viewGroup.removeView(videoCompositionPlayViewA);
                }
                videoCompositionPlayViewA.setScaleX(1.0f);
                videoCompositionPlayViewA.setScaleY(1.0f);
                videoCompositionPlayViewA.setTranslationX(0.0f);
                videoCompositionPlayViewA.setTranslationY(0.0f);
                StringBuilder sb7 = new StringBuilder("videoView size width:");
                RectF rectF = x2Var2.f363356i;
                sb7.append(rectF.width());
                sb7.append(" height:");
                sb7.append(rectF.height());
                com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                layoutParams.topMargin = (int) rectF.top;
                layoutParams.addRule(14);
                k0Var.f363151i.addView(videoCompositionPlayViewA, 0, layoutParams);
            }
            if (!x2Var2.f363359o) {
                RectF visibilityRect = k0Var.f363148f.getVisibilityRect();
                RectF rectF2 = x2Var2.f363357m;
                visibilityRect.set(rectF2);
                k0Var.f363149g.getVisibilityRect().set(rectF2);
            }
            x2Var2.f363355h = h1Var4;
            x2Var2.f363354g = (com.tencent.mm.plugin.vlog.model.i1) ph5.n0.Y(arrayList, 0);
            x2Var2.a();
            if (z17 && !z18 && j16 == -1) {
                yVar.a().l(h1Var4.e());
                k0Var.f363149g.postDelayed(new u2(x2Var2), 3000L);
                i16 = 0;
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1468L, 10L);
                yVar.a().n(h1Var4.e(), z17, z18, j16);
                MultiEditCropOperationLayout multiEditCropOperationLayout2 = k0Var.f363149g;
                ValueAnimator valueAnimator = multiEditCropOperationLayout2.T;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                i16 = 0;
                multiEditCropOperationLayout2.f146679y = 0;
                multiEditCropOperationLayout2.invalidate();
            }
        } else {
            i16 = 0;
        }
        if (!this.A) {
            multiEditCropOperationLayout.setVisibility(i16);
        }
        if (z17 && (c0Var = this.D) != null) {
            c0Var.resume();
        }
        z();
    }

    public final void L(z callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        LinkedList linkedList = this.f363155p;
        if (linkedList.contains(callback)) {
            return;
        }
        linkedList.add(callback);
    }

    public final void M(long j16) {
        VideoCompositionPlayView videoCompositionPlayView = this.f363152m;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.j(j16);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1468L, 0L);
    }

    public final void N(long j16, long j17) {
        VideoCompositionPlayView videoCompositionPlayView = this.f363152m;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.k(j16, j17);
        }
    }

    public final void O(RectF rect) {
        kotlin.jvm.internal.o.g(rect, "rect");
        x2 x2Var = this.F;
        x2Var.getClass();
        x2Var.f363357m.set(rect);
        this.f363160u.set(rect);
        if (this.A) {
            return;
        }
        MultiEditCropOperationLayout multiEditCropOperationLayout = this.f363149g;
        multiEditCropOperationLayout.getVisibilityRect().set(rect);
        multiEditCropOperationLayout.postInvalidate();
        multiEditCropOperationLayout.setVisibility(0);
    }

    public final void P() {
        b3 b3Var = this.G;
        oh5.f0 f0Var = null;
        if (b3Var != null) {
            x2 x2Var = (x2) b3Var;
            kb4.g gVar = kb4.g.f288272a;
            com.tencent.mm.plugin.vlog.model.i1 i1Var = x2Var.f363354g;
            ((y) x2Var.f363351d).f363365a.f363163x.setText(vb4.b.f380871a.b(gVar.a(i1Var != null ? i1Var.f165545a : null)));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            if (this.f363164y.length() > 0) {
                this.f363163x.setText(vb4.b.f380871a.b(kb4.g.f288272a.a(this.f363164y)));
            }
        }
    }

    public final void Q(boolean z16, boolean z17, boolean z18) {
        int i16;
        x2 x2Var;
        k0 k0Var = this;
        Context context = k0Var.f363150h;
        Point pointH = oj.h(context);
        int i17 = pointH.x;
        int i18 = pointH.y;
        Size size = new Size(i17, i18);
        x2 x2Var2 = k0Var.F;
        RectF rect = k0Var.f363154o;
        MultiEditCropOperationLayout multiEditCropOperationLayout = k0Var.f363149g;
        if (!z18 || k0Var.f363161v == null) {
            float f16 = 0.0f;
            float f17 = i17;
            float fC = vc4.c.f380935a.c() * f17;
            float f18 = 0.5625f * f17;
            int iH = is4.a.h(context, R.dimen.bu);
            int iH2 = is4.a.h(context, R.dimen.c6);
            if (z17) {
                iH2 = is4.a.b(context, 224) + is4.a.h(context, R.dimen.cz);
            }
            int iH3 = (((oj.h(context).y - iH) - iH2) - (z16 ? is4.a.h(context, R.dimen.dn) : 0)) - nk.c(context);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditMultiPreviewPlugin", "maxVisibleHeight:" + fC + " ,validHeight:" + iH3, null);
            float f19 = (float) iH3;
            float fMin = Math.min(fC, 1.0f * f19);
            multiEditCropOperationLayout.setLimitMaxHeight(fMin);
            multiEditCropOperationLayout.setLimitMinHeight(f18);
            multiEditCropOperationLayout.b();
            if (fMin < fC) {
                i16 = 2;
                f16 = ((1 - (fMin / fC)) * f17) / 2;
            } else {
                i16 = 2;
            }
            float f26 = iH + ((f19 - fMin) / i16);
            rect.set(f16, f26, f17 - f16, fMin + f26);
        } else {
            float f27 = i17;
            float f28 = i18;
            float f29 = f27 / f28;
            vc4.c cVar = vc4.c.f380935a;
            float f36 = (1.0f / vc4.c.f380936b) + 0.01f;
            float fC2 = 1.0f / cVar.c();
            RectF rectF = new RectF();
            multiEditCropOperationLayout.setVisibility(8);
            ui3.z zVar = k0Var.f289929d;
            if (f29 <= f29) {
                com.tencent.mm.plugin.vlog.model.u0 u0Var = k0Var.f363161v;
                kotlin.jvm.internal.o.d(u0Var);
                int width = size.getWidth();
                int height = size.getHeight();
                Rect rect2 = new Rect();
                Iterator it = u0Var.f165661g.iterator();
                while (it.hasNext()) {
                    com.tencent.mm.plugin.vlog.model.i1 i1Var = (com.tencent.mm.plugin.vlog.model.i1) it.next();
                    Iterator it5 = it;
                    com.tencent.mm.plugin.vlog.model.y yVar = i1Var.f165553i;
                    x2 x2Var3 = x2Var2;
                    float f37 = width * (i1Var.f165551g / i1Var.f165550f);
                    ui3.z zVar2 = zVar;
                    int i19 = height;
                    float f38 = (height - f37) / 2;
                    yVar.f165715d.set(0, (int) f38, width, (int) (f37 + f38));
                    int width2 = size.getWidth() * size.getHeight();
                    Rect rect3 = yVar.f165715d;
                    if (width2 < rect3.width() * rect3.height()) {
                        rect2.set(0, 0, size.getWidth(), size.getHeight());
                    } else {
                        rect2.set(rect3);
                    }
                    Matrix matrix = yVar.f165712a;
                    com.tencent.mm.plugin.vlog.model.q0.b(matrix, new RectF(0.0f, 0.0f, i1Var.f165550f, i1Var.f165551g), new RectF(rect2));
                    float fA = com.tencent.mm.plugin.vlog.model.q0.a(matrix);
                    yVar.f165716e = fA;
                    yVar.f165717f = 5.0f * fA;
                    yVar.f165718g = fA * 0.25f;
                    i1Var.f165556l.f296201p = true;
                    it = it5;
                    height = i19;
                    x2Var2 = x2Var3;
                    zVar = zVar2;
                    width = width;
                }
                x2Var = x2Var2;
                float f39 = f27 / fC2;
                float f46 = (f28 - f39) / 2;
                rectF.set(0.0f, f46, f27, f39 + f46);
                rect.set(0.0f, 0.0f, f27, f28);
                multiEditCropOperationLayout.f166062p1 = false;
                ui3.y yVar2 = ui3.y.f373258x1;
                Bundle bundle = new Bundle();
                bundle.putInt("PARAM_1_INT", 3);
                zVar.l(yVar2, bundle);
                k0Var = this;
            } else {
                x2Var = x2Var2;
                if (f29 <= f36) {
                    k0Var = this;
                    com.tencent.mm.plugin.vlog.model.u0 u0Var2 = k0Var.f363161v;
                    if (u0Var2 != null) {
                        u0Var2.x(true, size);
                    }
                    float f47 = f27 / fC2;
                    float f48 = (f28 - f47) / 2;
                    rectF.set(0.0f, f48, f27, f47 + f48);
                    com.tencent.mm.plugin.vlog.model.u0 u0Var3 = k0Var.f363161v;
                    if (u0Var3 != null) {
                        rect.set(u0Var3.q());
                    }
                    multiEditCropOperationLayout.f166062p1 = false;
                    ui3.y yVar3 = ui3.y.f373258x1;
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("PARAM_1_INT", 3);
                    zVar.l(yVar3, bundle2);
                } else {
                    k0Var = this;
                    if (f29 <= fC2) {
                        com.tencent.mm.plugin.vlog.model.u0 u0Var4 = k0Var.f363161v;
                        kotlin.jvm.internal.o.d(u0Var4);
                        u0Var4.x(true, size);
                        float f49 = f27 / fC2;
                        float f56 = (f28 - f49) / 2;
                        rectF.set(0.0f, f56, f27, f49 + f56);
                        com.tencent.mm.plugin.vlog.model.u0 u0Var5 = k0Var.f363161v;
                        kotlin.jvm.internal.o.d(u0Var5);
                        rect.set(u0Var5.q());
                        multiEditCropOperationLayout.f166062p1 = false;
                        ui3.y yVar4 = ui3.y.f373258x1;
                        Bundle bundle3 = new Bundle();
                        bundle3.putInt("PARAM_1_INT", 3);
                        zVar.l(yVar4, bundle3);
                    } else if (f29 <= 1.7777778f) {
                        com.tencent.mm.plugin.vlog.model.u0 u0Var6 = k0Var.f363161v;
                        kotlin.jvm.internal.o.d(u0Var6);
                        u0Var6.x(true, size);
                        com.tencent.mm.plugin.vlog.model.u0 u0Var7 = k0Var.f363161v;
                        kotlin.jvm.internal.o.d(u0Var7);
                        rectF.set(u0Var7.q());
                        com.tencent.mm.plugin.vlog.model.u0 u0Var8 = k0Var.f363161v;
                        kotlin.jvm.internal.o.d(u0Var8);
                        rect.set(u0Var8.q());
                        ui3.y yVar5 = ui3.y.f373258x1;
                        Bundle bundle4 = new Bundle();
                        bundle4.putInt("PARAM_1_INT", 3);
                        zVar.l(yVar5, bundle4);
                    } else {
                        com.tencent.mm.plugin.vlog.model.u0 u0Var9 = k0Var.f363161v;
                        kotlin.jvm.internal.o.d(u0Var9);
                        u0Var9.x(true, size);
                        com.tencent.mm.plugin.vlog.model.u0 u0Var10 = k0Var.f363161v;
                        kotlin.jvm.internal.o.d(u0Var10);
                        rectF.set(u0Var10.q());
                        com.tencent.mm.plugin.vlog.model.u0 u0Var11 = k0Var.f363161v;
                        kotlin.jvm.internal.o.d(u0Var11);
                        rect.set(u0Var11.q());
                        ui3.y yVar6 = ui3.y.f373258x1;
                        Bundle bundle5 = new Bundle();
                        bundle5.putInt("PARAM_1_INT", 3);
                        zVar.l(yVar6, bundle5);
                    }
                }
            }
            MultiEditCropLayout multiEditCropLayout = k0Var.f363148f;
            multiEditCropLayout.setEnableTouch(true);
            multiEditCropLayout.setEnableScale(false);
            multiEditCropLayout.setEnableFling(false);
            multiEditCropLayout.setEnableScroll(false);
            multiEditCropOperationLayout.setLimitMaxHeight(rectF.height());
            multiEditCropOperationLayout.setLimitMinHeight(rectF.height());
            multiEditCropOperationLayout.getVisibilityRect().set(rectF);
            multiEditCropOperationLayout.getMaxVisibilityRect().set(rect);
            multiEditCropOperationLayout.postInvalidate();
            multiEditCropOperationLayout.showGridLine = true;
            Rect rect4 = k0Var.f363165z;
            rectF.round(rect4);
            rect4.offset(-((int) rect.left), -((int) rect.top));
            com.tencent.mm.plugin.vlog.model.u0 u0Var12 = k0Var.f363161v;
            kotlin.jvm.internal.o.d(u0Var12);
            kotlin.jvm.internal.o.g(rect, "maxVisibleRect");
            int i26 = 0;
            for (Object obj : u0Var12.f165661g) {
                int i27 = i26 + 1;
                if (i26 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                com.tencent.mm.plugin.vlog.model.i1 i1Var2 = (com.tencent.mm.plugin.vlog.model.i1) obj;
                com.tencent.mm.plugin.vlog.model.y yVar7 = i1Var2.f165553i;
                if (i26 == 0) {
                    yVar7.f165715d.offset(-((int) rect.left), -((int) rect.top));
                }
                i1Var2.f165556l.f296199n.set(yVar7.f165715d);
                yVar7.f165714c.set(yVar7.f165715d);
                i26 = i27;
            }
            int i28 = CropLayout.f198255l1;
            multiEditCropLayout.x(rectF, false);
            k0Var.A = true;
            multiEditCropLayout.f166059p1 = true;
            multiEditCropOperationLayout.f166060l1 = true;
            x2Var2 = x2Var;
            x2Var2.f363359o = true;
        }
        x2Var2.getClass();
        kotlin.jvm.internal.o.g(rect, "rect");
        x2Var2.f363356i.set(rect);
        com.tencent.mm.plugin.vlog.model.u0 u0Var13 = k0Var.f363161v;
        if (u0Var13 != null) {
            int iWidth = (int) rect.width();
            int iHeight = (int) rect.height();
            u0Var13.f165664m = iWidth;
            u0Var13.f165665n = iHeight;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/EditMultiPreviewPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ui3.z.p(this.f289929d, ui3.y.f373228n2, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/EditMultiPreviewPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void onDetach() {
        VideoCompositionPlayView videoCompositionPlayView = this.f363152m;
        if (videoCompositionPlayView == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(videoCompositionPlayView, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/EditMultiPreviewPlugin", "onDetach", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        videoCompositionPlayView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(videoCompositionPlayView, "com/tencent/mm/plugin/vlog/ui/plugin/EditMultiPreviewPlugin", "onDetach", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // ki3.r2
    public void release() {
        VideoCompositionPlayView videoCompositionPlayView = this.f363152m;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.g();
            this.f363152m = null;
        }
        this.f363155p.clear();
    }

    @Override // ki3.r2
    public void reset() {
        this.f363158s = 0L;
        this.f363148f.C(true);
    }

    public final void z() throws Resources.NotFoundException {
        vb4.b bVar = vb4.b.f380871a;
        if (r4.H("FINDER_CONFIG_USER_KEY").getInt("USERINFO_FINDER_SHOW_IMAGE_ENHANCEMENT_SCENE_INT_SYNC", 0) == 1) {
            TextView textView = this.f363163x;
            ViewParent parent = textView.getParent();
            ViewGroup viewGroup = this.f363151i;
            if (kotlin.jvm.internal.o.b(parent, viewGroup)) {
                return;
            }
            textView.setTextColor(-65536);
            int dimensionPixelSize = viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.cn);
            textView.setTextSize(dimensionPixelSize);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = ((int) this.f363154o.top) + dimensionPixelSize;
            layoutParams.rightMargin = dimensionPixelSize;
            layoutParams.addRule(10);
            layoutParams.addRule(21);
            viewGroup.addView(textView, 1, layoutParams);
        }
    }
}
