package com.tencent.mm.plugin.flash;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.SurfaceTexture;
import android.hardware.SensorManager;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FaceFlashLogOpenStruct;
import com.tencent.mm.plugin.flash.view.FaceFlashReflectMask;
import com.tencent.mm.plugin.flash.view.FaceNumberLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.base.MMTextureView;
import com.tencent.mm.vfs.w6;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes13.dex */
public class FaceFlashPreviewLayout extends RelativeLayout implements YtSDKKitFramework.IYTReflectListener, TextureView.SurfaceTextureListener, YtSDKKitFramework.IYtSDKKitFrameworkEventListener, YtSDKKitFramework.IYTBaseFunctionListener {
    public static final /* synthetic */ int P = 0;
    public boolean A;
    public int B;
    public int C;
    public int D;
    public int E;
    public float F;
    public long G;
    public boolean H;
    public final r4 I;

    /* renamed from: J */
    public long f128822J;
    public final List K;
    public String L;
    public String M;
    public final CountDownTimer N;

    /* renamed from: d */
    public FaceFlashReflectMask f128823d;

    /* renamed from: e */
    public TextView f128824e;

    /* renamed from: f */
    public TextView f128825f;

    /* renamed from: g */
    public MMTextureView f128826g;

    /* renamed from: h */
    public ImageView f128827h;

    /* renamed from: i */
    public ProgressBar f128828i;

    /* renamed from: m */
    public FaceNumberLayout f128829m;

    /* renamed from: n */
    public TextView f128830n;

    /* renamed from: o */
    public View f128831o;

    /* renamed from: p */
    public ImageView f128832p;

    /* renamed from: q */
    public final FaceFlashUI f128833q;

    /* renamed from: r */
    public final p f128834r;

    /* renamed from: s */
    public final Context f128835s;

    /* renamed from: t */
    public jq2.t f128836t;

    /* renamed from: u */
    public final jq2.j f128837u;

    /* renamed from: v */
    public iq2.b f128838v;

    /* renamed from: w */
    public YtSDKKitFramework.YtSDKKitFrameworkWorkMode f128839w;

    /* renamed from: x */
    public boolean f128840x;

    /* renamed from: y */
    public boolean f128841y;

    /* renamed from: z */
    public boolean f128842z;

    static {
        hq2.g.a();
    }

