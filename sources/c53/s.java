package c53;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;
import com.tencent.mm.pluginsdk.ui.k1;
import hl.d1;
import java.io.IOException;
import java.lang.ref.WeakReference;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes3.dex */
public final class s extends l43.e implements m, j53.d, q43.k, d53.f, f53.d {

    /* renamed from: o */
    public final l43.p f19685o;

    /* renamed from: p */
    public d1 f19686p;

    /* renamed from: q */
    public f53.a f19687q;

    /* renamed from: r */
    public d53.b f19688r;

    /* renamed from: s */
    public q43.e f19689s;

    /* renamed from: t */
    public q2 f19690t;

    /* renamed from: u */
    public boolean f19691u;

    /* renamed from: v */
    public final x0 f19692v;

    /* renamed from: w */
    public d53.c f19693w;

    /* renamed from: x */
    public float f19694x;

    /* renamed from: y */
    public float f19695y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(l43.p apiCenter) {
        super(apiCenter, "MediaGallery.VideoPreviewLayer");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        this.f19685o = apiCenter;
        this.f19692v = y0.b();
        this.f19694x = -1.0f;
        this.f19695y = -1.0f;
    }

    public static void M(s sVar, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = null;
        }
        sVar.K("applyErrorUI", new Object[0]);
        d1 d1Var = sVar.f19686p;
        if (d1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        d1Var.c().setVisibility(0);
        d1 d1Var2 = sVar.f19686p;
        if (d1Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        if (d1Var2.f262563f == null) {
            d1Var2.f262563f = (TextView) d1Var2.f262558a.findViewById(R.id.oyz);
        }
        TextView textView = d1Var2.f262563f;
        if (str == null) {
            str = sVar.F().getString(R.string.k7w);
        }
        textView.setText(str);
        d1 d1Var3 = sVar.f19686p;
        if (d1Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        d1Var3.d().setVisibility(0);
        d1 d1Var4 = sVar.f19686p;
        if (d1Var4 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        d1Var4.b().setVisibility(8);
        e eVar = (e) sVar.f19685o.a(e.class);
        if (eVar != null) {
            ((l) eVar).S();
        }
    }

    @Override // l43.e, l43.l
    public void B() {
        l43.k kVar;
        this.f295707n = true;
        f53.a aVar = this.f19687q;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        ((f53.i) aVar).f226000b.setScaleType(k1.CONTAIN);
        l43.r rVar = this.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null) {
            return;
        }
        d53.b bVar = this.f19688r;
        if (bVar != null) {
            bVar.u3(kVar, this);
        }
        O(false);
    }

    @Override // l43.e, l43.n
    public l43.p C() {
        return this.f19685o;
    }

    @Override // l43.e
    public View E(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e_a, (ViewGroup) null);
        this.f19686p = new d1(viewInflate);
        kotlin.jvm.internal.o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    public void N(d53.c param, d53.d state, d53.e extraInfo) {
        l43.k kVar;
        l43.k kVar2;
        kotlin.jvm.internal.o.g(param, "param");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(extraInfo, "extraInfo");
        l43.r rVar = this.f295706m;
        String id6 = null;
        String id7 = (rVar == null || (kVar2 = rVar.f295711a) == null) ? null : kVar2.getId();
        String str = param.f208198a;
        if (!kotlin.jvm.internal.o.b(str, id7)) {
            StringBuilder sb6 = new StringBuilder("onStateChanged apply abort. callback id: ");
            sb6.append(str);
            sb6.append(", bind id: ");
            l43.r rVar2 = this.f295706m;
            if (rVar2 != null && (kVar = rVar2.f295711a) != null) {
                id6 = kVar.getId();
            }
            sb6.append(id6);
            J(sb6.toString(), new Object[0]);
            return;
        }
        J("onVideoStateChanged apply: " + state.name(), new Object[0]);
        int iOrdinal = state.ordinal();
        if (iOrdinal == 0) {
            StringBuilder sb7 = new StringBuilder("onVideoDownloading, progress:");
            float f16 = extraInfo.f208209c;
            sb7.append(f16);
            K(sb7.toString(), new Object[0]);
            d1 d1Var = this.f19686p;
            if (d1Var == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            d1Var.e().setVisibility(8);
            d1 d1Var2 = this.f19686p;
            if (d1Var2 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            d1Var2.b().setVisibility(0);
            d1 d1Var3 = this.f19686p;
            if (d1Var3 != null) {
                d1Var3.b().setProgress((int) (f16 * 100));
                return;
            } else {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                return;
            }
            M(this, null, 1, null);
            return;
        }
        P();
        K("onVideoLoadSuccess", new Object[0]);
        this.f19693w = param;
        l43.r rVar3 = this.f295706m;
        if (rVar3 != null && rVar3.f295713c) {
            f53.a aVar = this.f19687q;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            ((f53.i) aVar).c(param);
            f53.a aVar2 = this.f19687q;
            if (aVar2 == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            ((f53.i) aVar2).e();
            l43.r rVar4 = this.f295706m;
            if (rVar4 == null) {
                return;
            }
            rVar4.f295713c = false;
        }
    }

    public final void O(boolean z16) {
        d1 d1Var = this.f19686p;
        if (d1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        PreviewGestureContainer previewGestureContainerA = d1Var.a();
        kotlin.jvm.internal.o.f(previewGestureContainerA, "getPreviewGestureContainer(...)");
        d1 d1Var2 = this.f19686p;
        if (d1Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        if (d1Var2.f262559b == null) {
            d1Var2.f262559b = (RelativeLayout) d1Var2.f262558a.findViewById(R.id.jdk);
        }
        RelativeLayout relativeLayout = d1Var2.f262559b;
        if (!(relativeLayout instanceof View)) {
            relativeLayout = null;
        }
        if (relativeLayout == null) {
            return;
        }
        f53.a aVar = this.f19687q;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        ThumbPlayerViewContainer thumbPlayerViewContainer = ((f53.i) aVar).f226000b;
        if (!(thumbPlayerViewContainer instanceof View)) {
            thumbPlayerViewContainer = null;
        }
        int height = thumbPlayerViewContainer != null ? thumbPlayerViewContainer.getHeight() : 0;
        f53.a aVar2 = this.f19687q;
        if (aVar2 == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        ThumbPlayerViewContainer thumbPlayerViewContainer2 = ((f53.i) aVar2).f226000b;
        if (!(thumbPlayerViewContainer2 instanceof View)) {
            thumbPlayerViewContainer2 = null;
        }
        int width = thumbPlayerViewContainer2 != null ? thumbPlayerViewContainer2.getWidth() : 0;
        if (height <= 1) {
            K("resetGesture default, video height: " + height, new Object[0]);
            previewGestureContainerA.M(relativeLayout, 1.0f, 1.0f, true);
            if (!this.f295707n || z16) {
                return;
            }
            f53.a aVar3 = this.f19687q;
            if (aVar3 == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            q qVar = new q(relativeLayout, this);
            ThumbPlayerViewContainer thumbPlayerViewContainer3 = ((f53.i) aVar3).f226000b;
            kotlin.jvm.internal.o.g(thumbPlayerViewContainer3, "<this>");
            thumbPlayerViewContainer3.getViewTreeObserver().addOnGlobalLayoutListener(new f53.j(thumbPlayerViewContainer3, qVar));
            return;
        }
        if (height <= 0 || width <= 0) {
            K("resetGesture return, content w-h invalid", new Object[0]);
            return;
        }
        K("resetGesture containerWH: " + relativeLayout.getWidth() + '-' + relativeLayout.getHeight() + ", contentWH: " + width + '-' + height, new Object[0]);
        float width2 = ((float) relativeLayout.getWidth()) / ((float) width);
        float height2 = ((float) relativeLayout.getHeight()) / ((float) height);
        if (width2 == this.f19694x) {
            if (height2 == this.f19695y) {
                return;
            }
        }
        this.f19694x = width2;
        this.f19695y = height2;
        previewGestureContainerA.M(relativeLayout, width2, height2, true);
    }

    public final void P() {
        K("resetUI", new Object[0]);
        d1 d1Var = this.f19686p;
        if (d1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        d1Var.c().setVisibility(8);
        d1 d1Var2 = this.f19686p;
        if (d1Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        d1Var2.b().setVisibility(8);
        d1 d1Var3 = this.f19686p;
        if (d1Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        d1Var3.b().setProgress(0);
        d1 d1Var4 = this.f19686p;
        if (d1Var4 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        d1Var4.d().setVisibility(0);
        e eVar = (e) this.f19685o.a(e.class);
        if (eVar != null) {
            ((l) eVar).S();
        }
    }

    @Override // l43.e, l43.l
    public void b(l43.r bindContext) {
        kotlin.jvm.internal.o.g(bindContext, "bindContext");
        super.b(bindContext);
        l43.k kVar = bindContext.f295711a;
        if (kVar == null) {
            return;
        }
        d1 d1Var = this.f19686p;
        if (d1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        d1Var.d().setVisibility(8);
        d1 d1Var2 = this.f19686p;
        if (d1Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        d1Var2.c().setVisibility(8);
        d1 d1Var3 = this.f19686p;
        if (d1Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        d1Var3.b().setProgress(0);
        q43.e eVar = this.f19689s;
        if (eVar != null) {
            eVar.G2(kVar, this);
        }
    }

    @Override // q43.k
    public void c(q43.j state, q43.f param) throws IOException {
        l43.k kVar;
        l43.k kVar2;
        l43.k kVar3;
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(param, "param");
        l43.r rVar = this.f295706m;
        String id6 = null;
        String id7 = (rVar == null || (kVar3 = rVar.f295711a) == null) ? null : kVar3.getId();
        String str = param.f333064b;
        if (!kotlin.jvm.internal.o.b(str, id7)) {
            StringBuilder sb6 = new StringBuilder("onImageStateChanged apply abort. callback id: ");
            sb6.append(str);
            sb6.append(", bind id: ");
            l43.r rVar2 = this.f295706m;
            if (rVar2 != null && (kVar2 = rVar2.f295711a) != null) {
                id6 = kVar2.getId();
            }
            sb6.append(id6);
            J(sb6.toString(), new Object[0]);
            return;
        }
        l43.r rVar3 = this.f295706m;
        String id8 = (rVar3 == null || (kVar = rVar3.f295711a) == null) ? null : kVar.getId();
        StringBuilder sb7 = new StringBuilder("onImageStateChanged: id:");
        sb7.append(id8);
        sb7.append(" path:");
        sb7.append(param.c());
        sb7.append(", state: ");
        sb7.append(state.name());
        sb7.append(" videoState: ");
        f53.a aVar = this.f19687q;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        sb7.append(((f53.i) aVar).f226000b.isPlaying() ? f53.c.f225989e : f53.c.f225988d);
        sb7.append(" videoProgress: ");
        f53.a aVar2 = this.f19687q;
        if (aVar2 == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        sb7.append(((f53.i) aVar2).a());
        K(sb7.toString(), new Object[0]);
        if (o.f19678a[state.ordinal()] == 1) {
            String strC = param.c();
            Bitmap bitmapB = com.tencent.mm.sdk.platformtools.j.b(strC, 4194304);
            f53.a aVar3 = this.f19687q;
            if (aVar3 == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            if (!((f53.i) aVar3).f226000b.isPlaying()) {
                f53.a aVar4 = this.f19687q;
                if (aVar4 == null) {
                    kotlin.jvm.internal.o.o("controller");
                    throw null;
                }
                if (((Number) ((f53.i) aVar4).a().f319907d).intValue() == 0) {
                    if (bitmapB == null) {
                        J("set thumb failed, get bitmap null, file: " + strC, new Object[0]);
                        return;
                    }
                    K("set thumb success, file: " + strC + ", w: " + bitmapB.getWidth() + ", h: " + bitmapB.getHeight(), new Object[0]);
                    d1 d1Var = this.f19686p;
                    if (d1Var == null) {
                        kotlin.jvm.internal.o.o("rootVB");
                        throw null;
                    }
                    d1Var.d().setImageBitmap(bitmapB);
                    d1 d1Var2 = this.f19686p;
                    if (d1Var2 != null) {
                        d1Var2.d().setVisibility(0);
                        return;
                    } else {
                        kotlin.jvm.internal.o.o("rootVB");
                        throw null;
                    }
                }
            }
            d1 d1Var3 = this.f19686p;
            if (d1Var3 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            d1Var3.d().setImageBitmap(bitmapB);
            d1 d1Var4 = this.f19686p;
            if (d1Var4 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            d1Var4.d().setVisibility(8);
            K("set thumb, but hide, because video is playing", new Object[0]);
        }
    }

    @Override // l43.e, l43.l
    public void h() {
        this.f295707n = false;
        if (this.f19687q == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        f53.a aVar = this.f19687q;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        ((f53.i) aVar).f();
        f53.a aVar2 = this.f19687q;
        if (aVar2 == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        ThumbPlayerViewContainer thumbPlayerViewContainer = ((f53.i) aVar2).f226000b;
        kotlin.jvm.internal.o.e(thumbPlayerViewContainer, "null cannot be cast to non-null type com.tencent.mm.plugin.thumbplayer.view.IThumbPlayerVideoView");
        thumbPlayerViewContainer.setVideoSpeedRatio(1.0f);
        thumbPlayerViewContainer.getF();
        K("onUnSelected cost: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        q2 q2Var = this.f19690t;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f19690t = null;
        O(false);
    }

    @Override // j53.d
    public void j(MotionEvent e16) {
        l43.k kVar;
        a53.m mVar;
        kotlin.jvm.internal.o.g(e16, "e");
        l43.r rVar = this.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null || (mVar = (a53.m) D(a53.m.class)) == null) {
            return;
        }
        mVar.L(kVar, this.f19685o);
    }

    @Override // l43.l
    public j53.b k() {
        d1 d1Var = this.f19686p;
        if (d1Var != null) {
            return d1Var.a();
        }
        kotlin.jvm.internal.o.o("rootVB");
        throw null;
    }

    @Override // l43.l
    public void onPause() {
        f53.a aVar = this.f19687q;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        if (((f53.i) aVar).f226000b.isPlaying()) {
            this.f19691u = true;
            f53.a aVar2 = this.f19687q;
            if (aVar2 != null) {
                ((f53.i) aVar2).d();
            } else {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
        }
    }

    @Override // l43.l
    public void onResume() {
        if (this.f19691u) {
            f53.a aVar = this.f19687q;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            ((f53.i) aVar).e();
            this.f19691u = false;
        }
    }

    @Override // l43.l
    public void p(float f16) {
        if (f16 <= 0.5f) {
            f53.a aVar = this.f19687q;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            if (((f53.i) aVar).f226000b.isPlaying()) {
                f53.a aVar2 = this.f19687q;
                if (aVar2 != null) {
                    ((f53.i) aVar2).d();
                } else {
                    kotlin.jvm.internal.o.o("controller");
                    throw null;
                }
            }
        }
    }

    @Override // l43.e, l43.l
    public void recycle() {
        super.recycle();
        K("recycle", new Object[0]);
        f53.a aVar = this.f19687q;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        f53.i iVar = (f53.i) aVar;
        iVar.f();
        ThumbPlayerViewContainer thumbPlayerViewContainer = iVar.f226000b;
        thumbPlayerViewContainer.onDetach();
        thumbPlayerViewContainer.setVideoCallback(null);
        thumbPlayerViewContainer.setOnSeekCompleteCallback(null);
        q2 q2Var = this.f19690t;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f19690t = null;
    }

    @Override // l43.e, l43.l
    public void s(View parentView) {
        kotlin.jvm.internal.o.g(parentView, "parentView");
        super.s(parentView);
        K("attach", new Object[0]);
        d1 d1Var = this.f19686p;
        if (d1Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        PreviewGestureContainer previewGestureContainerA = d1Var.a();
        previewGestureContainerA.setEnableTouch(false);
        previewGestureContainerA.setHasBorder(false);
        previewGestureContainerA.setEnableOverScroll(false);
        previewGestureContainerA.setBackgroundColor(previewGestureContainerA.getContext().getResources().getColor(android.R.color.transparent));
        previewGestureContainerA.setGestureListener(this);
        if (((d53.a) D(d53.a.class)) == null) {
            throw new RuntimeException("must register IGalleryVideoFactory");
        }
        ThumbPlayerViewContainer thumbPlayerViewContainer = new ThumbPlayerViewContainer(F(), null, 0, 6, null);
        String label = this.f295702f;
        kotlin.jvm.internal.o.g(label, "label");
        f53.i iVar = new f53.i(label, thumbPlayerViewContainer);
        this.f19687q = iVar;
        iVar.f226002d = new y15.d();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        d1 d1Var2 = this.f19686p;
        if (d1Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        d1Var2.e().addView(thumbPlayerViewContainer, layoutParams);
        this.f19688r = (d53.b) D(d53.b.class);
        this.f19689s = (q43.e) D(q43.e.class);
        f53.a aVar = this.f19687q;
        if (aVar != null) {
            ((f53.i) aVar).f226001c = new n(new WeakReference(this));
        } else {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
    }

    @Override // l43.e, h53.c
    public void u() {
        K("onVerticalUIApply", new Object[0]);
        this.f19694x = -1.0f;
        this.f19695y = -1.0f;
        O(false);
    }

    @Override // l43.e, h53.c
    public void v() {
        K("onHorizontalUIApply", new Object[0]);
        this.f19694x = -1.0f;
        this.f19695y = -1.0f;
        O(false);
    }

    @Override // j53.d
    public void x(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        e eVar = (e) f(e.class);
        if (eVar != null) {
            ((h53.h) ((oh5.n) ((l) eVar).f19671t).getValue()).b();
        }
        n43.h hVar = (n43.h) f(n43.h.class);
        if (hVar != null) {
            hVar.t();
        }
    }

    @Override // f53.d
    public void y(View view, int i16, int i17) {
        kotlin.jvm.internal.o.g(view, "view");
        O(false);
    }

    @Override // f53.d
    public void z(f53.c state) {
        kotlin.jvm.internal.o.g(state, "state");
        J("change video ui, onStateChanged: " + state.name(), new Object[0]);
        int iOrdinal = state.ordinal();
        l43.p pVar = this.f19685o;
        if (iOrdinal == 1) {
            K("applyPlayingUI", new Object[0]);
            d1 d1Var = this.f19686p;
            if (d1Var == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            d1Var.c().setVisibility(8);
            d1 d1Var2 = this.f19686p;
            if (d1Var2 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            d1Var2.b().setVisibility(8);
            d1 d1Var3 = this.f19686p;
            if (d1Var3 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            d1Var3.e().setVisibility(0);
            e eVar = (e) pVar.a(e.class);
            if (eVar != null) {
                ((l) eVar).T(true);
            }
            Context context = G().getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                K("keep screen on", new Object[0]);
                activity.getWindow().addFlags(128);
            }
            q2 q2Var = this.f19690t;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            this.f19690t = kotlinx.coroutines.l.d(this.f19692v, null, null, new r(this, null), 3, null);
            return;
        }
        if (iOrdinal == 2) {
            K("applyRenderUI", new Object[0]);
            d1 d1Var4 = this.f19686p;
            if (d1Var4 == null) {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
            d1Var4.d().setVisibility(8);
            d1 d1Var5 = this.f19686p;
            if (d1Var5 != null) {
                d1Var5.e().setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.o.o("rootVB");
                throw null;
            }
        }
        if (iOrdinal != 3) {
            if (iOrdinal == 5) {
                K("applyStopUI", new Object[0]);
                P();
                return;
            } else {
                if (iOrdinal != 6) {
                    return;
                }
                M(this, null, 1, null);
                return;
            }
        }
        K("applyPauseUI", new Object[0]);
        e eVar2 = (e) pVar.a(e.class);
        if (eVar2 != null) {
            ((l) eVar2).T(false);
        }
        Context context2 = G().getContext();
        Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity2 != null) {
            K("release screen on", new Object[0]);
            activity2.getWindow().clearFlags(128);
        }
        q2 q2Var2 = this.f19690t;
        if (q2Var2 != null) {
            o2.a(q2Var2, null, 1, null);
        }
        this.f19690t = null;
    }
}
