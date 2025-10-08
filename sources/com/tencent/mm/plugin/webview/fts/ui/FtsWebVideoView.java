package com.tencent.mm.plugin.webview.fts.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.mm.R;
import com.tencent.mm.plugin.websearch.widget.WebSearchDotPercentIndicator;
import com.tencent.mm.plugin.websearch.widget.WebSearchWebVideoViewControlBar;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import dj4.a0;
import dj4.c0;
import dj4.e;
import dj4.f;
import dj4.g;
import dj4.h;
import dj4.i;
import dj4.k;
import dj4.l;
import dj4.m;
import dj4.n;
import dj4.o;
import dj4.p;
import dj4.q;
import dj4.r;
import dj4.s;
import dj4.t;
import dj4.u;
import dj4.v;
import dj4.z;
import ej4.j;
import ie0.a;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import org.json.JSONException;
import org.json.JSONObject;
import wt0.d0;

/* loaded from: classes13.dex */
public class FtsWebVideoView extends RelativeLayout {
    public static final /* synthetic */ int V = 0;
    public boolean A;
    public e B;
    public t C;
    public boolean D;
    public boolean E;
    public int F;
    public String G;
    public j H;
    public ej4.e I;

    /* renamed from: J */
    public boolean f172030J;
    public int K;
    public boolean L;
    public boolean M;
    public ImageView N;
    public String P;
    public long Q;
    public View R;
    public View S;
    public v T;
    public final BroadcastReceiver U;

    /* renamed from: d */
    public u f172031d;

    /* renamed from: e */
    public FtsVideoWrapper f172032e;

    /* renamed from: f */
    public TextView f172033f;

    /* renamed from: g */
    public WebSearchWebVideoViewControlBar f172034g;

    /* renamed from: h */
    public View f172035h;

    /* renamed from: i */
    public View f172036i;

    /* renamed from: m */
    public LinearLayout f172037m;

    /* renamed from: n */
    public WebSearchDotPercentIndicator f172038n;

    /* renamed from: o */
    public TextView f172039o;

    /* renamed from: p */
    public ImageView f172040p;

    /* renamed from: q */
    public ImageView f172041q;

    /* renamed from: r */
    public ImageView f172042r;

    /* renamed from: s */
    public View f172043s;

    /* renamed from: t */
    public Button f172044t;

    /* renamed from: u */
    public TextView f172045u;

    /* renamed from: v */
    public TextView f172046v;

    /* renamed from: w */
    public String f172047w;

    /* renamed from: x */
    public int f172048x;

    /* renamed from: y */
    public boolean f172049y;

    /* renamed from: z */
    public boolean f172050z;

    public FtsWebVideoView(Context context, boolean z16) {
        super(context);
        this.f172031d = u.AUTO;
        this.T = v.UNKNOWN;
        this.U = new o(this);
        setAutoPlay(z16);
        c(context);
    }

    private String getNetUnavailableTip() {
        String str;
        if (this.K == 0) {
            return getContext().getString(R.string.k7t);
        }
        Context context = getContext();
        Object[] objArr = new Object[1];
        long j16 = this.K;
        if (j16 < 0) {
            str = "";
        } else {
            BigDecimal bigDecimal = new BigDecimal(j16);
            float fFloatValue = bigDecimal.divide(new BigDecimal(1048576), 2, 0).floatValue();
            if (fFloatValue > 1.0f) {
                str = ((int) fFloatValue) + "M";
            } else {
                str = ((int) bigDecimal.divide(new BigDecimal(1024), 2, 0).floatValue()) + "K";
            }
        }
        objArr[0] = str;
        return context.getString(R.string.k7s, objArr);
    }

    private int getSystemVolume() {
        return ((AudioManager) getContext().getSystemService("audio")).getStreamVolume(3);
    }

    private void setCover(String str) {
        if (x8.K0(str) || x8.K0(this.G)) {
            return;
        }
        m2.j("MicroMsg.FtsWebVideoView", "setCover mCoverUrl not null", null);
    }

