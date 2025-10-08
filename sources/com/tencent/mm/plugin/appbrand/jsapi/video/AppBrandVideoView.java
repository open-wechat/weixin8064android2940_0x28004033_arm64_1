package com.tencent.mm.plugin.appbrand.jsapi.video;

import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import c71.f1;
import c71.h1;
import c71.i;
import c71.j;
import c71.k;
import c71.m;
import c71.m1;
import c71.o;
import c71.o1;
import c71.q;
import c71.r;
import c71.s;
import c71.s1;
import c71.t;
import c71.u;
import c71.v;
import c71.w;
import c71.x;
import c71.x1;
import c71.y;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.video.danmu.DanmuView;
import com.tencent.mm.plugin.appbrand.jsapi.video.ui.AppBrandDotPercentIndicator;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import k71.a;
import k71.b;
import k71.d;
import l71.f;
import l71.p;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import s71.c;
import s71.e;
import wt0.d0;
import zc1.k0;
import zc1.z;

/* loaded from: classes14.dex */
public class AppBrandVideoView extends RelativeLayout {

    /* renamed from: x1 */
    public static final /* synthetic */ int f78608x1 = 0;
    public boolean A;
    public boolean B;
    public p C;
    public boolean D;
    public boolean E;
    public e F;
    public y G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public double f78609J;
    public int K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean P;
    public boolean Q;
    public boolean R;
    public int S;
    public String T;
    public boolean U;
    public boolean V;
    public boolean W;

    /* renamed from: d */
    public int f78610d;

    /* renamed from: e */
    public RelativeLayout f78611e;

    /* renamed from: f */
    public final o1 f78612f;

    /* renamed from: g */
    public TextView f78613g;

    /* renamed from: h */
    public DanmuView f78614h;

    /* renamed from: i */
    public f1 f78615i;

    /* renamed from: l1 */
    public boolean f78616l1;

    /* renamed from: m */
    public View f78617m;

    /* renamed from: n */
    public View f78618n;

    /* renamed from: o */
    public TextView f78619o;

    /* renamed from: p */
    public LinearLayout f78620p;

    /* renamed from: p0 */
    public boolean f78621p0;

    /* renamed from: p1 */
    public boolean f78622p1;

    /* renamed from: q */
    public AppBrandDotPercentIndicator f78623q;

    /* renamed from: q1 */
    public boolean f78624q1;

    /* renamed from: r */
    public TextView f78625r;

    /* renamed from: r1 */
    public e4 f78626r1;

    /* renamed from: s */
    public ImageView f78627s;

    /* renamed from: s1 */
    public int f78628s1;

    /* renamed from: t */
    public ImageView f78629t;

    /* renamed from: t1 */
    public final int f78630t1;

    /* renamed from: u */
    public ImageView f78631u;

    /* renamed from: u1 */
    public h1 f78632u1;

    /* renamed from: v */
    public ImageView f78633v;

    /* renamed from: v1 */
    public s1 f78634v1;

    /* renamed from: w */
    public FrameLayout f78635w;

    /* renamed from: w1 */
    public int f78636w1;

    /* renamed from: x */
    public String f78637x;

    /* renamed from: x0 */
    public boolean f78638x0;

    /* renamed from: y */
    public int f78639y;

    /* renamed from: y0 */
    public boolean f78640y0;

    /* renamed from: z */
    public l f78641z;

    /* JADX WARN: Multi-variable type inference failed */
    public AppBrandVideoView(Context context, View view) {
        super(context);
        this.f78610d = -1;
        this.f78640y0 = false;
        this.f78616l1 = true;
        this.f78622p1 = false;
        this.f78624q1 = false;
        this.f78628s1 = 0;
        this.f78630t1 = -16777216;
        this.f78634v1 = null;
        this.f78612f = (o1) view;
        j(context);
        this.f78611e.addView(view);
    }

    public static void a(AppBrandVideoView appBrandVideoView) {
        boolean zA = appBrandVideoView.f78615i.A();
        if (appBrandVideoView.B && appBrandVideoView.P && appBrandVideoView.f78616l1 && !zA && !appBrandVideoView.n()) {
            if (!(appBrandVideoView.f78617m.getVisibility() == 0)) {
                appBrandVideoView.f78635w.setVisibility(0);
                return;
            }
        }
        appBrandVideoView.f78635w.setVisibility(8);
    }

