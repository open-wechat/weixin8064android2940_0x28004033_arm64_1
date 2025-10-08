package com.tencent.mm.plugin.appbrand.jsapi.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.widget.RelativeLayout;
import c71.a0;
import c71.g1;
import c71.h1;
import c71.m1;
import c71.o1;
import c71.p1;
import c71.s1;
import c71.z$$b;
import c71.z$$c;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.media.n1;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.a;
import java.util.Objects;
import u71.e;
import v55.n0;

/* loaded from: classes14.dex */
public class AppBrandVideoWrapper extends RelativeLayout implements o1, h1 {

    /* renamed from: y, reason: collision with root package name */
    public static final n0 f78642y = new n0(new z$$b());

    /* renamed from: z, reason: collision with root package name */
    public static final n0 f78643z = new n0(new z$$c());

    /* renamed from: d, reason: collision with root package name */
    public final Context f78644d;

    /* renamed from: e, reason: collision with root package name */
    public o1 f78645e;

    /* renamed from: f, reason: collision with root package name */
    public p1 f78646f;

    /* renamed from: g, reason: collision with root package name */
    public h1 f78647g;

    /* renamed from: h, reason: collision with root package name */
    public g1 f78648h;

    /* renamed from: i, reason: collision with root package name */
    public m1 f78649i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f78650m;

    /* renamed from: n, reason: collision with root package name */
    public long f78651n;

    /* renamed from: o, reason: collision with root package name */
    public float f78652o;

    /* renamed from: p, reason: collision with root package name */
    public int f78653p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f78654q;

    /* renamed from: r, reason: collision with root package name */
    public String f78655r;

    /* renamed from: s, reason: collision with root package name */
    public int f78656s;

    /* renamed from: t, reason: collision with root package name */
    public l f78657t;

    /* renamed from: u, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.media.o1 f78658u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f78659v;

    /* renamed from: w, reason: collision with root package name */
    public int f78660w;

    /* renamed from: x, reason: collision with root package name */
    public s1 f78661x;

    public AppBrandVideoWrapper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // c71.h1
    public void F(String str, String str2) {
        b("onVideoEnded", new Object[0]);
        h1 h1Var = this.f78647g;
        if (h1Var != null) {
            h1Var.F(str, str2);
        }
    }

    @Override // c71.h1
    public void J(String str, String str2, int i16, int i17) {
        b("onGetVideoSize[%d %d]", Integer.valueOf(i16), Integer.valueOf(i17));
        h1 h1Var = this.f78647g;
        if (h1Var != null) {
            h1Var.J(str, str2, i16, i17);
        }
    }

