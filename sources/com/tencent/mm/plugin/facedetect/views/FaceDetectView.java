package com.tencent.mm.plugin.facedetect.views;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetect.model.t0;
import com.tencent.mm.plugin.facedetect.model.y;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import lz1.g;
import lz1.h;
import lz1.i;
import ot4.d;
import pz1.n;
import pz1.p;
import pz1.q;
import pz1.s;
import pz1.x;

/* loaded from: classes13.dex */
public class FaceDetectView extends RelativeLayout {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f94582w = 0;

    /* renamed from: d, reason: collision with root package name */
    public FaceDetectCameraView f94583d;

    /* renamed from: e, reason: collision with root package name */
    public FaceDetectDecorView f94584e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f94585f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f94586g;

    /* renamed from: h, reason: collision with root package name */
    public ViewGroup f94587h;

    /* renamed from: i, reason: collision with root package name */
    public x f94588i;

    /* renamed from: m, reason: collision with root package name */
    public i f94589m;

    /* renamed from: n, reason: collision with root package name */
    public String f94590n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f94591o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f94592p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f94593q;

    /* renamed from: r, reason: collision with root package name */
    public long f94594r;

    /* renamed from: s, reason: collision with root package name */
    public long f94595s;

    /* renamed from: t, reason: collision with root package name */
    public long f94596t;

    /* renamed from: u, reason: collision with root package name */
    public Animation f94597u;

    /* renamed from: v, reason: collision with root package name */
    public View f94598v;

    public FaceDetectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void a(FaceDetectView faceDetectView, g gVar) {
        boolean z16;
        faceDetectView.getClass();
        if (gVar == null) {
            m2.e("MicroMsg.FaceDetectView", "hy: motion eat but no data", null);
            return;
        }
        int i16 = gVar.f301487a;
        if (i16 > 0) {
            x xVar = faceDetectView.f94588i;
            z16 = true;
            if (xVar != null) {
                FaceDetectUI faceDetectUI = (FaceDetectUI) xVar;
                if (i16 == 1) {
                    faceDetectUI.f94545s.a(null);
                }
            }
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        String string = gVar.f301489c;
        faceDetectView.e(string != null ? string : faceDetectView.getContext().getString(R.string.c6l));
        x xVar2 = faceDetectView.f94588i;
        if (xVar2 != null) {
            if (string == null) {
                string = faceDetectView.getContext().getString(R.string.c6l);
            }
            ((FaceDetectUI) xVar2).M6(gVar.f301488b, string);
        }
    }

    public static void b(FaceDetectView faceDetectView) {
        i iVar = faceDetectView.f94589m;
        if (iVar == null || !iVar.i()) {
            return;
        }
        m2.j("MicroMsg.FaceDetectView", "hy: meet require", null);
        faceDetectView.f94583d.G();
        faceDetectView.f94592p = true;
        long j16 = faceDetectView.f94595s;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        m2.j("MicroMsg.FaceDetectView", "hy: current motion used time: %d", Long.valueOf(jElapsedRealtime));
        long j17 = faceDetectView.f94594r;
        if (jElapsedRealtime < j17 - 5) {
            x3.i(new q(faceDetectView), j17 - jElapsedRealtime);
        } else {
            if (faceDetectView.f94588i == null || faceDetectView.f94591o) {
                return;
            }
            ((FaceDetectUI) faceDetectView.f94588i).M6(0, "");
        }
    }

    public final void c() {
        this.f94585f.setText("");
        this.f94585f.setVisibility(4);
    }

    public void d(boolean z16, String str) {
        if (z16) {
            d.b(new p(this, str), "face_detect_set_backgroud");
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setInterpolator(new LinearInterpolator());
        alphaAnimation.setDuration(500L);
        alphaAnimation.setFillAfter(true);
        this.f94598v.startAnimation(alphaAnimation);
    }

    public final void e(String str) {
        boolean z16 = x8.f182599a;
        if ((str == null ? "" : str).equals(this.f94585f.getText().toString())) {
            return;
        }
        this.f94585f.setText(str);
        this.f94585f.setVisibility(0);
        this.f94585f.setAnimation(this.f94597u);
    }

    public void f(boolean z16, t0 t0Var) {
        i iVar = this.f94589m;
        if (iVar != null) {
            iVar.h();
        }
        if (this.f94591o) {
            m2.s("MicroMsg.FaceDetectView", "hy: already end", null);
            return;
        }
        this.f94591o = true;
        if (!z16) {
            FaceDetectCameraView faceDetectCameraView = this.f94583d;
            if (faceDetectCameraView != null) {
                faceDetectCameraView.G();
                y.INSTANCE.f94508d.f94510i.a();
            }
        } else if (this.f94583d != null) {
            y.f94506f.postToWorker(new s(this, t0Var));
        }
        m2.j("MicroMsg.FaceDetectView", "hy: stopped capture face", null);
        c();
    }

    public int getCameraBestHeight() {
        return this.f94583d.getEncodeVideoBestSize().y;
    }

    public int getCameraBestWidth() {
        return this.f94583d.getEncodeVideoBestSize().x;
    }

    public int getCameraPreivewWidth() {
        return this.f94583d.getPreviewWidth();
    }

    public int getCameraPreviewHeight() {
        return this.f94583d.getPreviewHeight();
    }

    public int getCameraRotation() {
        return this.f94583d.getCameraRotation();
    }

    public h getCurrentMotionCancelInfo() {
        i iVar = this.f94589m;
        return iVar != null ? iVar.a() : new h(90004, "user cancelled in processing");
    }

    public Bitmap getPreviewBm() {
        return this.f94583d.getPreviewBm();
    }

    public void setBusinessTip(String str) {
        this.f94590n = str;
    }

    public void setCallback(x xVar) {
        this.f94588i = xVar;
    }

    public void setErrTextView(TextView textView) {
        this.f94585f = textView;
    }

    public FaceDetectView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        Animation animationLoadAnimation = null;
        this.f94583d = null;
        this.f94584e = null;
        this.f94585f = null;
        this.f94586g = null;
        this.f94587h = null;
        this.f94588i = null;
        this.f94591o = false;
        this.f94592p = false;
        a3.f181960a.getString(R.string.jin);
        this.f94593q = true;
        this.f94594r = -1L;
        this.f94595s = -1L;
        this.f94596t = -1L;
        this.f94598v = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.cv_, (ViewGroup) null, false);
        addView(viewInflate);
        this.f94583d = (FaceDetectCameraView) viewInflate.findViewById(R.id.b5a);
        this.f94584e = (FaceDetectDecorView) viewInflate.findViewById(R.id.gzw);
        this.f94598v = viewInflate.findViewById(R.id.gq5);
        this.f94583d.setCallback(new n(this));
        Context context2 = getContext();
        if (context2 == null) {
            m2.e("MicroMsg.MMAnimationEffectLoader", "hy: context is null.", null);
        } else {
            animationLoadAnimation = AnimationUtils.loadAnimation(context2, R.anim.f34580w);
            animationLoadAnimation.setInterpolator(new lw4.i());
        }
        this.f94597u = animationLoadAnimation;
    }
}
