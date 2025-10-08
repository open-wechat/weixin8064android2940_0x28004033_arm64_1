package com.tencent.mm.plugin.finder.live.ktv.view.render;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import c92.a;
import c92.b;
import c92.c;
import com.tencent.mm.R;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.MMPAGView;
import d92.g;
import d92.j;
import e92.d;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.libpag.PAGFile;
import p82.e;
import s65.i2;
import s65.k2;
import s65.x5;
import x52.nl;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B#\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u00a2\u0006\u0004\b\u000f\u0010\u0012J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/ktv/view/render/KtvRenderLayoutView;", "Landroid/widget/FrameLayout;", "Lc92/b;", "Lc92/a;", "Ld92/a;", "Le92/d;", "", "it", "Loh5/f0;", "setHighLightColor", "getCurrentTime", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class KtvRenderLayoutView extends FrameLayout implements b, a, d92.a, d {
    public final float A;
    public final float B;
    public e C;
    public boolean D;

    /* renamed from: d, reason: collision with root package name */
    public final String f105791d;

    /* renamed from: e, reason: collision with root package name */
    public c f105792e;

    /* renamed from: f, reason: collision with root package name */
    public e92.e f105793f;

    /* renamed from: g, reason: collision with root package name */
    public final g f105794g;

    /* renamed from: h, reason: collision with root package name */
    public final j f105795h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f105796i;

    /* renamed from: m, reason: collision with root package name */
    public long f105797m;

    /* renamed from: n, reason: collision with root package name */
    public int f105798n;

    /* renamed from: o, reason: collision with root package name */
    public int f105799o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f105800p;

    /* renamed from: q, reason: collision with root package name */
    public final MMPAGView f105801q;

    /* renamed from: r, reason: collision with root package name */
    public final ImageView f105802r;

    /* renamed from: s, reason: collision with root package name */
    public final MMPAGView f105803s;

    /* renamed from: t, reason: collision with root package name */
    public final ValueAnimator f105804t;

    /* renamed from: u, reason: collision with root package name */
    public int f105805u;

    /* renamed from: v, reason: collision with root package name */
    public PAGFile f105806v;

    /* renamed from: w, reason: collision with root package name */
    public PAGFile f105807w;

    /* renamed from: x, reason: collision with root package name */
    public RfxPagFile f105808x;

    /* renamed from: y, reason: collision with root package name */
    public RfxPagFile f105809y;

    /* renamed from: z, reason: collision with root package name */
    public int f105810z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvRenderLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f105791d = "KtvRender_" + hashCode();
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.f105794g = new g(context2);
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        this.f105795h = new j(context3);
        this.f105797m = -1L;
        this.f105798n = -1;
        this.f105800p = nl.f420402a.a(x5.f352704w);
        Context context4 = getContext();
        o.f(context4, "getContext(...)");
        MMPAGView mMPAGView = new MMPAGView(context4);
        k2 k2Var = k2.f352543a;
        i2[] i2VarArr = i2.f352507d;
        mMPAGView.o(mMPAGView.getUseRfx());
        this.f105801q = mMPAGView;
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.bt8);
        this.f105802r = imageView;
        Context context5 = getContext();
        o.f(context5, "getContext(...)");
        MMPAGView mMPAGView2 = new MMPAGView(context5);
        mMPAGView2.o(mMPAGView2.getUseRfx());
        this.f105803s = mMPAGView2;
        this.f105804t = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f105805u = -1;
        this.f105810z = nk.b(a3.f181960a).x;
        this.A = a(48.0f);
        this.B = a(4.0f);
    }

    public final float a(float f16) {
        return is4.a.a(getContext(), f16);
    }

    public void b() {
        try {
            c cVar = this.f105792e;
            if (cVar == null) {
                o.o("ktvRender");
                throw null;
            }
            Canvas canvasLockCanvas = cVar.lockCanvas();
            if (canvasLockCanvas != null) {
                c(canvasLockCanvas);
                c cVar2 = this.f105792e;
                if (cVar2 != null) {
                    cVar2.unlockCanvasAndPost(canvasLockCanvas);
                } else {
                    o.o("ktvRender");
                    throw null;
                }
            }
        } catch (Throwable th6) {
            m2.n(this.f105791d, th6, "draw error", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(android.graphics.Canvas r26) {
        /*
            Method dump skipped, instructions count: 1344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView.c(android.graphics.Canvas):void");
    }

    @Override // c92.a
    /* renamed from: getCurrentTime, reason: from getter */
    public int getF105799o() {
        return this.f105799o;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AssetManager assets = getContext().getResources().getAssets();
        o.f(assets, "getAssets(...)");
        MMPAGView mMPAGView = this.f105801q;
        mMPAGView.k(assets, "live_ktv_stick.pag");
        mMPAGView.setRepeatCount(-1);
        mMPAGView.g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f105801q.n();
    }

    @Override // c92.a
    public void setHighLightColor(int i16) {
        j jVar = this.f105795h;
        if (i16 != -1) {
            jVar.f209232j.setColor(i16);
        } else {
            jVar.getClass();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvRenderLayoutView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f105791d = "KtvRender_" + hashCode();
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.f105794g = new g(context2);
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        this.f105795h = new j(context3);
        this.f105797m = -1L;
        this.f105798n = -1;
        this.f105800p = nl.f420402a.a(x5.f352704w);
        Context context4 = getContext();
        o.f(context4, "getContext(...)");
        MMPAGView mMPAGView = new MMPAGView(context4);
        k2 k2Var = k2.f352543a;
        i2[] i2VarArr = i2.f352507d;
        mMPAGView.o(mMPAGView.getUseRfx());
        this.f105801q = mMPAGView;
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.bt8);
        this.f105802r = imageView;
        Context context5 = getContext();
        o.f(context5, "getContext(...)");
        MMPAGView mMPAGView2 = new MMPAGView(context5);
        mMPAGView2.o(mMPAGView2.getUseRfx());
        this.f105803s = mMPAGView2;
        this.f105804t = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f105805u = -1;
        this.f105810z = nk.b(a3.f181960a).x;
        this.A = a(48.0f);
        this.B = a(4.0f);
    }
}
