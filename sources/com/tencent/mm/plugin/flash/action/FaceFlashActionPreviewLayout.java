package com.tencent.mm.plugin.flash.action;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.flash.view.FaceNumberLayout;
import com.tencent.mm.plugin.flash.view.FaceReflectMask;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMTextureView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import tw4.e1;
import wq4.a86;
import wq4.h63;

/* loaded from: classes13.dex */
public class FaceFlashActionPreviewLayout extends RelativeLayout implements YtSDKKitFramework.IYTReflectListener, TextureView.SurfaceTextureListener, YtSDKKitFramework.IYtSDKKitFrameworkEventListener, YtSDKKitFramework.IYTBaseFunctionListener, com.tencent.mm.modelbase.u0 {

    /* renamed from: y0 */
    public static final int f128867y0 = hq2.g.a();
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public final boolean E;
    public de5.c F;
    public de5.c G;
    public int H;
    public float I;

    /* renamed from: J */
    public long f128868J;
    public boolean K;
    public int L;
    public long M;
    public boolean N;
    public long P;
    public String Q;
    public String R;
    public String S;
    public float T;
    public String U;
    public float V;
    public jq2.l W;

    /* renamed from: d */
    public SurfaceTexture f128869d;

    /* renamed from: e */
    public FaceReflectMask f128870e;

    /* renamed from: f */
    public TextView f128871f;

    /* renamed from: g */
    public TextView f128872g;

    /* renamed from: h */
    public TextView f128873h;

    /* renamed from: i */
    public MMTextureView f128874i;

    /* renamed from: m */
    public ImageView f128875m;

    /* renamed from: n */
    public ProgressBar f128876n;

    /* renamed from: o */
    public FaceNumberLayout f128877o;

    /* renamed from: p */
    public View f128878p;

    /* renamed from: p0 */
    public de5.b f128879p0;

    /* renamed from: q */
    public final com.tencent.mm.plugin.flash.d0 f128880q;

    /* renamed from: r */
    public final FaceFlashActionUI f128881r;

    /* renamed from: s */
    public final com.tencent.mm.plugin.flash.r f128882s;

    /* renamed from: t */
    public final Context f128883t;

    /* renamed from: u */
    public jq2.t f128884u;

    /* renamed from: v */
    public final jq2.j f128885v;

    /* renamed from: w */
    public YtSDKKitFramework.YtSDKKitFrameworkWorkMode f128886w;

    /* renamed from: x */
    public final Animation f128887x;

    /* renamed from: x0 */
    public final CountDownTimer f128888x0;

    /* renamed from: y */
    public final Animation f128889y;

    /* renamed from: z */
    public boolean f128890z;

    public FaceFlashActionPreviewLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public String getFaceCheckResultSerialId() {
        jq2.t tVar = this.f128884u;
        return tVar instanceof s0 ? ((s0) tVar).S : "";
    }