    public final void a(boolean z16) throws JSONException {
        j jVar = this.H;
        if (jVar == null) {
            return;
        }
        String str = this.f172031d == u.PORTRAIT ? "vertical" : "horizontal";
        int i16 = this.f172048x;
        jVar.getClass();
        try {
            m2.j("MicroMsg.JsApiVideoCallback", "onVideoFullScreenChange videoPlayerId=%d isFullScreen=%b direction:%s", Integer.valueOf(i16), Boolean.valueOf(z16), str);
            JSONObject jSONObjectH = jVar.h();
            jSONObjectH.put("fullScreen", z16);
            jSONObjectH.put(TencentLocation.EXTRA_DIRECTION, str);
            jVar.j(jVar.g(5, jSONObjectH));
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiVideoCallback", "onVideoFullScreenChange e=%s", e16);
        }
        l();
    }

    public final boolean b(Context context) {
        v vVar = this.T;
        if (w4.s(context)) {
            if (!this.L) {
                if (!(w4.i(context) == 0)) {
                    i();
                    this.T = v.MOBILE_NET;
                    this.f172034g.setVisibility(8);
                    o(getNetUnavailableTip(), context.getString(R.string.k6o), context.getString(R.string.k6f));
                    return false;
                }
            }
            return true;
        }
        v vVar2 = v.NO_NET;
        if (vVar == vVar2) {
            View view = this.R;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showFakeLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showFakeLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.S;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showFakeLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showFakeLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f172035h;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showFakeLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showFakeLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            postDelayed(new p(this, context), 200L);
        } else {
            this.T = vVar2;
            i();
            o(context.getString(R.string.k7r), context.getString(R.string.k80), null);
        }
        return false;
    }