    @Override // c71.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        m2.s("MicroMsg.Video.AppBrandVideoWrapper", this.f78661x + " onError[%s %d, %d]", str3, Integer.valueOf(i16), Integer.valueOf(i17));
        h1 h1Var = this.f78647g;
        if (h1Var != null) {
            h1Var.M(str, str2, str3, i16, i17);
        }
    }

    @Override // c71.h1
    public void N(String str, String str2) {
        h1 h1Var = this.f78647g;
        if (h1Var != null) {
            h1Var.N(str, str2);
        }
    }

    @Override // c71.h1
    public void O(String str, String str2) {
        h1 h1Var = this.f78647g;
        if (h1Var != null) {
            h1Var.O(str, str2);
        }
    }

    @Override // c71.h1
    public void P(String str, long j16) {
        b("onPreloadedMetaData preloadSize:%d", Long.valueOf(j16));
        h1 h1Var = this.f78647g;
        if (h1Var != null) {
            h1Var.P(str, j16);
        }
    }

    @Override // c71.o1
    public boolean a(double d16, boolean z16) {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            return o1Var.a(d16, z16);
        }
        return false;
    }

    public final void b(String str, Object... objArr) {
        m2.j("MicroMsg.Video.AppBrandVideoWrapper", this.f78661x + " " + str, objArr);
    }

    @Override // c71.o1
    public void c() {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            o1Var.c();
        }
        if (this.f78659v) {
            this.f78658u.a();
        }
        setKeepScreenOn(false);
    }

    @Override // c71.o1
    public boolean d(float f16) {
        if (f16 <= 0.0f) {
            return false;
        }
        this.f78652o = f16;
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            return o1Var.d(f16);
        }
        return false;
    }

    @Override // c71.o1
    public void e() {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            o1Var.e();
        }
        if (this.f78659v) {
            this.f78658u.a();
        }
        setKeepScreenOn(false);
    }

    @Override // c71.o1
    public boolean f(double d16) {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            return o1Var.f(d16);
        }
        return false;
    }

    @Override // c71.o1
    public void g() {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            o1Var.g();
        }
    }

    @Override // c71.o1
    public int getCacheTimeSec() {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            return o1Var.getCacheTimeSec();
        }
        return 0;
    }

    @Override // c71.o1
    public int getCurrPosMs() {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            return o1Var.getCurrPosMs();
        }
        return 0;
    }

    @Override // c71.o1
    public int getCurrPosSec() {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            return o1Var.getCurrPosSec();
        }
        return 0;
    }

    @Override // c71.o1
    public int getPlayerType() {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            return o1Var.getPlayerType();
        }
        return 0;
    }

    public TextureView getTexture() {
        o1 o1Var = this.f78645e;
        if (o1Var == null || !(o1Var.getView() instanceof e)) {
            return null;
        }
        return ((e) this.f78645e.getView()).getVideoTexture();
    }

    @Override // c71.o1
    public int getVideoDurationSec() {
        o1 o1Var = this.f78645e;
        return o1Var != null ? o1Var.getVideoDurationSec() : this.f78653p;
    }

    @Override // c71.o1
    public View getView() {
        return this;
    }

    @Override // c71.h1
    public void h(String str, String str2) {
        b("onVideoPause", new Object[0]);
        setKeepScreenOn(false);
        if (this.f78659v) {
            this.f78658u.a();
        }
        h1 h1Var = this.f78647g;
        if (h1Var != null) {
            h1Var.h(str, str2);
        }
    }

    @Override // c71.o1
    public void i(boolean z16, String str, int i16) {
        this.f78653p = i16;
        this.f78654q = z16;
        PString pString = new PString();
        pString.value = str;
        if (!x8.K0(str) && pString.value.indexOf("file://") == 0) {
            pString.value = pString.value.substring(7);
        }
        this.f78655r = pString.value;
        o1 o1Var = this.f78645e;
        boolean z17 = false;
        if (o1Var == null) {
            p1 p1Var = this.f78646f;
            b("setVideoPath, videoViewFactory: " + p1Var.getName(), new Object[0]);
            o1 o1VarOc = p1Var.oc(this.f78644d, this.f78660w);
            this.f78645e = o1VarOc;
            s1 s1Var = this.f78661x;
            if (s1Var != null) {
                o1VarOc.setVideoContext(s1Var);
            }
            this.f78645e.setMinBufferDuration(this.f78651n);
            this.f78645e.setVideoSource(this.f78656s);
            this.f78645e.setIMMVideoViewCallback(this);
            z17 = true;
        } else {
            o1Var.stop();
        }
        setScaleType(this.f78649i);
        d(this.f78652o);
        setMute(this.f78650m);
        if (z17) {
            setVideoFooterView(this.f78648h);
            addView(this.f78645e.getView(), new RelativeLayout.LayoutParams(-1, -1));
        }
        this.f78645e.i(this.f78654q, this.f78655r, this.f78653p);
    }

    @Override // c71.o1
    public boolean isPlaying() {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            return o1Var.isPlaying();
        }
        return false;
    }

    @Override // c71.o1
    public boolean j() {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            return o1Var.j();
        }
        return false;
    }

    @Override // c71.h1
    public void k(String str, String str2) {
        b("onVideoPlay", new Object[0]);
        setKeepScreenOn(true);
        if (this.f78659v) {
            this.f78658u.requestFocus();
        }
        h1 h1Var = this.f78647g;
        if (h1Var != null) {
            h1Var.k(str, str2);
        }
    }

    @Override // c71.o1
    public void l() {
        b("preload video url %s", this.f78655r);
        if (x8.K0(this.f78655r)) {
            return;
        }
        this.f78645e.l();
    }

    @Override // c71.h1
    public void n(String str, String str2) {
        b("onPrepared", new Object[0]);
        h1 h1Var = this.f78647g;
        if (h1Var != null) {
            h1Var.n(str, str2);
        }
    }

    @Override // c71.o1
    public boolean pause() {
        if (this.f78645e == null) {
            return false;
        }
        setKeepScreenOn(false);
        return this.f78645e.pause();
    }

    @Override // c71.o1
    public boolean play() {
        if (this.f78645e == null) {
            return false;
        }
        setKeepScreenOn(true);
        return this.f78645e.play();
    }

    @Override // c71.o1
    public void setCover(Bitmap bitmap) {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            o1Var.setCover(bitmap);
        }
    }

    public void setFocusAudio(boolean z16) {
        this.f78659v = z16;
    }

    @Override // c71.o1
    public void setFullDirection(int i16) {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            o1Var.setFullDirection(i16);
        }
    }

    public void setHostComponent(l lVar) {
        this.f78657t = lVar;
    }

    @Override // c71.o1
    public void setIMMVideoViewCallback(h1 h1Var) {
        this.f78647g = h1Var;
    }

    @Override // c71.o1
    public void setIsShowBasicControls(boolean z16) {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            o1Var.setIsShowBasicControls(z16);
        }
    }

    @Override // android.view.View
    public void setKeepScreenOn(boolean z16) {
        Objects.toString(this.f78661x);
        super.setKeepScreenOn(z16);
    }

    @Override // c71.o1
    public void setMinBufferDuration(long j16) {
        this.f78651n = j16;
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            o1Var.setMinBufferDuration(j16);
        }
    }

    @Override // c71.o1
    public void setMute(boolean z16) {
        this.f78650m = z16;
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            o1Var.setMute(z16);
        }
    }

    public void setMyVideoViewFactory(p1 p1Var) {
        b("setMyVideoViewFactory, videoViewFactory: " + p1Var.getName(), new Object[0]);
        this.f78646f = p1Var;
    }

    public void setPlayerHint(int i16) {
        b("setPlayerHint, playerHint: " + i16, new Object[0]);
        this.f78660w = i16;
    }

    @Override // c71.o1
    public void setScaleType(m1 m1Var) {
        this.f78649i = m1Var;
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            o1Var.setScaleType(m1Var);
        }
    }

    @Override // c71.o1
    public void setVideoContext(s1 s1Var) {
        this.f78661x = s1Var;
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            o1Var.setVideoContext(s1Var);
        }
    }

    @Override // c71.o1
    public void setVideoFooterView(g1 g1Var) {
        this.f78648h = g1Var;
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            o1Var.setVideoFooterView(g1Var);
        }
    }

    @Override // c71.o1
    public void setVideoSource(int i16) {
        this.f78656s = i16;
    }

    @Override // c71.o1
    public void start() {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            o1Var.start();
            setKeepScreenOn(true);
        }
    }

    @Override // c71.o1
    public void stop() {
        o1 o1Var = this.f78645e;
        if (o1Var != null) {
            o1Var.stop();
            if (this.f78659v) {
                this.f78658u.a();
            }
            setKeepScreenOn(false);
        }
    }

    public AppBrandVideoWrapper(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f78646f = null;
        this.f78649i = m1.CONTAIN;
        this.f78650m = false;
        this.f78651n = 10000L;
        this.f78652o = -1.0f;
        this.f78656s = 0;
        this.f78657t = null;
        this.f78659v = true;
        this.f78660w = 0;
        this.f78661x = null;
        this.f78644d = context;
        this.f78646f = (p1) f78642y.b();
        this.f78658u = ((n1) f78643z.b()).S8(new a() { // from class: c71.z$$a
            @Override // di5.a
            public final Object invoke() {
                return this.f19988d.f78657t;
            }
        }, new a0(this));
    }
}
