package com.tencent.mm.mj_publisher.finder.movie_composing.widgets;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import g4.s;
import g4.t;
import g4.u;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import uq0.e0;
import uq0.f0;
import uq0.g0;
import uq0.i0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0010\u0002\u0011B'\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0006\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/widgets/PlaybackTimelineToolbar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Luq0/g0;", "seekBarChangeListener", "Loh5/f0;", "setOnSeekBarChangeListener", "", "getPercent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "uq0/f0", "uq0/h0", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class PlaybackTimelineToolbar extends ConstraintLayout {
    public final ProgressBar A;
    public final WeImageView B;
    public final WeImageView C;
    public final WeImageView D;
    public float E;
    public boolean F;
    public boolean G;
    public final int H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f65358J;
    public final i0 K;
    public final u L;

    /* renamed from: v, reason: collision with root package name */
    public final Rect f65359v;

    /* renamed from: w, reason: collision with root package name */
    public g0 f65360w;

    /* renamed from: x, reason: collision with root package name */
    public final View f65361x;

    /* renamed from: y, reason: collision with root package name */
    public final View f65362y;

    /* renamed from: z, reason: collision with root package name */
    public final View f65363z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlaybackTimelineToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final boolean A(View view, MotionEvent motionEvent) {
        float x16 = motionEvent.getX();
        float y16 = motionEvent.getY();
        Rect rect = this.f65359v;
        view.getHitRect(rect);
        return x16 >= ((float) rect.left) && x16 <= ((float) rect.right) && y16 >= ((float) rect.top) && y16 <= ((float) rect.bottom);
    }

    public final void C(boolean z16) {
        float f16 = z16 ? 1.0f : 0.0f;
        this.f65363z.animate().scaleX(f16).scaleY(f16).alpha(z16 ? 1.0f : 0.0f).setInterpolator(new OvershootInterpolator()).setDuration(300L).start();
        float f17 = z16 ? 1.5f : 1.0f;
        this.f65362y.animate().scaleX(f17).scaleY(f17).setInterpolator(new OvershootInterpolator()).setDuration(300L).start();
    }

    public final void E(float f16) {
        this.G = true;
        this.f65361x.setTranslationX((-(r0.getWidth() / 2.0f)) + (this.f65362y.getWidth() / 2.0f) + f16);
        int i16 = (int) f16;
        if (i16 < 0) {
            i16 = 0;
        }
        ProgressBar progressBar = this.A;
        int max = progressBar.getMax();
        if (i16 > max) {
            i16 = max;
        }
        progressBar.setProgress(i16);
    }

    public final float getPercent() {
        ProgressBar progressBar = this.A;
        return progressBar.getProgress() / progressBar.getMax();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        int iB = this.K.b();
        boolean z16 = false;
        if (!((iB & 1) != 0)) {
            if (!((iB & 4) != 0) || (!A(this.B, ev5) && !A(this.C, ev5) && !A(this.D, ev5))) {
                z16 = true;
            }
        }
        this.f65358J = z16;
        if (z16) {
            this.L.a(ev5);
        }
        return this.f65358J;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.o.g(r6, r0)
            boolean r0 = r5.f65358J
            if (r0 == 0) goto L6e
            uq0.i0 r0 = r5.K
            int r1 = r0.b()
            r2 = 2
            r1 = r1 & r2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L17
            r1 = r3
            goto L18
        L17:
            r1 = r4
        L18:
            if (r1 == 0) goto L6e
            int r1 = r6.getAction()
            if (r1 == 0) goto L57
            if (r1 == r3) goto L46
            if (r1 == r2) goto L28
            r2 = 3
            if (r1 == r2) goto L46
            goto L69
        L28:
            float r1 = r6.getX()
            float r2 = r5.I
            float r1 = r1 - r2
            float r1 = java.lang.Math.abs(r1)
            int r2 = r5.H
            float r2 = (float) r2
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L69
            boolean r1 = r5.F
            if (r1 != 0) goto L69
            float r1 = r5.getPercent()
            r0.e(r1)
            goto L69
        L46:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r5.E = r1
            r5.I = r1
            float r1 = r5.getPercent()
            r0.a(r1)
            r5.C(r4)
            goto L69
        L57:
            float r0 = r6.getX()
            r5.I = r0
            android.widget.ProgressBar r0 = r5.A
            int r0 = r0.getProgress()
            float r0 = (float) r0
            r5.E = r0
            r5.C(r3)
        L69:
            g4.u r0 = r5.L
            r0.a(r6)
        L6e:
            boolean r6 = r5.f65358J
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.movie_composing.widgets.PlaybackTimelineToolbar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setOnSeekBarChangeListener(g0 seekBarChangeListener) {
        o.g(seekBarChangeListener, "seekBarChangeListener");
        this.f65360w = seekBarChangeListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackTimelineToolbar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f65359v = new Rect();
        this.E = -1.0f;
        this.H = ViewConfiguration.get(context).getScaledTouchSlop();
        this.I = -1.0f;
        this.K = new i0(this);
        ad.b(context).inflate(R.layout.dgi, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.qbt);
        o.f(viewFindViewById, "findViewById(...)");
        this.f65361x = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.qbs);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f65362y = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.qbu);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f65363z = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.qbq);
        o.f(viewFindViewById4, "findViewById(...)");
        this.A = (ProgressBar) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.q4z);
        o.f(viewFindViewById5, "findViewById(...)");
        this.B = (WeImageView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.f41023q51);
        o.f(viewFindViewById6, "findViewById(...)");
        this.C = (WeImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.f41022q50);
        o.f(viewFindViewById7, "findViewById(...)");
        this.D = (WeImageView) viewFindViewById7;
        post(new e0(this));
        u uVar = new u(context, new f0(this));
        s sVar = uVar.f235952a;
        ((t) sVar).f235947a.setIsLongpressEnabled(false);
        ((t) sVar).f235947a.setOnDoubleTapListener(null);
        this.L = uVar;
    }
}