    public FaceFlashPreviewLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int getDegree() {
        int rotation = ((Activity) getContext()).getWindowManager().getDefaultDisplay().getRotation();
        if (rotation == 0) {
            return 0;
        }
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r16 = this;
            r0 = r16
            android.widget.TextView r1 = r0.f128830n
            r2 = 4
            r1.setVisibility(r2)
            java.lang.String r1 = "MicroMsg.FaceFlashManager"
            java.lang.String r3 = "resetWithoutPreview"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r4)
            com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework$YtSDKKitFrameworkWorkMode r3 = r0.f128839w
            lq2.b.b(r3)
            com.tencent.mm.plugin.flash.view.FaceFlashReflectMask r3 = r0.f128823d
            r3.getClass()
            android.graphics.ColorMatrixColorFilter r5 = new android.graphics.ColorMatrixColorFilter
            r6 = 20
            float[] r6 = new float[r6]
            r6 = {x00f0: FILL_ARRAY_DATA , data: [1065353216, 1065353216, 1065353216, 0, 0, 1065353216, 1065353216, 1065353216, 0, 0, 1065353216, 1065353216, 1065353216, 0, 0, 0, 0, 0, 1065353216, 0} // fill-array
            r5.<init>(r6)
            r3.setColorMatrixColorFilter(r5)
            android.content.Context r3 = r16.getContext()
            r5 = 2131100558(0x7f06038e, float:1.78135E38)
            int r3 = is4.a.d(r3, r5)
            com.tencent.mm.plugin.flash.FaceFlashUI r6 = r0.f128833q
            r6.Q6(r3)
            android.widget.TextView r3 = r0.f128824e
            android.content.Context r7 = r16.getContext()
            int r7 = is4.a.d(r7, r5)
            r3.setTextColor(r7)
            r3 = 0
            r0.f128840x = r3
            r0.f128841y = r3
            r7 = 0
            r0.G = r7
            r0.C = r3
            com.tencent.mm.plugin.flash.view.FaceFlashReflectMask r7 = r0.f128823d
            r8 = 0
            r7.setProgress(r8)
            android.widget.ProgressBar r7 = r0.f128828i
            r8 = 8
            r7.setVisibility(r8)
            com.tencent.mm.plugin.flash.view.FaceNumberLayout r7 = r0.f128829m
            r7.a()
            com.tencent.mm.plugin.flash.view.FaceNumberLayout r7 = r0.f128829m
            r7.removeAllViews()
            android.view.View r7 = r0.f128831o
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.lang.ThreadLocal r8 = je0.c.f279565a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r15.add(r2)
            java.util.Collections.reverse(r15)
            java.lang.Object[] r9 = r15.toArray()
            java.lang.String r10 = "com/tencent/mm/plugin/flash/FaceFlashPreviewLayout"
            java.lang.String r11 = "resetWithoutPreview"
            java.lang.String r12 = "()V"
            java.lang.String r13 = "android/view/View_EXEC_"
            java.lang.String r14 = "setVisibility"
            java.lang.String r2 = "(I)V"
            r8 = r7
            r5 = r15
            r15 = r2
            ie0.a.d(r8, r9, r10, r11, r12, r13, r14, r15)
            java.lang.Object r2 = r5.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r7.setVisibility(r2)
            java.lang.String r9 = "com/tencent/mm/plugin/flash/FaceFlashPreviewLayout"
            java.lang.String r10 = "resetWithoutPreview"
            java.lang.String r11 = "()V"
            java.lang.String r12 = "android/view/View_EXEC_"
            java.lang.String r13 = "setVisibility"
            java.lang.String r14 = "(I)V"
            ie0.a.f(r8, r9, r10, r11, r12, r13, r14)
            boolean r2 = r0.f128842z
            jq2.j r5 = r0.f128837u
            if (r2 == 0) goto Lc6
            int r2 = r5.f282149m
            r7 = 1
            if (r2 != r7) goto Lbe
            r3 = r7
        Lbe:
            if (r3 == 0) goto Lc6
            java.lang.String r2 = "recordManager reset abort"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r4)
            goto Lce
        Lc6:
            java.lang.String r2 = "recordManager reset"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r4)
            r5.c()
        Lce:
            jq2.t r1 = r0.f128836t
            r1.reset()
            android.content.Context r1 = r16.getContext()
            r2 = 2131100558(0x7f06038e, float:1.78135E38)
            int r1 = is4.a.d(r1, r2)
            r6.Q6(r1)
            android.content.Context r1 = r16.getContext()
            r2 = 2131768356(0x7f103424, float:1.9167956E38)
            java.lang.String r1 = is4.a.r(r1, r2)
            r0.e(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.flash.FaceFlashPreviewLayout.a():void");
    }

    public void b() {
        m2.j("MicroMsg.FaceFlashManager", "onPause", null);
        if (this.f128841y) {
            YtSDKKitFramework.getInstance().fireEvent(YtSDKKitFramework.YtFrameworkFireEventType.YT_EVENT_TRIGGER_CANCEL_LIVENESS, null);
        }
        p pVar = this.f128834r;
        pVar.a();
        pVar.f129043a.getClass();
        m2.j("MicroMsg.FaceFlashManager", "releaseYTSdk", null);
        YtSDKKitFramework.getInstance().deInit();
        d0 d0Var = pVar.f129044b;
        if (d0Var != null) {
            q3 q3Var = d0Var.f129003c;
            if (q3Var != null) {
                q3Var.post(new a0(d0Var));
            } else {
                m2.j("MicroMsg.FaceFlashManagerCamera", "back thread is not running", null);
            }
        }
        g();
        a();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTBaseFunctionListener
    public String base64Encode(byte[] bArr, int i16) {
        return null;
    }

    public void c() {
        boolean z16;
        m2.j("MicroMsg.FaceFlashManager", "onResume", null);
        if (getVisibility() == 0) {
            p pVar = this.f128834r;
            pVar.getClass();
            r rVar = new r();
            pVar.f129043a = rVar;
            if (rVar.c()) {
                lq2.c.j("initSdk");
                lq2.c.m(10);
                z16 = true;
            } else {
                lq2.c.k("initSdk", -1);
                lq2.c.b().B = 2;
                pVar.f129045c.N6(90013, "init lib failed");
                z16 = false;
            }
            if (z16) {
                if (this.f128826g.isAvailable()) {
                    onSurfaceTextureAvailable(this.f128826g.getSurfaceTexture(), this.f128826g.getWidth(), this.f128826g.getHeight());
                }
                this.f128826g.setSurfaceTextureListener(this);
                this.N.start();
                if (this.E == -1) {
                    this.E = getDegree();
                }
            }
        }
    }

    public final void d() {
        if (this.f128823d.getCircleY() <= 0.0f) {
            this.f128823d.setCallback(new g(this));
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f128827h.getLayoutParams();
        marginLayoutParams.topMargin = (int) (this.f128823d.getCircleY() - (this.f128827h.getHeight() / 2));
        this.f128827h.setLayoutParams(marginLayoutParams);
        this.f128828i.getHeight();
    }

    public final void e(String str) {
        m2.j("MicroMsg.FaceFlashManager", "resetTranslateAnimation prepareVerifying:%s", Boolean.valueOf(this.f128840x));
        f(this.f128824e, str);
        this.f128824e.setTextColor(Color.parseColor("#000000"));
        if (!TextUtils.isEmpty(this.L)) {
            if (TextUtils.isEmpty(this.M)) {
                this.f128825f.setTextColor(is4.a.d(getContext(), R.color.UN_BW_0_Alpha_0_9));
            } else {
                this.f128825f.setTextColor(Color.parseColor(this.M));
            }
        }
        this.f128824e.clearAnimation();
        this.f128824e.setVisibility(0);
        this.f128829m.setVisibility(4);
    }

    public final void f(TextView textView, String str) {
        mq2.a.j(textView, str);
        jq2.e eVar = (jq2.e) this.f128836t;
        eVar.getClass();
        eVar.f282126r = System.currentTimeMillis();
    }

    public final void g() {
        this.f128829m.a();
        this.f128837u.f(((jq2.e) this.f128836t).f282117f);
        FaceFlashLogOpenStruct faceFlashLogOpenStructB = lq2.c.b();
        faceFlashLogOpenStructB.f53412y = faceFlashLogOpenStructB.b("BioId", String.valueOf(((jq2.e) this.f128836t).f282117f), true);
        jq2.t tVar = this.f128836t;
        if (tVar instanceof jq2.i) {
            ((jq2.i) tVar).p();
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTBaseFunctionListener
    public byte[] getVoiceData() throws Throwable {
        g();
        int i16 = -1;
        byte[] bArrO = w6.O(((jq2.i) this.f128836t).E.f301478c, -1, -1);
        if (bArrO != null && bArrO.length > 0) {
            i16 = 0;
        }
        lq2.c.k("voiceData", Integer.valueOf(i16));
        return bArrO;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        this.f128826g.setRotation(-(getDegree() - this.E));
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYtSDKKitFrameworkEventListener
    public void onFrameworkEvent(HashMap map) {
        if (map.containsKey(StateEvent.Name.STATE_STATS)) {
            HashMap map2 = (HashMap) map.get(StateEvent.Name.STATE_STATS);
            if (lq2.c.f299283e == null) {
                lq2.c.f299283e = new JSONArray();
            }
            if ((lq2.c.f299283e.toString().length() <= 1000) && map2 != null && map2.size() > 0) {
                JSONObject jSONObject = new JSONObject(map2);
                m2.j("MicroMsg.FaceFlashManagerReport", "updateFaceSdkState:%s", jSONObject);
                if (lq2.c.f299283e.length() >= 5) {
                    lq2.c.f299283e.remove(0);
                    lq2.c.f299283e.put(jSONObject);
                }
            }
        }
        ((t0) t0.f344539d).B(new j(this, map));
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTReflectListener
    public float onGetAppBrightness() {
        return 1.0f;
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYtSDKKitFrameworkEventListener
    public void onNetworkRequestEvent(String str, String str2, HashMap map, YtSDKKitFramework.IYtSDKKitNetResponseParser iYtSDKKitNetResponseParser) {
        this.f128836t.onNetworkRequestEvent(str, str2, map, iYtSDKKitNetResponseParser);
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTReflectListener
    public void onReflectEvent(ColorMatrixColorFilter colorMatrixColorFilter, float f16) {
        m2.j("MicroMsg.FaceFlashManager", "change color :%s isVerifying:%s", colorMatrixColorFilter, Boolean.valueOf(this.f128841y));
        ((t0) t0.f344539d).B(new b(this, colorMatrixColorFilter));
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTReflectListener
    public void onReflectStart(long j16) {
        lq2.c.j("reflect");
        this.F = j16;
        this.G = System.currentTimeMillis();
        ((t0) t0.f344539d).B(new c(this));
        m2.j("MicroMsg.FaceFlashManager", "onReflectStart duration:%s", Long.valueOf(j16));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.FaceFlashManager", "onSurfaceTextureAvailable width:%s,height:%s", Integer.valueOf(i16), Integer.valueOf(i17));
        d();
        p pVar = this.f128834r;
        d0 d0Var = pVar.f129044b;
        if ((d0Var == null ? false : d0Var.f129011k) || this.f128841y || getVisibility() != 0) {
            d0 d0Var2 = pVar.f129044b;
            m2.j("MicroMsg.FaceFlashManager", "jump start preview again. isPreviewing:%s isVerifying:%s", Boolean.valueOf(d0Var2 != null ? d0Var2.f129011k : false), Boolean.valueOf(this.f128841y));
            return;
        }
        MMTextureView mMTextureView = this.f128826g;
        YtSDKKitFramework.YtSDKKitFrameworkWorkMode ytSDKKitFrameworkWorkMode = this.f128839w;
        e eVar = new e(this);
        d0 d0Var3 = new d0(pVar.f129045c);
        pVar.f129044b = d0Var3;
        d0Var3.d(mMTextureView, new o(pVar, this, this, ytSDKKitFrameworkWorkMode, this, surfaceTexture, eVar));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        m2.j("MicroMsg.FaceFlashManager", "onSurfaceTextureDestroyed", null);
        this.f128834r.a();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.FaceFlashManager", "onSurfaceTextureSizeChanged width:%s,height:%s", Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceFlashPreviewLayout(Context context, AttributeSet attributeSet, int i16) {
        SensorManager sensorManager;
        super(context, attributeSet, i16, 0);
        int i17 = 0;
        FaceFlashUI faceFlashUI = (FaceFlashUI) getContext();
        this.f128833q = faceFlashUI;
        this.f128834r = new p(faceFlashUI);
        this.f128835s = getContext();
        jq2.j jVar = new jq2.j();
        this.f128837u = jVar;
        YtSDKKitFramework.YtSDKKitFrameworkWorkMode ytSDKKitFrameworkWorkMode = YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTREFLECT_TYPE;
        this.f128839w = ytSDKKitFrameworkWorkMode;
        this.f128840x = false;
        this.f128841y = false;
        this.f128842z = false;
        this.A = false;
        this.B = 0;
        this.C = 0;
        this.D = -1;
        this.E = -1;
        this.F = 0.0f;
        this.G = 0L;
        this.H = false;
        r4 r4VarH = r4.H("face-flash");
        this.I = r4VarH;
        this.f128822J = r4VarH.p("show-dialog", 0L);
        this.K = Arrays.asList(StringCode.FL_NO_LEFT_FACE, StringCode.FL_NO_RIGHT_FACE, StringCode.FL_NO_CHIN, StringCode.FL_NO_MOUTH, StringCode.FL_NO_NOSE, StringCode.FL_NO_LEFT_EYE, StringCode.FL_NO_RIGHT_EYE, StringCode.FL_POSE_KEEP, StringCode.FL_REFLECT_PREPARE, StringCode.FL_POSE_OPEN_EYE, StringCode.FL_POSE_NOT_IN_RECT, StringCode.FL_POSE_CLOSER, StringCode.FL_POSE_FARER, StringCode.FL_POSE_INCORRECT, StringCode.FL_TOO_MANY_FACES, StringCode.FL_INCOMPLETE_FACE, StringCode.FL_ACT_BLINK, StringCode.FL_ACT_OPEN_MOUTH, StringCode.FL_ACT_SHAKE_HEAD, StringCode.FL_ACT_NOD_HEAD, StringCode.FL_ACT_SILENCE, StringCode.FL_ACT_SCREEN_SHAKING);
        this.L = null;
        this.M = null;
        this.N = new a(this, 25000L, 1000L);
        LayoutInflater.from(getContext()).inflate(R.layout.aa8, (ViewGroup) this, true);
        this.f128823d = (FaceFlashReflectMask) findViewById(R.id.g82);
        this.f128824e = (TextView) findViewById(R.id.g89);
        this.f128825f = (TextView) findViewById(R.id.g8_);
        this.f128827h = (ImageView) findViewById(R.id.dme);
        this.f128828i = (ProgressBar) findViewById(R.id.dnv);
        this.f128829m = (FaceNumberLayout) findViewById(R.id.g7x);
        this.f128831o = findViewById(R.id.g7u);
        this.f128830n = (TextView) findViewById(R.id.dod);
        this.f128832p = (ImageView) findViewById(R.id.dno);
        Intent intent = ((Activity) getContext()).getIntent();
        int intExtra = intent.getIntExtra("check_alive_type", 4);
        if (intExtra == 1) {
            this.f128839w = YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_REFLECT_TYPE;
            m2.j("MicroMsg.FaceFlashManager", "biz choose REFLECTION", null);
            this.D = 2;
            i17 = intExtra;
        } else if (intExtra == 2) {
            m2.j("MicroMsg.FaceFlashManager", "biz choose CHOOSE_BY_LUX", null);
            mq2.e eVar = mq2.d.f306243a;
            eVar.a(a3.f181960a);
            mq2.c cVar = eVar.f306245b;
            float f16 = cVar != null ? cVar.f306242d : -1.0f;
            if (eVar.f306246c && (sensorManager = eVar.f306244a) != null) {
                eVar.f306246c = false;
                sensorManager.unregisterListener(cVar);
            }
            if (f16 < intent.getFloatExtra("mLight_threshold", -1.0f)) {
                this.f128839w = YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_REFLECT_TYPE;
                this.D = 5;
                m2.j("MicroMsg.FaceFlashManager", "biz choose CHOOSE_BY_LUX  REFLECTION", null);
                i17 = 1;
            } else {
                this.f128839w = YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_LIPREAD_TYPE;
                this.D = 6;
                m2.j("MicroMsg.FaceFlashManager", "biz choose CHOOSE_BY_LUX  READ_NUMBER", null);
            }
        } else if (intExtra != 4) {
            this.f128839w = YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_LIPREAD_TYPE;
            this.D = 3;
            m2.j("MicroMsg.FaceFlashManager", "biz choose READ_NUMBER", null);
        } else {
            m2.j("MicroMsg.FaceFlashManager", "biz choose CHOOSE_BY_LUX  ACTREFLECT", null);
            this.f128839w = ytSDKKitFrameworkWorkMode;
            this.D = 4;
            i17 = 4;
        }
        lq2.c.b().f53392e = this.D;
        jq2.t tVarA = jq2.f.a(i17);
        this.f128836t = tVarA;
        tVarA.c(intent, (Activity) getContext());
        jVar.a(intent, i17);
        this.L = intent.getStringExtra("business_tips");
        this.M = intent.getStringExtra("business_tips_color");
        m2.j("MicroMsg.FaceFlashManager", "face detect type:%s  after type:%s topTip: %s, topTipColor: %s", this.f128839w, Integer.valueOf(i17), this.L, this.M);
        if (TextUtils.isEmpty(this.L)) {
            this.f128825f.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f128824e.getLayoutParams();
            layoutParams.removeRule(3);
            layoutParams.topMargin = is4.a.b(getContext(), 100);
            this.f128824e.setLayoutParams(layoutParams);
        } else {
            this.f128825f.setText(this.L);
            if (!TextUtils.isEmpty(this.M)) {
                this.f128825f.setTextColor(Color.parseColor(this.M));
            }
            this.f128825f.setVisibility(4);
        }
        this.f128823d.post(new Runnable() { // from class: com.tencent.mm.plugin.flash.FaceFlashPreviewLayout$$a
            @Override // java.lang.Runnable
            public final void run() {
                FaceFlashPreviewLayout faceFlashPreviewLayout = this.f128843d;
                m2.j("MicroMsg.FaceFlashManager", "faceReflectMask post faceTipTextView.getHeight(): %d, top: %d ", Integer.valueOf(faceFlashPreviewLayout.f128824e.getHeight()), Integer.valueOf(faceFlashPreviewLayout.f128824e.getTop()));
                faceFlashPreviewLayout.f128823d.setCircleMarginY(faceFlashPreviewLayout.f128824e.getTop() + faceFlashPreviewLayout.f128824e.getHeight() + is4.a.b(a3.f181960a, 24));
                faceFlashPreviewLayout.f128823d.invalidate();
                faceFlashPreviewLayout.d();
            }
        });
        f(this.f128824e, is4.a.r(getContext(), R.string.fl_pose_not_in_rect));
        this.f128826g = (MMTextureView) findViewById(R.id.g7v);
        this.f128838v = new iq2.b(getContext());
    }
}
