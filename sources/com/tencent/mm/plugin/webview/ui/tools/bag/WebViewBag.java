package com.tencent.mm.plugin.webview.ui.tools.bag;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.nk;
import is4.a;
import wu0.f;
import yj4.b;
import yj4.d;
import yj4.e;
import yj4.j;
import yj4.k;
import yj4.l;
import yj4.p;
import yj4.q;
import yj4.s;
import yj4.t;

/* loaded from: classes9.dex */
public class WebViewBag extends FrameLayout {

    /* renamed from: v */
    public static final int f173910v = ((a.k(a3.f181960a) - e.f437408b) - e.f437410d) - e.f437411e;

    /* renamed from: d */
    public final WindowManager f173911d;

    /* renamed from: e */
    public View.OnClickListener f173912e;

    /* renamed from: f */
    public k f173913f;

    /* renamed from: g */
    public final ImageView f173914g;

    /* renamed from: h */
    public final WebViewBagBgView f173915h;

    /* renamed from: i */
    public final View f173916i;

    /* renamed from: m */
    public final q3 f173917m;

    /* renamed from: n */
    public final PointF f173918n;

    /* renamed from: o */
    public final Point f173919o;

    /* renamed from: p */
    public final Point f173920p;

    /* renamed from: q */
    public final Point f173921q;

    /* renamed from: r */
    public long f173922r;

    /* renamed from: s */
    public final Point f173923s;

    /* renamed from: t */
    public boolean f173924t;

    /* renamed from: u */
    public final Runnable f173925u;

    public WebViewBag(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f173918n = new PointF();
        this.f173919o = new Point();
        this.f173920p = new Point();
        this.f173921q = new Point();
        this.f173925u = new j(this);
        this.f173911d = (WindowManager) context.getSystemService("window");
        this.f173917m = new q3();
        this.f173923s = new Point(a.B(a3.f181960a), a.k(a3.f181960a));
        LayoutInflater.from(context).inflate(R.layout.d9r, this);
        this.f173914g = (ImageView) findViewById(R.id.h5n);
        WebViewBagBgView webViewBagBgView = (WebViewBagBgView) findViewById(R.id.agc);
        this.f173915h = webViewBagBgView;
        this.f173916i = findViewById(R.id.m7g);
        webViewBagBgView.setStartColor(context.getResources().getColor(R.color.aag));
        webViewBagBgView.setAngryColor(context.getResources().getColor(R.color.aaf));
    }

    public void b(int i16, int i17, long j16) {
        WebViewBagBgView webViewBagBgView = this.f173915h;
        webViewBagBgView.f173936q = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.WebViewBagBgView", "setAngryInfo:%d now:%d", Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis));
        webViewBagBgView.f173930h = i16;
        webViewBagBgView.f173929g = i17;
        webViewBagBgView.f173931i = j16;
        webViewBagBgView.a(jCurrentTimeMillis);
        if (j16 > jCurrentTimeMillis) {
            webViewBagBgView.postDelayed(new l(webViewBagBgView), j16 - jCurrentTimeMillis);
        } else {
            webViewBagBgView.f173936q = true;
        }
        webViewBagBgView.invalidate();
    }

    public final void c(int i16, int i17) {
        WindowManager windowManager = this.f173911d;
        if (windowManager != null) {
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
            layoutParams.x = i16;
            layoutParams.y = i17;
            try {
                windowManager.updateViewLayout(this, layoutParams);
            } catch (Throwable th6) {
                m2.n("MicroMsg.WebViewBag", th6, "", new Object[0]);
            }
        }
    }