    public final void b(int i16) {
        int i17;
        this.L = i16;
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "GetFaceCheckLiveType checkAliveType\uff1a%s", Integer.valueOf(i16));
        Intent intent = ((Activity) getContext()).getIntent();
        if (this.L == 2) {
            this.f128886w = YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTREFLECT_TYPE;
            this.H = 3;
            i17 = 5;
        } else {
            this.f128886w = YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTION_TYPE;
            this.H = 2;
            i17 = 3;
        }
        lq2.c.c().f53415e = this.H;
        jq2.t tVarA = jq2.f.a(i17);
        this.f128884u = tVarA;
        tVarA.c(intent, (Activity) getContext());
        this.f128885v.a(intent, i17);
        if (this.N) {
            Context context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j0 j0Var = (j0) zVar.a((AppCompatActivity) context).a(j0.class);
            boolean z16 = this.N;
            long j16 = this.P;
            j0Var.f128952e = z16;
            Intent intent2 = j0Var.getContext().getIntent();
            j0Var.f128954g = intent2 != null ? intent2.getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0) : 0;
            Intent intent3 = j0Var.getContext().getIntent();
            String stringExtra = intent3 != null ? intent3.getStringExtra("package") : null;
            if (stringExtra == null) {
                stringExtra = "";
            }
            j0Var.f128955h = stringExtra;
            Intent intent4 = j0Var.getContext().getIntent();
            String stringExtra2 = intent4 != null ? intent4.getStringExtra("packageSign") : null;
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            j0Var.f128956i = stringExtra2;
            j0Var.f128957m = j16;
            boolean z17 = j0Var.f128952e;
            if (z17) {
                Integer numValueOf = Integer.valueOf(j0Var.f128954g);
                String str = j0Var.f128955h;
                String str2 = j0Var.f128956i;
                i0 i0Var = new i0(j0Var);
                jq2.q qVar = j0Var.f128951d;
                qVar.getClass();
                m2.j("MicroMsg.FaceFlashRecordManagerForPay", "initWithParams, needVideo: " + z17, null);
                qVar.f282170a = z17;
                qVar.f282174e = numValueOf != null ? numValueOf.intValue() : 0;
                if (str == null) {
                    str = "";
                }
                qVar.f282175f = str;
                qVar.f282176g = str2 != null ? str2 : "";
                qVar.f282171b = i0Var;
                qVar.f282177h = j16;
                oz1.s.e().f323253h = z17;
            }
        }
        if (x8.K0(this.Q)) {
            this.Q = intent.getStringExtra("faceVerifyTitle");
        }
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "initDatafaceDetectType:%s  after type:%s\uff0cfaceverifyTitle:%s ", this.f128886w, Integer.valueOf(i17), this.Q);
        if (x8.K0(this.Q)) {
            this.f128871f.setVisibility(8);
            this.f128870e.post(new o(this));
            oj.o0(this.f128872g.getPaint(), 0.8f);
            oj.o0(this.f128873h.getPaint(), 0.8f);
            this.f128872g.setTextSize(1, is4.a.q(getContext()) * 22.0f);
            this.f128873h.setTextSize(1, is4.a.q(getContext()) * 22.0f);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f128872g.getLayoutParams();
            layoutParams.removeRule(3);
            layoutParams.topMargin = is4.a.b(getContext(), 100);
            this.f128872g.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f128873h.getLayoutParams();
            layoutParams2.removeRule(3);
            layoutParams2.topMargin = is4.a.b(getContext(), 100);
            this.f128873h.setLayoutParams(layoutParams2);
        } else {
            this.f128871f.setText(this.Q);
            float fQ = is4.a.q(a3.f181960a);
            if (oj.M(fQ, is4.a.u(a3.f181960a)) || oj.M(fQ, is4.a.v(a3.f181960a)) || oj.M(fQ, is4.a.t(a3.f181960a))) {
                fQ = is4.a.s(a3.f181960a);
            }
            oj.o0(this.f128871f.getPaint(), 0.8f);
            if (!x8.K0(this.S) && !x8.K0(this.R)) {
                this.f128871f.setTypeface(Typeface.create(this.S, 1));
                this.f128871f.setTextColor(Color.parseColor(this.R));
            }
            float f16 = this.T;
            if (f16 > 0.0f) {
                this.f128871f.setTextSize(1, f16 * fQ);
            } else {
                this.f128871f.setTextSize(1, 22.0f * fQ);
            }
            if (!x8.K0(this.U)) {
                this.f128872g.setTypeface(Typeface.create(this.S, 0));
                this.f128873h.setTypeface(Typeface.create(this.S, 0));
            }
            float f17 = this.V;
            if (f17 > 0.0f) {
                this.f128872g.setTextSize(1, f17 * fQ);
                this.f128873h.setTextSize(1, this.V * fQ);
            } else {
                float f18 = fQ * 17.0f;
                this.f128872g.setTextSize(1, f18);
                this.f128873h.setTextSize(1, f18);
            }
            this.f128871f.setVisibility(0);
            this.f128870e.post(new n(this));
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f128872g.getLayoutParams();
            layoutParams3.addRule(3, R.id.g8_);
            layoutParams3.topMargin = is4.a.b(getContext(), 16);
            this.f128872g.setLayoutParams(layoutParams3);
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f128873h.getLayoutParams();
            layoutParams4.addRule(3, R.id.g8_);
            layoutParams4.topMargin = is4.a.b(getContext(), 16);
            this.f128873h.setLayoutParams(layoutParams4);
        }
        g(this.f128872g, is4.a.r(getContext(), R.string.fl_pose_not_in_rect));
        this.f128874i = (MMTextureView) findViewById(R.id.g7v);
        String str3 = com.tencent.mm.plugin.flash.r.f129052a;
        com.tencent.mm.plugin.facedetect.e.aa();
        if (!this.f128882s.c()) {
            lq2.c.k("initSdk", -1);
            this.f128881r.R6(d(90013, is4.a.r(getContext(), R.string.c7q)));
            return;
        }
        lq2.c.j("initSdk");
        if (this.f128874i.isAvailable()) {
            onSurfaceTextureAvailable(this.f128874i.getSurfaceTexture(), this.f128874i.getWidth(), this.f128874i.getHeight());
        }
        this.f128874i.setSurfaceTextureListener(this);
        this.f128888x0.start();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTBaseFunctionListener
    public String base64Encode(byte[] bArr, int i16) {
        return null;
    }

    public final void c() {
        com.tencent.mm.plugin.flash.d0 d0Var;
        if (this.f128869d != null && (d0Var = this.f128880q) != null) {
            Point pointC = d0Var.c();
            SurfaceTexture surfaceTexture = this.f128869d;
            b bVar = new b(this, pointC);
            if (d0Var.f(surfaceTexture, new c(this))) {
                d0Var.f129004d.h(new com.tencent.mm.plugin.flash.w(d0Var, bVar));
            }
        }
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "resetWithoutPreview", null);
        lq2.b.b(this.f128886w);
        FaceReflectMask faceReflectMask = this.f128870e;
        faceReflectMask.getClass();
        faceReflectMask.setColorMatrixColorFilter(new ColorMatrixColorFilter(new float[]{1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        int iD = is4.a.d(getContext(), R.color.BW_0);
        FaceFlashActionUI faceFlashActionUI = this.f128881r;
        faceFlashActionUI.Q6(iD);
        this.f128873h.setTextColor(is4.a.d(getContext(), R.color.BW_0));
        this.f128872g.setTextColor(is4.a.d(getContext(), R.color.BW_0));
        this.f128871f.setTextColor(is4.a.d(getContext(), R.color.UN_BW_0_Alpha_0_9));
        this.f128890z = false;
        this.A = false;
        this.f128868J = 0L;
        this.D = 0;
        this.f128870e.setProgress(0.0f);
        this.f128876n.setVisibility(8);
        this.f128877o.a();
        this.f128877o.removeAllViews();
        View view = this.f128878p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/flash/action/FaceFlashActionPreviewLayout", "resetWithoutPreview", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/flash/action/FaceFlashActionPreviewLayout", "resetWithoutPreview", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f128885v.c();
        if (this.N) {
            Context context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j0 j0Var = (j0) zVar.a((AppCompatActivity) context).a(j0.class);
            if (j0Var.f128952e) {
                jq2.q qVar = j0Var.f128951d;
                if (qVar.f282170a && qVar.f282173d != null) {
                    m2.j("MicroMsg.FaceFlashRecordManagerForPay", "resetRecord", null);
                    if (qVar.f282170a) {
                        m2.j("MicroMsg.FaceFlashRecordManagerForPay", "releaseRecord", null);
                        oz1.s.e().d();
                    }
                    qVar.d(qVar.f282173d);
                }
                qVar.e();
                j0Var.f128953f = "";
            }
            Context context2 = getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j0 j0Var2 = (j0) zVar.a((AppCompatActivity) context2).a(j0.class);
            if (j0Var2.f128952e) {
                j0Var2.f128951d.e();
            }
            this.W = jq2.l.f282156e;
        }
        this.f128884u.reset();
        this.f128882s.getClass();
        YtSDKKitFramework.getInstance().reset();
        faceFlashActionUI.Q6(is4.a.d(getContext(), R.color.BW_0));
        f(is4.a.r(getContext(), R.string.fl_pose_incorrect));
    }

    public final String d(int i16, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, i16);
            jSONObject.put("err_code", i16);
            jSONObject.put("err_msg", str);
            Intent intent = ((Activity) getContext()).getIntent();
            if (intent != null) {
                jSONObject.put("otherVerifyTitle", intent.getStringExtra("otherVerifyTitle"));
            }
            jSONObject.put("err_retry", 0);
        } catch (JSONException e16) {
            m2.e("MicroMsg.FaceFlashActionPreviewLayout", "packageErrorResult error:%s", e16.getMessage());
        }
        return jSONObject.toString();
    }

    public final void e() {
        if (this.f128870e.getCircleY() <= 0.0f) {
            this.f128870e.setCallback(new t(this));
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f128875m.getLayoutParams();
        marginLayoutParams.topMargin = (int) (this.f128870e.getCircleY() - (this.f128875m.getHeight() / 2));
        this.f128875m.setLayoutParams(marginLayoutParams);
    }

    public final void f(String str) {
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "resetTranslateAnimation prepareVerifying:%s", Boolean.valueOf(this.f128890z));
        de5.c cVar = this.F;
        if (cVar != null) {
            cVar.cancel(false);
            this.F = null;
        }
        de5.c cVar2 = this.G;
        if (cVar2 != null) {
            cVar2.cancel(false);
            this.G = null;
        }
        g(this.f128872g, str);
        this.f128872g.setTextColor(Color.parseColor("#000000"));
        this.f128873h.setTextColor(Color.parseColor("#000000"));
        this.f128889y.setAnimationListener(null);
        this.f128887x.setAnimationListener(null);
        this.f128872g.clearAnimation();
        this.f128873h.clearAnimation();
        this.f128872g.setVisibility(0);
        this.f128873h.setVisibility(4);
        this.f128877o.setVisibility(4);
    }

    public final void g(TextView textView, String str) {
        textView.setText(str);
        jq2.e eVar = (jq2.e) this.f128884u;
        eVar.getClass();
        eVar.f282126r = System.currentTimeMillis();
    }

    public float getCircleY() {
        return this.f128870e.getCircleY();
    }

    public String getFaceOtherVerifyTitle() {
        Intent intent = ((Activity) getContext()).getIntent();
        return intent != null ? intent.getStringExtra("otherVerifyTitle") : "";
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTBaseFunctionListener
    public byte[] getVoiceData() {
        h();
        return w6.O(((jq2.i) this.f128884u).E.f301478c, -1, -1);
    }

    public final void h() {
        jq2.t tVar;
        jq2.j jVar = this.f128885v;
        if (jVar == null || (tVar = this.f128884u) == null) {
            return;
        }
        jVar.f(((jq2.e) tVar).f282117f);
    }

    public final void i(jq2.l cdnUploadType) {
        if (this.N) {
            Context context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j0 j0Var = (j0) zVar.a((AppCompatActivity) context).a(j0.class);
            j0Var.getClass();
            kotlin.jvm.internal.o.g(cdnUploadType, "cdnUploadType");
            if (j0Var.f128952e) {
                jq2.q qVar = j0Var.f128951d;
                qVar.getClass();
                if (qVar.f282170a && oz1.s.e().h()) {
                    oz1.s.e().l(new jq2.o(qVar, cdnUploadType));
                }
            }
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYtSDKKitFrameworkEventListener
    public void onFrameworkEvent(HashMap map) {
        ((rd5.t0) rd5.t0.f344539d).B(new a0(this, map));
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTReflectListener
    public float onGetAppBrightness() {
        return 1.0f;
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYtSDKKitFrameworkEventListener
    public void onNetworkRequestEvent(String str, String str2, HashMap map, YtSDKKitFramework.IYtSDKKitNetResponseParser iYtSDKKitNetResponseParser) {
        this.f128884u.onNetworkRequestEvent(str, str2, map, iYtSDKKitNetResponseParser);
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTReflectListener
    public void onReflectEvent(ColorMatrixColorFilter colorMatrixColorFilter, float f16) {
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onReflectEvent change color :%s isVerifying:%s", colorMatrixColorFilter, Boolean.valueOf(this.A));
        ((rd5.t0) rd5.t0.f344539d).B(new d(this, colorMatrixColorFilter));
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTReflectListener
    public void onReflectStart(long j16) {
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onReflectStart duration:%s", Long.valueOf(j16));
        if (j16 > 0) {
            lq2.c.j("reflect");
            this.I = j16;
            this.f128868J = System.currentTimeMillis();
        }
        ((rd5.t0) rd5.t0.f344539d).B(new e(this));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", " onSceneEnd errType\uff1a%s errCode\uff1a%s errMsg\uff1a%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var instanceof qz1.b) {
            h63 h63Var = ((qz1.b) n1Var).f341180f;
            FaceFlashActionUI faceFlashActionUI = this.f128881r;
            if (i16 != 0 || i17 != 0) {
                this.f128871f.setVisibility(8);
                faceFlashActionUI.R6(d(90037, is4.a.r(getContext(), R.string.c7q)));
                return;
            }
            m2.j("MicroMsg.FaceFlashActionPreviewLayout", " response.ret_code\uff1a%s response.ret_msg\uff1a%s", Integer.valueOf(h63Var.f400562d), h63Var.f400563e);
            if (h63Var.f400562d != 0) {
                this.f128871f.setVisibility(8);
                faceFlashActionUI.R6(d(h63Var.f400562d, h63Var.f400563e));
                return;
            }
            boolean z16 = h63Var.f400565g;
            this.N = z16;
            int i18 = h63Var.f400566h;
            if (i18 > 0) {
                this.P = i18;
            }
            a86 a86Var = h63Var.f400567i;
            this.Q = a86Var.f394537f;
            this.S = a86Var.f394536e;
            this.R = a86Var.f394535d;
            this.T = a86Var.f394538g;
            this.U = a86Var.f394540i;
            this.V = a86Var.f394539h;
            m2.j("MicroMsg.FaceFlashActionPreviewLayout", "NetSceneGetFaceCheckLiveType response shouldRecordExtraVideo: %s, response extra_video_max_size: %s, extraVideoMaxSize: ", Boolean.valueOf(z16), Integer.valueOf(h63Var.f400566h), Long.valueOf(this.P));
            b(h63Var.f400564f);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onSurfaceTextureAvailable width:%s,height:%s", Integer.valueOf(i16), Integer.valueOf(i17));
        e();
        this.f128869d = surfaceTexture;
        com.tencent.mm.plugin.flash.d0 d0Var = this.f128880q;
        if (d0Var.f129011k || this.A || getVisibility() != 0) {
            m2.j("MicroMsg.FaceFlashActionPreviewLayout", "jump start preview again. isPreviewing:%s isVerifying:%s", Boolean.valueOf(d0Var.f129011k), Boolean.valueOf(this.A));
            return;
        }
        this.M = System.currentTimeMillis();
        this.f128870e.setVisibility(0);
        d0Var.d(this.f128874i, new s(this, surfaceTexture));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onSurfaceTextureDestroyed", null);
        this.f128869d = null;
        this.f128880q.g();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onSurfaceTextureSizeChanged width:%s,height:%s", Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public FaceFlashActionPreviewLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        this.f128880q = new com.tencent.mm.plugin.flash.d0(getContext());
        this.f128881r = (FaceFlashActionUI) getContext();
        this.f128882s = new com.tencent.mm.plugin.flash.r();
        Context context2 = getContext();
        this.f128883t = context2;
        this.f128885v = new jq2.j();
        this.f128886w = YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTION_TYPE;
        this.f128887x = new TranslateAnimation(0.0f, -is4.a.B(getContext()), 0.0f, 0.0f);
        this.f128889y = new TranslateAnimation(is4.a.B(getContext()), 0.0f, 0.0f, 0.0f);
        this.f128890z = false;
        this.A = false;
        this.B = false;
        this.C = 0;
        this.D = 0;
        this.E = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_face_action_new_ui_copy_data, true);
        this.H = 2;
        this.I = 0.0f;
        this.f128868J = 0L;
        this.K = false;
        this.L = 1;
        this.N = false;
        this.P = 8388608L;
        this.Q = "";
        this.R = "";
        this.S = "";
        this.T = 0.0f;
        this.U = "";
        this.V = 0.0f;
        this.W = jq2.l.f282156e;
        this.f128888x0 = new m(this, 25000L, 50000L);
        LayoutInflater.from(getContext()).inflate(R.layout.aa4, (ViewGroup) this, true);
        this.f128870e = (FaceReflectMask) findViewById(R.id.g82);
        this.f128872g = (TextView) findViewById(R.id.g89);
        this.f128873h = (TextView) findViewById(R.id.g88);
        this.f128875m = (ImageView) findViewById(R.id.dme);
        this.f128876n = (ProgressBar) findViewById(R.id.dnv);
        this.f128877o = (FaceNumberLayout) findViewById(R.id.g7x);
        this.f128878p = findViewById(R.id.g7u);
        this.f128871f = (TextView) findViewById(R.id.g8_);
        Intent intent = ((Activity) getContext()).getIntent();
        if (intent == null) {
            m2.j("MicroMsg.FaceFlashActionPreviewLayout", "intent == null", null);
            e1.x(context2, x8.K0("") ? context2.getString(R.string.c7q) : "", "", context2.getString(R.string.c7p), new f(this, 90013, "init data failed"));
            return;
        }
        int intExtra = intent.getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        String stringExtra = intent.getStringExtra("package");
        String stringExtra2 = intent.getStringExtra("packageSign");
        String stringExtra3 = intent.getStringExtra("faceVerifyTitle");
        if (!intent.getBooleanExtra("useHttp", false)) {
            qz1.b bVar = new qz1.b(intExtra, stringExtra, stringExtra2, stringExtra3);
            j1.d().a(5965, this);
            j1.d().g(bVar);
            return;
        }
        CronetLogic.CronetRequestParams cronetRequestParams = new CronetLogic.CronetRequestParams();
        cronetRequestParams.taskType = 1;
        cronetRequestParams.url = "https://payapp.wechatpay.cn/faceplat/getfacechecklivetype";
        cronetRequestParams.method = "POST";
        HashMap map = new HashMap();
        map.put("user-agent", zc1.o0.a(a3.f181960a, "", (zc1.n0) uc.f.a(zc1.n0.class)));
        map.put("Accept-Encoding", "gzip,compress,br,deflate");
        map.put("charset", ProtocolPackage.ServerEncoding);
        cronetRequestParams.makeRequestHeader(map);
        HashMap map2 = new HashMap();
        map2.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(intExtra));
        map2.put("package", stringExtra);
        cronetRequestParams.bodyData = new JSONObject(map2).toString().getBytes();
        CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResultStartCronetHttpTask = CronetLogic.startCronetHttpTask(cronetRequestParams, new h(this));
        this.f128879p0 = new j(this, cronetHttpsCreateResultStartCronetHttpTask);
        if (cronetHttpsCreateResultStartCronetHttpTask == null) {
            m2.e("MicroMsg.FaceFlashActionPreviewLayout", "GetFaceCheckLiveType use http request, CronetHttpsCreateResult is null!", null);
            rd5.u0 u0Var = rd5.t0.f344539d;
            l lVar = new l(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(lVar, 1000L, false);
            return;
        }
        if (cronetHttpsCreateResultStartCronetHttpTask.createRet == 0) {
            m2.j("MicroMsg.FaceFlashActionPreviewLayout", "GetFaceCheckLiveType use http request, CronetLogic startCronetHttpTask success!", null);
            ((rd5.t0) rd5.t0.f344539d).j(this.f128879p0, 6000L);
            return;
        }
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "GetFaceCheckLiveType use http request, CronetLogic startCronetHttpTask fail!", null);
        rd5.u0 u0Var2 = rd5.t0.f344539d;
        k kVar = new k(this);
        rd5.t0 t0Var2 = (rd5.t0) u0Var2;
        t0Var2.getClass();
        t0Var2.z(kVar, 1000L, false);
    }
}