    public final void c(Context context) {
        LayoutInflater.from(context).inflate(R.layout.bda, this);
        this.f172032e = (FtsVideoWrapper) findViewById(R.id.p0x);
        this.f172033f = (TextView) findViewById(R.id.lbi);
        this.f172035h = findViewById(R.id.o__);
        this.f172036i = findViewById(R.id.oa8);
        this.f172037m = (LinearLayout) findViewById(R.id.nc);
        this.f172038n = (WebSearchDotPercentIndicator) findViewById(R.id.nd);
        this.f172039o = (TextView) findViewById(R.id.n_);
        this.f172040p = (ImageView) findViewById(R.id.nb);
        this.f172041q = (ImageView) findViewById(R.id.cki);
        this.R = findViewById(R.id.ozc);
        this.S = findViewById(R.id.oa9);
        this.f172038n.setDotsNum(8);
        this.f172042r = (ImageView) findViewById(R.id.cko);
        this.f172043s = findViewById(R.id.cld);
        this.f172045u = (TextView) findViewById(R.id.o_a);
        this.f172044t = (Button) findViewById(R.id.o_b);
        this.f172046v = (TextView) findViewById(R.id.o_d);
        this.N = (ImageView) findViewById(R.id.djo);
        this.f172045u.setOnClickListener(new k(this));
        this.N.setOnClickListener(new l(this));
        this.f172044t.setOnClickListener(new m(this));
        this.f172043s.setOnClickListener(new n(this));
        this.B = new e(getContext(), this, new q(this));
        this.f172032e.setIMMVideoViewCallback(new r(this));
        WebSearchWebVideoViewControlBar webSearchWebVideoViewControlBar = new WebSearchWebVideoViewControlBar(getContext());
        this.f172034g = webSearchWebVideoViewControlBar;
        webSearchWebVideoViewControlBar.setVisibility(8);
        this.f172034g.setEnterFullScreenBtnClickListener(new s(this));
        this.f172034g.setExitFullScreenBtnClickListener(new f(this));
        this.f172034g.setMuteBtnOnClickListener(new g(this));
        this.f172034g.setIplaySeekCallback(new h(this));
        this.f172034g.setOnPlayButtonClickListener(new i(this));
        this.f172034g.setStatePorter(new dj4.j(this));
        this.f172032e.setVideoFooterView(this.f172034g);
        context.registerReceiver(this.U, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        m();
    }

    public boolean d() {
        t tVar = this.C;
        if (tVar == null) {
            m2.s("MicroMsg.FtsWebVideoView", "isInFullScreen mFullScreenDelegate null", null);
            return false;
        }
        ej4.c cVar = (ej4.c) tVar;
        c0 c0Var = cVar.f221809c.f221814c;
        int i16 = c0Var.f211984e;
        int i17 = cVar.f221807a;
        return i16 == i17 || c0Var.f211983d == i17;
    }

    public final boolean e() {
        m2.j("MicroMsg.FtsWebVideoView", "isLive %b %b", Boolean.valueOf(this.D), Boolean.valueOf(this.f172032e.j()));
        return this.D || this.f172032e.j();
    }

    public void f() {
        if (this.f172030J || getSystemVolume() != 0) {
            return;
        }
        setMute(true);
    }

    public void g() {
        if (!this.f172030J || getSystemVolume() <= 0) {
            return;
        }
        setMute(false);
    }

    public j getCallback() {
        return this.H;
    }

    public String getCookieData() {
        return this.f172047w;
    }

    public int getCurrPosMs() {
        return this.f172032e.getCurrPosMs();
    }

    public int getCurrPosSec() {
        return this.f172032e.getCurrPosSec();
    }

    public ej4.e getUiLifecycleListener() {
        return this.I;
    }

    public int getVideoSizeByte() {
        return this.K;
    }

    public int getmVideoPlayerId() {
        return this.f172048x;
    }

    public void h(boolean z16) throws JSONException {
        m2.j("MicroMsg.FtsWebVideoView", "operateFullScreen toFullScreen=%b", Boolean.valueOf(z16));
        if (this.C == null) {
            m2.s("MicroMsg.FtsWebVideoView", "operateFullScreen mFullScreenDelegate null", null);
            return;
        }
        if (z16 == d()) {
            m2.j("MicroMsg.FtsWebVideoView", "operateFullScreen current same", null);
            return;
        }
        if (!z16) {
            ej4.c cVar = (ej4.c) this.C;
            c0 c0Var = cVar.f221809c.f221814c;
            int i16 = cVar.f221807a;
            c0Var.getClass();
            a0 a0Var = new a0(c0Var, 1000L, Boolean.FALSE, i16);
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                ((Boolean) a0Var.a(null)).booleanValue();
            } else {
                ((Boolean) a0Var.a(c0Var.f211981b)).booleanValue();
            }
            WebSearchWebVideoViewControlBar webSearchWebVideoViewControlBar = this.f172034g;
            webSearchWebVideoViewControlBar.N = false;
            webSearchWebVideoViewControlBar.z();
            return;
        }
        t tVar = this.C;
        boolean z17 = this.f172031d != u.PORTRAIT;
        ej4.c cVar2 = (ej4.c) tVar;
        c0 c0Var2 = cVar2.f221809c.f221814c;
        int i17 = cVar2.f221807a;
        ej4.a aVar = cVar2.f221808b;
        c0Var2.getClass();
        z zVar = new z(c0Var2, 1000L, Boolean.FALSE, i17, aVar, z17);
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            ((Boolean) zVar.a(null)).booleanValue();
        } else {
            ((Boolean) zVar.a(c0Var2.f211981b)).booleanValue();
        }
        WebSearchWebVideoViewControlBar webSearchWebVideoViewControlBar2 = this.f172034g;
        webSearchWebVideoViewControlBar2.N = true;
        webSearchWebVideoViewControlBar2.z();
        a(true);
    }

    public void i() {
        m2.j("MicroMsg.FtsWebVideoView", "pause", null);
        m();
        if (this.f172032e.isPlaying()) {
            this.f172032e.pause();
        }
    }

    public void j(int i16, boolean z16) {
        m2.j("MicroMsg.FtsWebVideoView", "seek to position=%d current=%d isLive=%b", Integer.valueOf(i16), Integer.valueOf(this.f172032e.getCurrPosSec()), Boolean.valueOf(this.D));
        if (e()) {
            return;
        }
        if (z16) {
            this.f172032e.a(i16, z16);
        } else {
            this.f172032e.b(i16);
        }
    }

    public void k(String str, String str2) {
        m2.j("MicroMsg.FtsWebVideoView", "setCover coverUrl=%s", str);
        if (x8.K0(str)) {
            return;
        }
        this.G = str;
        d0.f417016a.b(this.f172041q, str, null, null);
    }

    public final void l() {
        if (d()) {
            this.N.setVisibility(0);
        } else {
            this.N.setVisibility(8);
        }
    }

    public final void m() {
        View view = this.f172035h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "setCoverGone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "setCoverGone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void n(String str, boolean z16, int i16) {
        m2.j("MicroMsg.FtsWebVideoView", "setVideoPath path=%s isLive=%s", str, Boolean.valueOf(z16));
        this.P = str;
        if (x8.K0(str)) {
            return;
        }
        q();
        this.D = z16;
        this.f172032e.i(z16, str, i16);
        WebSearchWebVideoViewControlBar webSearchWebVideoViewControlBar = this.f172034g;
        if (webSearchWebVideoViewControlBar != null) {
            webSearchWebVideoViewControlBar.setVideoTotalTime(i16);
        }
        int i17 = this.F;
        if (i17 > 0) {
            this.f172032e.b(i17);
        }
        if (this.f172049y) {
            m2.j("MicroMsg.FtsWebVideoView", "setVideoPath autoPlay", null);
            p(false);
        }
        if (str.startsWith("wxfile://")) {
            setCover(str);
        }
    }

    public final void o(String str, String str2, String str3) {
        m();
        View view = this.R;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showWarning", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showWarning", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.S;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showWarning", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showWarning", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f172034g.setVisibility(8);
        View view3 = this.f172035h;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showWarning", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(view3, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showWarning", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (TextUtils.isEmpty(str)) {
            this.f172046v.setVisibility(8);
        } else {
            this.f172046v.setText(str);
            this.f172046v.setVisibility(0);
        }
        if (TextUtils.isEmpty(str2)) {
            this.f172044t.setVisibility(8);
        } else {
            this.f172044t.setText(str2);
            this.f172044t.setVisibility(0);
        }
        View view4 = this.f172036i;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showWarning", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        a.f(view4, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showWarning", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f172043s;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showWarning", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        a.f(view5, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView", "showWarning", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f172045u.setVisibility(8);
        l();
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x002a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r22) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.fts.ui.FtsWebVideoView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void p(boolean z16) {
        m2.j("MicroMsg.FtsWebVideoView", "start", null);
        m();
        if (z16 && !b(getContext())) {
            m2.j("MicroMsg.FtsWebVideoView", "start network is not wifi", null);
            return;
        }
        this.T = v.UNKNOWN;
        if (this.f172032e.isPlaying()) {
            return;
        }
        if (this.f172050z) {
            WebSearchWebVideoViewControlBar webSearchWebVideoViewControlBar = this.f172034g;
            if (webSearchWebVideoViewControlBar.M == null) {
                webSearchWebVideoViewControlBar.M = new e4(new ui4.h(webSearchWebVideoViewControlBar), true);
            }
            webSearchWebVideoViewControlBar.D();
            webSearchWebVideoViewControlBar.M.d();
            webSearchWebVideoViewControlBar.M.c(500L, 500L);
        }
        this.f172032e.start();
        if (this.Q == 0) {
            this.Q = System.currentTimeMillis();
        } else {
            this.Q = Database.DictDefaultMatchValue;
        }
    }

    public void q() {
        m2.j("MicroMsg.FtsWebVideoView", "stop", null);
        if (this.f172032e.isPlaying()) {
            this.f172032e.stop();
            e4 e4Var = this.f172034g.M;
            if (e4Var != null) {
                e4Var.d();
            }
        }
    }

    public void setAllowMobileNetPlay(boolean z16) {
        this.L = z16;
    }

    public void setAppId(String str) {
        m2.j("MicroMsg.FtsWebVideoView", "setAppId appid=%s", str);
    }

    public void setAutoPlay(boolean z16) {
        m2.j("MicroMsg.FtsWebVideoView", "setAutoPlay =%b", Boolean.valueOf(z16));
        this.f172049y = z16;
    }

    public void setCallback(j jVar) {
        this.H = jVar;
    }

    public void setCookieData(String str) {
        this.f172047w = str;
    }

    public void setDisableScroll(boolean z16) {
        m2.j("MicroMsg.FtsWebVideoView", "setDisableScroll isDisableScroll=%b", Boolean.valueOf(z16));
    }

    public void setDuration(int i16) {
        if (i16 <= 0) {
            m2.j("MicroMsg.FtsWebVideoView", "setDuration error duration=%d", Integer.valueOf(i16));
        }
    }

    public void setFullScreenDelegate(t tVar) {
        this.C = tVar;
    }

    public void setFullScreenDirection(String str) {
        m2.j("MicroMsg.FtsWebVideoView", "setFullScreenDirection %s", str);
        if ("horizontal".equalsIgnoreCase(str)) {
            this.f172031d = u.LANDSCAPE;
        } else if ("vertical".equalsIgnoreCase(str)) {
            this.f172031d = u.PORTRAIT;
        } else {
            this.f172031d = u.AUTO;
        }
    }

    public void setInitialTime(int i16) {
        m2.j("MicroMsg.FtsWebVideoView", "setInitialTime initialTime=%d", Integer.valueOf(i16));
        this.F = i16;
    }

    public void setIsShowBasicControls(boolean z16) {
        m2.j("MicroMsg.FtsWebVideoView", "setIsShowBasicControls isShowBasicControls=%b", Boolean.valueOf(z16));
        this.f172050z = z16;
    }

    public void setLoop(boolean z16) {
        m2.j("MicroMsg.FtsWebVideoView", "setLoop loop=%b", Boolean.valueOf(z16));
        this.E = z16;
    }

    public void setMute(boolean z16) {
        m2.j("MicroMsg.FtsWebVideoView", "setMute isMute=%b", Boolean.valueOf(z16));
        this.f172030J = z16;
        this.f172032e.setMute(z16);
        if (z16) {
            this.f172034g.F.setImageResource(R.drawable.c6f);
        } else {
            this.f172034g.F.setImageResource(R.drawable.c6c);
        }
    }

    public void setObjectFit(String str) {
        m2.j("MicroMsg.FtsWebVideoView", "setObjectFit objectFit=%s", str);
        if ("fill".equalsIgnoreCase(str)) {
            this.f172032e.setScaleType(k1.FILL);
            this.f172041q.setScaleType(ImageView.ScaleType.FIT_XY);
        } else if ("cover".equalsIgnoreCase(str)) {
            this.f172032e.setScaleType(k1.COVER);
            this.f172041q.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            this.f172032e.setScaleType(k1.CONTAIN);
            this.f172041q.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }

    public void setPageGesture(boolean z16) {
        m2.j("MicroMsg.FtsWebVideoView", "setPageGesture pageGesture=%b", Boolean.valueOf(z16));
        this.A = z16;
    }

    public void setUiLifecycleListener(ej4.e eVar) {
        this.I = eVar;
    }

    public void setVideoPlayerId(int i16) {
        this.f172048x = i16;
    }

    public void setVideoSizeByte(int i16) {
        this.K = i16;
    }

    public FtsWebVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f172031d = u.AUTO;
        this.T = v.UNKNOWN;
        this.U = new o(this);
        c(context);
    }

    public FtsWebVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f172031d = u.AUTO;
        this.T = v.UNKNOWN;
        this.U = new o(this);
        c(context);
    }
}