    public void d() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setDuration(100L);
        animationSet.restrictDuration(150L);
        animationSet.setFillAfter(true);
        this.f173916i.startAnimation(animationSet);
    }

    public Point getLastTouchDownViewPos() {
        return this.f173919o;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        m2.j("MicroMsg.WebViewBag", "onConfigurationChanged orientation:%d", Integer.valueOf(configuration.orientation));
        Point point = this.f173923s;
        point.x = a.B(a3.f181960a);
        point.y = a.k(a3.f181960a);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        d dVar;
        boolean z16;
        float rawX;
        float rawY;
        float rawY2;
        if (!this.f173924t) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        Point point = this.f173919o;
        PointF pointF = this.f173918n;
        if (action != 0) {
            Point point2 = this.f173923s;
            if (action != 1) {
                if (action == 2) {
                    c((int) Math.max(Math.min((point.x + motionEvent.getRawX()) - pointF.x, point2.x), 0.0f), (int) Math.max(Math.min((point.y + motionEvent.getRawY()) - pointF.y, point2.y), 0.0f));
                }
            } else if (Math.abs(motionEvent.getRawX() - pointF.x) >= com.tencent.mm.sdk.platformtools.j.d(getContext(), 3.0f) || Math.abs(motionEvent.getRawY() - pointF.y) >= com.tencent.mm.sdk.platformtools.j.d(getContext(), 3.0f)) {
                float rawX2 = motionEvent.getRawX();
                float rawY3 = motionEvent.getRawY();
                Point point3 = this.f173920p;
                point3.x = (int) Math.max(Math.min((point.x + rawX2) - pointF.x, point2.x), 0.0f);
                point3.y = (int) Math.max(Math.min((point.y + rawY3) - pointF.y, point2.y), 0.0f);
                int width = point3.x + (getWidth() / 2);
                int i16 = point2.x;
                int i17 = i16 / 2;
                Point point4 = this.f173921q;
                if (width <= i17) {
                    point4.x = e.f437411e;
                } else {
                    point4.x = (i16 - getWidth()) - e.f437411e;
                }
                int i18 = point3.y;
                point4.y = i18;
                if (i18 == 0) {
                    point4.y = e.f437411e;
                } else {
                    int i19 = f173910v;
                    if (i18 > i19) {
                        point4.y = i19;
                    }
                }
                this.f173922r = System.currentTimeMillis();
                this.f173917m.postDelayed(this.f173925u, 5L);
                k kVar = this.f173913f;
                if (kVar != null) {
                    int i26 = point4.x;
                    int i27 = point4.y;
                    t tVar = ((q) kVar).f437428a;
                    tVar.k(19);
                    s sVar = tVar.f437444h;
                    sVar.f437434e = i26;
                    sVar.f437433d = i27;
                    sVar.a();
                }
            } else {
                View.OnClickListener onClickListener = this.f173912e;
                if (onClickListener != null) {
                    onClickListener.onClick(this);
                }
            }
        } else {
            pointF.x = motionEvent.getRawX();
            pointF.y = motionEvent.getRawY();
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
            point.x = layoutParams.x;
            point.y = layoutParams.y;
        }
        k kVar2 = this.f173913f;
        if (kVar2 != null && (dVar = ((q) kVar2).f437428a.f437441e) != null) {
            float rawX3 = motionEvent.getRawX();
            float rawY4 = motionEvent.getRawY();
            int action2 = motionEvent.getAction();
            PointF pointF2 = dVar.f437401d;
            if (action2 == 0) {
                pointF2.x = rawX3;
                pointF2.y = rawY4;
                dVar.f437400c = false;
                dVar.f437402e = false;
            } else if (action2 == 1) {
                if (dVar.f437402e) {
                    t tVar2 = ((p) dVar.f437399b).f437427a;
                    tVar2.k(17);
                    WebViewBag webViewBag = tVar2.f437440d;
                    Point lastTouchDownViewPos = webViewBag != null ? webViewBag.getLastTouchDownViewPos() : null;
                    tVar2.j();
                    if (lastTouchDownViewPos != null) {
                        int i28 = lastTouchDownViewPos.x;
                        s sVar2 = tVar2.f437444h;
                        sVar2.f437434e = i28;
                        sVar2.f437433d = lastTouchDownViewPos.y;
                        sVar2.a();
                    }
                } else if (dVar.f437403f) {
                    dVar.f437403f = false;
                    b bVar = dVar.f437398a;
                    bVar.getClass();
                    float f16 = e.f437413g;
                    TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, f16, 0.0f, f16);
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    AnimationSet animationSet = new AnimationSet(true);
                    animationSet.addAnimation(alphaAnimation);
                    animationSet.addAnimation(translateAnimation);
                    animationSet.setDuration(300L);
                    animationSet.setAnimationListener(new yj4.a(bVar));
                    bVar.f437394d.startAnimation(animationSet);
                    bVar.f437395e.startAnimation(animationSet);
                }
                dVar.f437400c = false;
                dVar.f437402e = false;
            } else if (action2 == 2) {
                if (dVar.f437400c) {
                    z16 = true;
                } else {
                    float f17 = rawX3 - pointF2.x;
                    float f18 = rawY4 - pointF2.y;
                    z16 = ((f17 * f17) + (f18 * f18)) - 900.0f > 0.0f;
                    dVar.f437400c = z16;
                }
                if (z16) {
                    if (!dVar.f437403f) {
                        int iC = nk.c(a3.f181960a);
                        m2.j("MicroMsg.BagIndicatorController", "getNavigationBarHeight height:%d", Integer.valueOf(iC));
                        e.f437407a = iC;
                        dVar.f437403f = true;
                        dVar.f437405h = a.B(a3.f181960a);
                        int iK = a.k(a3.f181960a);
                        dVar.f437404g = iK;
                        boolean z17 = dVar.f437405h > iK;
                        dVar.f437406i = z17;
                        m2.j("MicroMsg.BagCancelController", "updateOrientation mIsLandScape:%b", Boolean.valueOf(z17));
                        b bVar2 = dVar.f437398a;
                        bVar2.setVisibility(0);
                        float f19 = e.f437413g;
                        TranslateAnimation translateAnimation2 = new TranslateAnimation(f19, 0.0f, f19, 0.0f);
                        translateAnimation2.setFillAfter(true);
                        translateAnimation2.setDuration(200L);
                        bVar2.f437394d.startAnimation(translateAnimation2);
                        bVar2.f437395e.startAnimation(translateAnimation2);
                    }
                    boolean z18 = dVar.f437402e;
                    if (dVar.f437406i) {
                        rawX = (dVar.f437405h - motionEvent.getRawX()) - e.f437407a;
                        rawY = dVar.f437404g;
                        rawY2 = motionEvent.getRawY();
                    } else {
                        rawX = dVar.f437405h - motionEvent.getRawX();
                        rawY = dVar.f437404g - motionEvent.getRawY();
                        rawY2 = e.f437407a;
                    }
                    float f26 = rawY - rawY2;
                    if ((rawX * rawX) + (f26 * f26) < d.f437397j) {
                        dVar.f437402e = true;
                    } else {
                        dVar.f437402e = false;
                    }
                    boolean z19 = dVar.f437402e;
                    if (z19 != z18) {
                        b bVar3 = dVar.f437398a;
                        bVar3.getClass();
                        if (z19) {
                            bVar3.a(1.0f, e.f437414h);
                            Vibrator vibrator = bVar3.f437396f;
                            if (vibrator != null) {
                                vibrator.vibrate(10L);
                            }
                        } else {
                            bVar3.a(e.f437414h, 1.0f);
                        }
                    }
                }
            }
        }
        return true;
    }

    public void setIcon(String str) {
        f fVar = new f();
        fVar.f417299t = true;
        fVar.f417281b = true;
        fVar.f417286g = py2.a.a();
        fVar.f417294o = R.raw.webview_bag_default_icon;
        vu0.a.b().h(str, this.f173914g, fVar.a());
    }

    public void setListener(k kVar) {
        this.f173913f = kVar;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f173912e = onClickListener;
    }

    public void setTouchEnable(boolean z16) {
        m2.j("MicroMsg.WebViewBag", "setTouchEnable enable:%b", Boolean.valueOf(z16));
        this.f173924t = z16;
    }
}