    private void setCover(String str) {
        if (x8.K0(str)) {
            return;
        }
        if (x8.K0(this.L)) {
            k0.a().postToWorker(new q(this, str));
        } else {
            o("setCover mCoverUrl not null", new Object[0]);
        }
    }

    public boolean b(String str, String str2) {
        if (this.f78614h == null) {
            p(" addDanmaku mDanmakuView null", new Object[0]);
            l();
        }
        int iA = z.a(str2);
        if (iA == 0) {
            iA = -1;
        }
        a aVar = new a(getContext(), new SpannableString(str), iA, 0, 3.0f, this.f78612f.getCurrPosSec());
        DanmuView danmuView = this.f78614h;
        synchronized (danmuView.f78672q) {
            ((LinkedList) danmuView.f78672q).offerFirst(aVar);
            ((t0) t0.f344539d).h(new d(danmuView, aVar), "DanmuView-addItemToWaitingHead");
        }
        return true;
    }

    public final void c(boolean z16) throws JSONException {
        p pVar = this.C;
        if (pVar == null) {
            return;
        }
        int i16 = this.f78639y;
        int i17 = this.f78636w1;
        pVar.getClass();
        try {
            m2.j("MicroMsg.Video.JsApiVideoCallback", "onVideoFullScreenChange videoPlayerId=%d isFullScreen=%b direction:%d", Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(i17));
            JSONObject jSONObjectB = pVar.b();
            jSONObjectB.put("fullScreen", z16);
            jSONObjectB.put("videoPlayerId", i16);
            jSONObjectB.put(TencentLocation.EXTRA_DIRECTION, i17);
            pVar.a(new f(null), jSONObjectB);
        } catch (JSONException e16) {
            m2.e("MicroMsg.Video.JsApiVideoCallback", "onVideoFullScreenChange e=%s", e16);
        }
    }

    public final boolean d() {
        if (!(this.f78617m.getVisibility() == 0)) {
            if (!m() && this.D) {
                return true;
            }
            if (m() && this.E) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        if (!this.N || this.f78612f.j()) {
            return false;
        }
        return !(this.f78617m.getVisibility() == 0);
    }

    public void f() {
        o("clean", new Object[0]);
        y();
        this.f78612f.c();
        DanmuView danmuView = this.f78614h;
        if (danmuView != null) {
            danmuView.f78675t = 3;
            danmuView.b();
            ((LinkedList) danmuView.f78673r).clear();
            danmuView.invalidate();
        }
        this.f78615i.onDestroy();
        e4 e4Var = this.f78626r1;
        if (e4Var != null) {
            e4Var.d();
        }
    }

    public void g(boolean z16) {
        o("enableProgressGesture %b", Boolean.valueOf(z16));
        this.N = z16;
    }

    public int getCacheTimeSec() {
        o1 o1Var = this.f78612f;
        if (o1Var != null) {
            return o1Var.getCacheTimeSec();
        }
        return 0;
    }

    public p getCallback() {
        return this.C;
    }

    public String getCookieData() {
        return this.f78637x;
    }

    public int getCurrPosMs() {
        return this.f78612f.getCurrPosMs();
    }

    public int getCurrPosSec() {
        return this.f78612f.getCurrPosSec();
    }

    public int getDuration() {
        int i16 = this.K;
        return i16 > 0 ? i16 : this.f78612f.getVideoDurationSec();
    }

    public final String h(int i16) {
        return q(i16 / 60) + ":" + q(i16 % 60);
    }

    public final void i() {
        this.f78615i.z();
    }

    public final void j(Context context) {
        LayoutInflater.from(context).inflate(R.layout.hg, this);
        setBackgroundColor(this.f78630t1);
        this.f78611e = (RelativeLayout) findViewById(R.id.p0x);
        this.f78613g = (TextView) findViewById(R.id.lbi);
        this.f78617m = findViewById(R.id.ckn);
        this.f78618n = findViewById(R.id.clb);
        this.f78619o = (TextView) findViewById(R.id.clh);
        this.f78620p = (LinearLayout) findViewById(R.id.nc);
        this.f78623q = (AppBrandDotPercentIndicator) findViewById(R.id.nd);
        this.f78625r = (TextView) findViewById(R.id.n_);
        this.f78627s = (ImageView) findViewById(R.id.nb);
        this.f78629t = (ImageView) findViewById(R.id.cki);
        this.f78631u = (ImageView) findViewById(R.id.kxe);
        this.f78633v = (ImageView) findViewById(R.id.kxd);
        this.f78635w = (FrameLayout) findViewById(R.id.kxf);
        this.f78623q.setDotsNum(8);
        ((ImageView) findViewById(R.id.cla)).setOnClickListener(new o(this));
        this.F = new e(getContext(), this, new s(this));
        this.f78612f.setIMMVideoViewCallback(new t(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void k(f1 f1Var) {
        this.f78615i = f1Var;
        if ((f1Var instanceof View) && f1Var != 0) {
            View view = (View) f1Var;
            if (view.getId() != -1) {
                view.setId(R.id.a0w);
            }
        }
        this.f78615i.hide();
        this.f78615i.setFullScreenBtnOnClickListener(new v(this));
        this.f78615i.setIplaySeekCallback(new w(this));
        this.f78615i.setOnPlayButtonClickListener(new x(this));
        this.f78615i.setStatePorter(new i(this));
        this.f78615i.setMuteBtnOnClickListener(new j(this));
        this.f78615i.setExitFullScreenBtnOnClickListener(new k(this));
        this.f78615i.x(new c71.l(this));
        this.f78615i.setOnUpdateProgressLenListener(new m(this));
    }

    public final void l() {
        DanmuView danmuView = (DanmuView) findViewById(R.id.cqa);
        this.f78614h = danmuView;
        danmuView.setDanmuViewCallBack(new u(this));
        DanmuView danmuView2 = this.f78614h;
        danmuView2.f78666h = 0.0f;
        danmuView2.f78667i = 0.8f;
        danmuView2.setMaxRunningPerRow(5);
        this.f78614h.setPickItemInterval(200);
        DanmuView danmuView3 = this.f78614h;
        danmuView3.f78675t = 4;
        danmuView3.invalidate();
        Object obj = this.f78612f;
        if (obj != null) {
            if (((View) obj).getHeight() > 0) {
                this.f78614h.setMaxRow((int) (((int) (this.f78614h.getYOffset() * r0.getHeight())) / (is4.a.b(getContext(), 18) * 2.0f)));
            }
        }
    }

    public boolean m() {
        y yVar = this.G;
        if (yVar == null) {
            p("isInFullScreen mFullScreenDelegate null", new Object[0]);
            return false;
        }
        com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.d dVar = (com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.d) yVar;
        ba baVar = (ba) dVar.f78697a.q(dVar.f78698b);
        int i16 = baVar.f81399i;
        int i17 = dVar.f78699c;
        return i16 == i17 || baVar.f81394d == i17;
    }

    public final boolean n() {
        return this.H || this.f78612f.j();
    }

    public final void o(String str, Object... objArr) {
        m2.j("MicroMsg.Video.AppBrandVideoView", this.f78634v1 + " " + str, objArr);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zE;
        if (this.W) {
            zE = true;
        } else {
            zE = e();
            if (!d()) {
                zE = false;
            }
        }
        if (!zE) {
            if (motionEvent.getAction() == 0 && this.B && this.f78617m.getVisibility() != 0) {
                this.f78615i.F();
                if (this.V) {
                    i();
                }
            }
            if (this.M) {
                return true;
            }
            return super.onTouchEvent(motionEvent);
        }
        e eVar = this.F;
        if (eVar != null) {
            s71.d dVar = eVar.f352753e;
            dVar.getClass();
            int actionMasked = motionEvent.getActionMasked();
            Context context = eVar.f352749a;
            if (actionMasked == 0) {
                eVar.f352756h = motionEvent.getRawX();
                eVar.f352755g = ((AudioManager) context.getSystemService("audio")).getStreamVolume(3);
                eVar.f352754f = x1.b(context);
            }
            GestureDetector gestureDetector = eVar.f352752d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEvent);
            Collections.reverse(arrayList);
            ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/video/ui/VideoPlayerGestureController", "handleTouchEvent", "(Landroid/view/MotionEvent;)V", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/appbrand/jsapi/video/ui/VideoPlayerGestureController", "handleTouchEvent", "(Landroid/view/MotionEvent;)V", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            if (actionMasked == 1 || actionMasked == 3) {
                c cVar = eVar.f352751c;
                if (cVar == c.FastBackwardOrForward) {
                    int i16 = eVar.f352758j;
                    float rawX = motionEvent.getRawX() - eVar.f352756h;
                    AppBrandVideoView appBrandVideoView = ((s) dVar).f19968a;
                    if (appBrandVideoView.e()) {
                        appBrandVideoView.f78613g.setVisibility(8);
                        appBrandVideoView.f78615i.B();
                        appBrandVideoView.o("onEndDragProgress: dragPosition=%d currentPositon=%d totalDistanceX=%s", Integer.valueOf(i16), Integer.valueOf(appBrandVideoView.f78612f.getCurrPosSec()), Float.valueOf(rawX));
                        appBrandVideoView.u(i16, false);
                    }
                    eVar.f352757i = -1;
                    eVar.f352758j = 0;
                    eVar.f352756h = 0.0f;
                } else if (cVar == c.Volume) {
                    ((AudioManager) context.getSystemService("audio")).getStreamMaxVolume(3);
                    s sVar = (s) dVar;
                    if (sVar.f19968a.d()) {
                        AppBrandVideoView appBrandVideoView2 = sVar.f19968a;
                        appBrandVideoView2.f78620p.setVisibility(8);
                        appBrandVideoView2.f78615i.B();
                    }
                } else if (cVar == c.Brightness) {
                    s sVar2 = (s) dVar;
                    if (sVar2.f19968a.d()) {
                        AppBrandVideoView appBrandVideoView3 = sVar2.f19968a;
                        appBrandVideoView3.f78620p.setVisibility(8);
                        appBrandVideoView3.f78615i.B();
                    }
                }
                eVar.f352751c = c.None;
            }
        }
        return true;
    }

    public final void p(String str, Object... objArr) {
        m2.s("MicroMsg.Video.AppBrandVideoView", this.f78634v1 + " " + str, objArr);
    }

    public final String q(int i16) {
        if (i16 < 10) {
            return "0" + i16;
        }
        return i16 + "";
    }

    public void r() {
        o("onUIResume", new Object[0]);
        if (!this.f78640y0) {
            this.f78612f.g();
        } else {
            o("onUIResume, should skip ui resume", new Object[0]);
            this.f78640y0 = false;
        }
    }

    public void s(boolean z16, int i16) throws JSONException {
        o("operateFullScreen toFullScreen:%b direction:%d", Boolean.valueOf(z16), Integer.valueOf(i16));
        if (this.G == null) {
            p("operateFullScreen mFullScreenDelegate null", new Object[0]);
            return;
        }
        if (z16 == m()) {
            o("operateFullScreen current same", new Object[0]);
            return;
        }
        if (i16 == -1) {
            i16 = this.f78610d;
            if (i16 == -1) {
                i16 = 90;
            }
            o("operateFullScreen target direction:%d", Integer.valueOf(i16));
        }
        if (z16) {
            this.f78636w1 = i16;
            com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.d dVar = (com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.d) this.G;
            ((ba) dVar.f78697a.q(dVar.f78698b)).i(dVar.f78699c, dVar.f78700d, i16);
            this.f78615i.v();
            c(true);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.d dVar2 = (com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.d) this.G;
        ((ba) dVar2.f78697a.q(dVar2.f78698b)).j(dVar2.f78699c);
        this.f78615i.G();
    }

    public void setAutoPauseIfNavigate(boolean z16) {
        this.f78621p0 = z16;
    }

    public void setAutoPauseIfOpenNative(boolean z16) {
        this.f78638x0 = z16;
    }

    public void setAutoPlay(boolean z16) {
        o("setAutoPlay %b", Boolean.valueOf(z16));
        this.A = z16;
    }

    public void setCallback(p pVar) {
        this.C = pVar;
    }

    public void setComponent(l lVar) {
        this.f78641z = lVar;
        lVar.getAppId();
        o1 o1Var = this.f78612f;
        if (o1Var instanceof AppBrandVideoWrapper) {
            ((AppBrandVideoWrapper) o1Var).setHostComponent(lVar);
        }
    }

    public void setConsumeTouchEvent(boolean z16) {
        o("setConsumeTouchEvent game=%s", Boolean.valueOf(z16));
        this.M = z16;
    }

    public void setCookieData(String str) {
        this.f78637x = str;
    }

    public void setDanmakuEnable(boolean z16) {
        o("setDanmakuEnable %b", Boolean.valueOf(z16));
        this.f78615i.setDanmakuBtnOpen(z16);
    }

    public void setDanmakuItemList(JSONArray jSONArray) {
        a aVar;
        if (jSONArray == null) {
            return;
        }
        o("setDanmakuItemList length=%d", Integer.valueOf(jSONArray.length()));
        if (this.f78614h == null) {
            p("setDanmakuItemList mDanmakuView null", new Object[0]);
            l();
        }
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
            if (jSONObjectOptJSONObject == null) {
                aVar = null;
            } else {
                int iOptInt = jSONObjectOptJSONObject.optInt("time", 0);
                String strOptString = jSONObjectOptJSONObject.optString(MimeTypes.BASE_TYPE_TEXT, "");
                int iA = z.a(jSONObjectOptJSONObject.optString("color", ""));
                if (iA == 0) {
                    iA = -1;
                }
                aVar = new a(getContext(), new SpannableString(strOptString), iA, 0, 3.0f, iOptInt);
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        DanmuView danmuView = this.f78614h;
        danmuView.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            danmuView.f78676u = true;
        } else {
            danmuView.post(new b(danmuView));
        }
        danmuView.b();
        ((LinkedList) danmuView.f78673r).clear();
        danmuView.f();
        if (arrayList.isEmpty()) {
            danmuView.g();
        } else {
            ((t0) t0.f344539d).p(new k71.e(danmuView, arrayList));
            danmuView.g();
        }
    }

    public void setDuration(int i16) {
        if (i16 <= 0) {
            o("setDuration error duration=%d", Integer.valueOf(i16));
        } else {
            this.f78619o.setText(h(i16));
            this.K = i16;
        }
    }

    public void setEnablePlayGesture(boolean z16) {
        o("setEnablePlayGesture %b", Boolean.valueOf(z16));
        this.W = z16;
    }

    public void setFullScreenDelegate(y yVar) {
        this.G = yVar;
    }

    public void setFullScreenDirection(int i16) {
        o("setFullScreenDirection %d", Integer.valueOf(i16));
        this.f78610d = i16;
    }

    public void setFullScreenState(boolean z16) {
        if (z16) {
            this.f78615i.v();
        } else {
            this.f78615i.G();
        }
    }

    public void setIMMVideoViewCallback(h1 h1Var) {
        this.f78632u1 = h1Var;
    }

    public void setInitialTime(double d16) {
        o("setInitialTime %s", Double.valueOf(d16));
        this.f78609J = d16;
    }

    public void setIsEnableBottomProgressBar(boolean z16) {
        this.f78616l1 = z16;
    }

    public void setIsShowBasicControls(boolean z16) {
        o("setIsShowBasicControls %b", Boolean.valueOf(z16));
        this.B = z16;
        f1 f1Var = this.f78615i;
        if (f1Var != null) {
            if (z16) {
                f1Var.C();
            } else {
                f1Var.hide();
            }
        }
    }

    public void setLoop(boolean z16) {
        o("setLoop %b", Boolean.valueOf(z16));
        this.I = z16;
    }

    public void setMinBufferDuration(long j16) {
        o1 o1Var = this.f78612f;
        if (o1Var != null) {
            o1Var.setMinBufferDuration(j16);
        }
    }

    public void setMute(boolean z16) {
        o("setMute %b", Boolean.valueOf(z16));
        this.U = z16;
        this.f78612f.setMute(z16);
        this.f78615i.setMuteBtnState(z16);
    }

    public void setObjectFit(String str) {
        o("setObjectFit %s", str);
        boolean zEqualsIgnoreCase = "fill".equalsIgnoreCase(str);
        o1 o1Var = this.f78612f;
        if (zEqualsIgnoreCase) {
            o1Var.setScaleType(m1.FILL);
            this.f78629t.setScaleType(ImageView.ScaleType.FIT_XY);
        } else if ("cover".equalsIgnoreCase(str)) {
            o1Var.setScaleType(m1.COVER);
            this.f78629t.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            o1Var.setScaleType(m1.CONTAIN);
            this.f78629t.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }

    public void setPageGesture(boolean z16) {
        o("setPageGesture %b", Boolean.valueOf(z16));
        this.D = z16;
    }

    public void setPageGestureInFullscreen(boolean z16) {
        o("setPageGestureInFullscreen %b", Boolean.valueOf(z16));
        this.E = z16;
    }

    public void setPlayBtnPosition(String str) {
        o("setPlayBtnPosition %s", str);
        if (x8.K0(str) || !str.equalsIgnoreCase("center")) {
            this.f78615i.setPlayBtnInCenterPosition(false);
        } else {
            this.f78615i.setPlayBtnInCenterPosition(true);
        }
    }

    public void setShowCenterPlayBtn(boolean z16) {
        f1 f1Var;
        o("setShowCenterPlayBtn %b", Boolean.valueOf(z16));
        this.R = z16;
        View view = this.f78617m;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView", "setShowCenterPlayBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView", "setShowCenterPlayBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f78618n;
        int i17 = z16 ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView", "setShowCenterPlayBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView", "setShowCenterPlayBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!this.R || (f1Var = this.f78615i) == null) {
            return;
        }
        f1Var.hide();
    }

    public void setShowControlProgress(boolean z16) {
        o("setShowControlProgress %b", Boolean.valueOf(z16));
        this.f78615i.setShowControlProgress(z16 && !n());
    }

    public void setShowDanmakuBtn(boolean z16) {
        o("setShowDanmakuBtn %b", Boolean.valueOf(z16));
        if (z16) {
            if (this.f78614h == null) {
                l();
            }
            this.f78615i.setDanmakuBtnOnClickListener(new r(this));
        }
        this.f78615i.setShowDanmakuBtn(z16);
    }

    public void setShowFullScreenBtn(boolean z16) {
        o("setShowFullScreenBtn %b", Boolean.valueOf(z16));
        this.f78615i.setShowFullScreenBtn(z16);
    }

    public void setShowMuteBtn(boolean z16) {
        o("showMuteBtn %b", Boolean.valueOf(z16));
        this.f78615i.setShowMuteBtn(z16);
    }

    public void setShowPlayBtn(boolean z16) {
        o("setShowPlayBtn %b", Boolean.valueOf(z16));
        this.f78615i.setShowPlayBtn(z16);
    }

    public void setShowPoster(boolean z16) {
        o("setShowPoster %b", Boolean.valueOf(z16));
        View view = this.f78617m;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView", "setShowPoster", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView", "setShowPoster", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void setShowProgress(boolean z16) {
        o("setShowProgress %b", Boolean.valueOf(z16));
        this.P = z16;
        this.f78615i.setShowProgress((z16 || this.Q) && !n());
    }

    public void setShowProgressBarInControlMode(boolean z16) {
        o("setShowProgressInControlMode %b", Boolean.valueOf(z16));
        this.Q = z16;
        this.f78615i.setShowProgress((this.P || z16) && !n());
    }

    public void setTitle(String str) {
        o("setTitle %s", str);
        this.f78615i.setTitle(str);
    }

    public void setVideoContext(s1 s1Var) {
        this.f78634v1 = s1Var;
        o1 o1Var = this.f78612f;
        if (o1Var != null) {
            o1Var.setVideoContext(s1Var);
        }
    }

    public void setVideoPlayerId(int i16) {
        this.f78639y = i16;
    }

    public void setVideoSource(int i16) {
        o("setVideoSource %d", Integer.valueOf(i16));
        this.S = i16;
    }

    public void t() {
        o("pause", new Object[0]);
        if (!this.f78622p1) {
            o("pause, video not prepared", new Object[0]);
            this.f78624q1 = false;
            return;
        }
        o1 o1Var = this.f78612f;
        if (!o1Var.isPlaying()) {
            o("pause, video not playing", new Object[0]);
            return;
        }
        o1Var.pause();
        if (this.f78614h == null || !this.f78615i.D()) {
            return;
        }
        DanmuView danmuView = this.f78614h;
        danmuView.f78675t = 2;
        danmuView.invalidate();
    }

    public void u(double d16, boolean z16) {
        int currPosSec = this.f78612f.getCurrPosSec();
        o("seek to position=%s current=%d isLive=%b", Double.valueOf(d16), Integer.valueOf(currPosSec), Boolean.valueOf(this.H));
        if (n()) {
            return;
        }
        View view = this.f78617m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView", "seekTo", "(DZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView", "seekTo", "(DZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (z16) {
            this.f78612f.a(d16, z16);
        } else {
            this.f78612f.f(d16);
        }
        DanmuView danmuView = this.f78614h;
        if (danmuView == null || currPosSec <= d16) {
            return;
        }
        int i16 = (int) d16;
        m2.j("MicroMsg.DanmuView", "seekToPlayTime playTime=%d", Integer.valueOf(i16));
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            danmuView.f78676u = true;
        } else {
            danmuView.post(new b(danmuView));
        }
        danmuView.b();
        danmuView.f();
        ((t0) t0.f344539d).g(new k71.f(danmuView, i16));
    }

    public void v(String str, String str2) {
        o("setCover:%s", str);
        if (x8.K0(str)) {
            return;
        }
        this.L = str;
        d0.f417016a.b(this.f78629t, str, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void w(java.lang.String r17, boolean r18, int r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 643
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView.w(java.lang.String, boolean, int):void");
    }

    public void x() {
        o("start", new Object[0]);
        if (this.f78622p1) {
            o("start, video prepared, reset control flag", new Object[0]);
            this.f78624q1 = false;
        } else {
            o("start, video not prepared", new Object[0]);
            this.f78624q1 = true;
        }
        o1 o1Var = this.f78612f;
        if (o1Var.isPlaying()) {
            o("start, video is playing", new Object[0]);
            return;
        }
        if (this.B) {
            this.f78615i.I();
        }
        View view = this.f78617m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView", "start", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView", "start", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        o1Var.start();
        if (this.f78614h == null || !this.f78615i.D()) {
            return;
        }
        DanmuView danmuView = this.f78614h;
        danmuView.f78675t = 1;
        danmuView.invalidate();
    }

    public void y() {
        o("stop", new Object[0]);
        if (!this.f78622p1) {
            o("stop, video not prepared", new Object[0]);
            this.f78624q1 = false;
            return;
        }
        o1 o1Var = this.f78612f;
        if (!o1Var.isPlaying()) {
            o("stop, video not playing", new Object[0]);
            return;
        }
        o1Var.stop();
        this.f78615i.E();
        DanmuView danmuView = this.f78614h;
        if (danmuView != null) {
            danmuView.f78675t = 4;
            danmuView.invalidate();
        }
    }

    public AppBrandVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f78610d = -1;
        this.f78640y0 = false;
        this.f78616l1 = true;
        this.f78622p1 = false;
        this.f78624q1 = false;
        this.f78628s1 = 0;
        this.f78630t1 = -16777216;
        this.f78634v1 = null;
        j(context);
    }

    public AppBrandVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f78610d = -1;
        this.f78640y0 = false;
        this.f78616l1 = true;
        this.f78622p1 = false;
        this.f78624q1 = false;
        this.f78628s1 = 0;
        this.f78630t1 = -16777216;
        this.f78634v1 = null;
        j(context);
    }
}
