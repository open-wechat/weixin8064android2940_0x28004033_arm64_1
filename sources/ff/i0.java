package ff;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.util.Size;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.Surface;
import android.view.WindowManager;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.utils.g4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveBase;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class i0 extends lf.a implements af.w, androidx.lifecycle.y {
    public static hf.f R = hf.b.f261059g;
    public static boolean S = true;
    public static final af.n T = af.f0.b(af.g0.f2798f);
    public g4 B;
    public final af.o D;
    public final xd5.a E;

    /* renamed from: g */
    public final hf.g f228507g;

    /* renamed from: h */
    public Surface f228508h;

    /* renamed from: i */
    public o f228509i;

    /* renamed from: m */
    public gf.e f228510m;

    /* renamed from: n */
    public gf.d f228511n;

    /* renamed from: o */
    public gf.c f228512o;

    /* renamed from: p */
    public ze.f f228513p;

    /* renamed from: q */
    public int f228514q;

    /* renamed from: r */
    public int f228515r;

    /* renamed from: t */
    public String f228517t;

    /* renamed from: u */
    public int f228518u;

    /* renamed from: v */
    public boolean f228519v;

    /* renamed from: w */
    public boolean f228520w;

    /* renamed from: x */
    public ScaleGestureDetector f228521x;

    /* renamed from: z */
    public final Handler f228523z;

    /* renamed from: s */
    public String f228516s = "";

    /* renamed from: y */
    public final e1 f228522y = new e1(this, null);
    public int A = 0;
    public final c1 C = new c1(this);
    public final androidx.lifecycle.b0 F = new androidx.lifecycle.b0(this);
    public volatile boolean G = false;
    public boolean H = false;
    public volatile ze.f I = null;

    /* renamed from: J */
    public final ScaleGestureDetector.OnScaleGestureListener f228506J = new q0(this);
    public final ScaleGestureDetector.OnScaleGestureListener K = new r0(this);
    public volatile boolean L = false;
    public String M = "";
    public int N = 0;
    public int P = 0;
    public final af.d Q = new s0(this);

    public i0() {
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: ff.i0$$j
            @Override // java.lang.Runnable
            public final void run() {
                this.f228537d.F.i(androidx.lifecycle.n.STARTED);
            }
        });
        af.o oVarA = ((af.f0) T).a();
        this.D = oVarA;
        oVarA.start();
        this.E = oVarA.getHandler();
        Handler handler = new Handler(a3.f181960a.getMainLooper());
        this.f228523z = handler;
        o51.m1.a();
        n1 n1Var = new n1(a3.f181960a);
        this.f228509i = n1Var;
        n1Var.setPushListener(new t0(this));
        this.f228509i.i(new u0(this));
        this.f228509i.l(new v0(this));
        this.f228507g = R.a(this, this.f228509i);
        g4 g4Var = new g4(a3.f181960a, new w0(this));
        this.B = g4Var;
        g4Var.enable();
        z(y());
        handler.post(new Runnable() { // from class: ff.i0$$k
            @Override // java.lang.Runnable
            public final void run() {
                i0 i0Var = this.f228538d;
                i0Var.getClass();
                i0Var.f228521x = new ScaleGestureDetector(a3.f181960a, i0.S ? i0Var.K : i0Var.f228506J);
            }
        });
    }

    public final void A(float f16, float f17) {
        o oVar = this.f228509i;
        if (oVar != null) {
            o51.k1 focusPosition = oVar.setFocusPosition(f16, f17);
            this.f228507g.k().n(new PointF(f16, f17));
            m2.j(x(), "onTouchFocusPosition, set focus(%s, %s), code:%d, info:%s", Float.valueOf(f16), Float.valueOf(f17), Integer.valueOf(focusPosition.f316580a), focusPosition.f316581b);
        }
    }

    public final void B(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE)) {
            this.f228516s = jSONObject.optString(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE, this.f228516s);
            this.f228517t = jSONObject.optString("filterImageMd5", null);
            if (x8.K0(this.f228516s)) {
                try {
                    jSONObject.put(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE, "");
                    return;
                } catch (JSONException e16) {
                    m2.s(x(), "parseFilterImage, ignore exception:%s", e16);
                    return;
                }
            }
            if (this.f228516s.startsWith("http://") || this.f228516s.startsWith("https://")) {
                jSONObject.remove(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE);
            }
        }
    }

    public final void C(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (!jSONObject.has("position") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("position")) == null) {
            return;
        }
        this.f228514q = zc1.z.c(jSONObjectOptJSONObject.optInt("width", 0));
        this.f228515r = zc1.z.c(jSONObjectOptJSONObject.optInt("height", 0));
        m2.j(x(), "parseHtmlPosition, size:[%d, %d]", Integer.valueOf(this.f228514q), Integer.valueOf(this.f228515r));
        r();
    }

    public final void D(ze.f fVar, JSONObject jSONObject) {
        if (jSONObject.has("needEvent")) {
            jSONObject.optBoolean("needEvent", false);
            if (H()) {
                p81.q qVar = (p81.q) this.f228511n;
                qVar.getClass();
                if (fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b) {
                    qVar.f325773a = (com.tencent.mm.plugin.appbrand.extendplugin.b) fVar;
                }
            }
        }
    }

    public final void E() {
        this.G = true;
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: ff.i0$$l
            @Override // java.lang.Runnable
            public final void run() {
                this.f228539d.F.i(androidx.lifecycle.n.DESTROYED);
            }
        });
        gf.c cVar = this.f228512o;
        if (cVar != null) {
            ((p81.h) cVar).e(this, this.f228513p);
            p81.h hVar = (p81.h) this.f228512o;
            l81.i iVarC = hVar.c(this.f228513p);
            if (iVarC != null && iVarC.f296581f == this) {
                iVarC.f296581f = null;
                m2.j(iVarC.f296579d, "unregisterLivePusher:%s", h());
            }
            m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "clearVoipPageBackgroundButNotPipState", null);
            hVar.f325765d = false;
        }
        o oVar = this.f228509i;
        if (oVar != null) {
            ((n1) oVar).k();
            this.f228509i = null;
        }
        if (this.f228508h != null) {
            this.f228507g.l();
            this.f228508h.release();
            this.f228508h = null;
        }
        ze.f fVar = this.f228513p;
        if (fVar != null) {
            fVar.d();
        }
        m2.j(x(), "LivePusher release handler thread", null);
        this.E.removeCallbacksAndMessages(null);
        this.D.a();
        nf.c cVar2 = this.f298016f;
        if (cVar2 == null) {
            return;
        }
        ((nf.a) cVar2).i(this.f298015e, this.f298014d);
    }

    public final void F(int i16) {
        if (this.f228510m != null) {
            ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(976L, i16, 1L, false);
        }
    }

    public final void G(Runnable runnable) {
        this.E.post(runnable);
    }

    public final boolean H() {
        return this.f228511n != null;
    }

    @Override // lf.b
    public String b(final ze.f fVar) {
        if (this.f228507g.h(fVar)) {
            return null;
        }
        G(new Runnable() { // from class: ff.i0$$a
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String[] strArr;
                String[] strArr2;
                String[] strArr3;
                int length;
                gf.c cVar;
                i0 i0Var = this.f228524d;
                ze.f fVar2 = fVar;
                i0Var.getClass();
                String strJ = fVar2.j();
                if (x8.K0(strJ)) {
                    return;
                }
                JSONObject jSONObjectA = fVar2.a();
                m2.j(i0Var.x(), "*** handler(%s) handleJsApi(%s), data:%s", i0Var.q(), strJ, jSONObjectA.toString());
                jSONObjectA.toString();
                boolean zContains = strJ.contains("insert");
                f51.d dVar = f51.f.f225949d;
                if (zContains) {
                    i0Var.F(5);
                    i0Var.f228507g.m(fVar2);
                    Context context = fVar2.getContext();
                    if (context instanceof Activity) {
                        i0Var.f228518u = 0;
                        i0Var.v((Activity) context, fVar2);
                    } else {
                        m2.s("MicroMsg.SameLayer.LivePusherPluginHandler", "invokeInsertAfterRequestPermission, pageContext not activity", null);
                        fVar2.k("fail:internal error invalid android context", dVar);
                        ib1.e1.c(fVar2.getAppId());
                    }
                } else {
                    boolean zContains2 = strJ.contains("update");
                    f51.d dVar2 = f51.f.f225946a;
                    if (zContains2) {
                        i0Var.F(6);
                        i0Var.f228507g.i(fVar2);
                        if (i0Var.f228509i == null) {
                            m2.j(i0Var.x(), "update, adapter is null", null);
                        } else {
                            JSONObject jSONObjectA2 = fVar2.a();
                            i0Var.D(fVar2, jSONObjectA2);
                            i0Var.C(jSONObjectA2);
                            if (jSONObjectA2.has(V2TXJSAdapterConstants.PUSHER_KEY_FOCUS_MODE)) {
                                i0Var.f228519v = jSONObjectA2.optInt(V2TXJSAdapterConstants.PUSHER_KEY_FOCUS_MODE, 0) != 0;
                            }
                            if (jSONObjectA2.has(V2TXJSAdapterConstants.PUSHER_KEY_ZOOM)) {
                                i0Var.f228520w = jSONObjectA2.optBoolean(V2TXJSAdapterConstants.PUSHER_KEY_ZOOM, false);
                            }
                            i0Var.B(jSONObjectA2);
                            Bundle bundleB = cf.a.b(jSONObjectA2);
                            o51.k1 k1VarF = ((n1) i0Var.f228509i).f(bundleB);
                            m2.j(i0Var.x(), "update, code:%d info:%s", Integer.valueOf(k1VarF.f316580a), k1VarF.f316581b);
                            if (k1VarF.f316580a == 0) {
                                dVar = dVar2;
                            }
                            fVar2.b(dVar, k1VarF.f316582c);
                            i0Var.s(fVar2);
                            i0Var.t(fVar2);
                            if (k1VarF.f316580a == 0 && (cVar = i0Var.f228512o) != null) {
                                ((p81.h) cVar).f(i0Var, i0Var.f228513p, bundleB);
                                gf.c cVar2 = i0Var.f228512o;
                                ze.f fVar3 = i0Var.f228513p;
                                p81.h hVar = (p81.h) cVar2;
                                hVar.f325762a = bundleB.getBoolean(V2TXJSAdapterConstants.PUSHER_KEY_ENABLE_MIC, hVar.f325762a);
                                hVar.f325763b = bundleB.getBoolean(V2TXJSAdapterConstants.PUSHER_KEY_ENABLE_CAMERA, hVar.f325763b);
                                m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "updateForBackgroundVOIPIfNeed enableMic:%b, enableCamera:%b", Boolean.valueOf(hVar.f325762a), Boolean.valueOf(hVar.f325763b));
                                hVar.a();
                                l81.i iVarC = hVar.c(fVar3);
                                if (iVarC != null) {
                                    iVarC.b(h81.h.a(fVar3), hVar.f325762a);
                                }
                            }
                        }
                    } else if (strJ.contains("operate")) {
                        i0Var.F(7);
                        if (i0Var.f228509i == null) {
                            m2.j(i0Var.x(), "operate, adapter is null", null);
                        } else {
                            JSONObject jSONObjectA3 = fVar2.a();
                            String strOptString = jSONObjectA3.optString("type");
                            m2.j(i0Var.x(), "operate, type:%s", strOptString);
                            if (x8.K0(strOptString)) {
                                fVar2.k("fail:missing operateType", dVar);
                            } else if (i0Var.f228509i == null) {
                                fVar2.h(dVar);
                            } else if (strOptString.equals("snapshot")) {
                                ((n1) i0Var.f228509i).d(new k0(i0Var, fVar2));
                                o51.k1 k1VarG = ((n1) i0Var.f228509i).g("snapshot", fVar2.a());
                                if (k1VarG.f316580a != 0) {
                                    fVar2.b(dVar, k1VarG.f316582c);
                                }
                            } else if (strOptString.equals("snapshotView")) {
                                if (i0Var.f228509i == null) {
                                    m2.s(i0Var.x(), "operateSnapshotView, adapter is null", null);
                                    fVar2.h(dVar);
                                } else {
                                    m2.j(i0Var.x(), "takeScreenshot", null);
                                    i0Var.I = fVar2;
                                    ze.i.b(i0Var.f298016f, i0Var.f298015e, i0Var.f298014d);
                                    m2.j(i0Var.x(), "operateSnapshotView, success", null);
                                }
                            } else if (strOptString.equalsIgnoreCase("exitPictureInPicture")) {
                                i0Var.Q.b(fVar2);
                            } else {
                                boolean zEquals = strOptString.equals("playBGM");
                                f51.d dVar3 = f51.f.f225952g;
                                if (zEquals) {
                                    gf.c cVar3 = i0Var.f228512o;
                                    if (cVar3 != null) {
                                        l0 l0Var = new l0(i0Var, jSONObjectA3);
                                        p81.h hVar2 = (p81.h) cVar3;
                                        if (fVar2 instanceof com.tencent.mm.plugin.appbrand.extendplugin.b) {
                                            com.tencent.mm.plugin.appbrand.extendplugin.b bVar = (com.tencent.mm.plugin.appbrand.extendplugin.b) fVar2;
                                            JSONObject jSONObjectA4 = bVar.a();
                                            String strOptString2 = jSONObjectA4.has("url") ? jSONObjectA4.optString("url") : null;
                                            if (x8.K0(strOptString2)) {
                                                m2.s("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "operatePlayBgm, url is nil", null);
                                                fVar2.k("fail:url is nil", dVar3);
                                            } else {
                                                l81.f.e(bVar.l(), strOptString2, false, null, new p81.f(hVar2, l0Var, strOptString2));
                                            }
                                        }
                                        fVar2.h(dVar2);
                                    } else {
                                        fVar2.h(dVar);
                                    }
                                } else {
                                    if (!strOptString.equalsIgnoreCase("applyFilter") && !strOptString.equalsIgnoreCase("applySticker") && !strOptString.equalsIgnoreCase("applyMakeup")) {
                                        z = false;
                                    }
                                    if (!z) {
                                        o51.k1 k1VarG2 = ((n1) i0Var.f228509i).g(strOptString, jSONObjectA3);
                                        m2.j(i0Var.x(), "operate, type:%s, error:[%s, %s]", strOptString, Integer.valueOf(k1VarG2.f316580a), k1VarG2.f316581b);
                                        if (k1VarG2.f316580a == 0) {
                                            dVar = dVar2;
                                        }
                                        fVar2.b(dVar, k1VarG2.f316582c);
                                        if (strOptString.equalsIgnoreCase("stop") && k1VarG2.f316580a == 0) {
                                            i0Var.Q.k(fVar2);
                                            gf.c cVar4 = i0Var.f228512o;
                                            if (cVar4 != null) {
                                                ((p81.h) cVar4).e(i0Var, i0Var.f228513p);
                                            }
                                        }
                                    } else if (i0Var.f228512o == null) {
                                        m2.s(i0Var.x(), "convertResourcePathAndOperateLivePusher, customHandler is null", null);
                                        fVar2.h(dVar);
                                    } else {
                                        boolean zEqualsIgnoreCase = strOptString.equalsIgnoreCase("applyFilter");
                                        String str = ConstantsKinda.INTENT_LITEAPP_PATH;
                                        if (zEqualsIgnoreCase) {
                                            String strOptString3 = jSONObjectA3.optString(ConstantsKinda.INTENT_LITEAPP_PATH, null);
                                            if (x8.K0(strOptString3)) {
                                                m2.j(i0Var.x(), "convertResourcePathAndOperateLivePusher, resourcePath is empty", null);
                                            } else {
                                                ((p81.h) i0Var.f228512o).b(fVar2, strOptString3, jSONObjectA3.optString("md5", null), strOptString.equalsIgnoreCase("applySticker"), new y0(i0Var, jSONObjectA3, fVar2, strOptString));
                                            }
                                        } else {
                                            m2.j(i0Var.x(), "convertResourcePathWorkaroundAndOperateLivePusher", null);
                                            if (strOptString.equalsIgnoreCase("applySticker")) {
                                                JSONArray jSONArrayOptJSONArray = jSONObjectA3.optJSONArray("stickers");
                                                if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) == 0) {
                                                    m2.s(i0Var.x(), "convertResourcePathWorkaroundAndOperateLivePusher, stickersJsonArr is empty", null);
                                                    fVar2.k("fail:stickers is empty", dVar3);
                                                } else {
                                                    d1 d1Var = new d1(null);
                                                    d1Var.f228482a = length;
                                                    int i16 = 0;
                                                    while (true) {
                                                        if (i16 >= length) {
                                                            break;
                                                        }
                                                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                                                        if (jSONObjectOptJSONObject == null) {
                                                            m2.s(i0Var.x(), "convertResourcePathWorkaroundAndOperateLivePusher1, stickerJsonObj(%d) is null", Integer.valueOf(i16));
                                                            fVar2.k("fail:stickers is illegal", dVar3);
                                                            break;
                                                        }
                                                        String strOptString4 = jSONObjectOptJSONObject.optString(str, null);
                                                        if (x8.K0(strOptString4)) {
                                                            m2.j(i0Var.x(), "convertResourcePathWorkaroundAndOperateLivePusher1, resourcePath(%d) is empty", Integer.valueOf(i16));
                                                            fVar2.k("fail:stickers is illegal", dVar3);
                                                            break;
                                                        }
                                                        d1 d1Var2 = d1Var;
                                                        ((p81.h) i0Var.f228512o).b(fVar2, strOptString4, jSONObjectOptJSONObject.optString("md5", null), true, new z0(i0Var, i16, jSONObjectOptJSONObject, fVar2, d1Var2, jSONObjectA3));
                                                        i16++;
                                                        str = str;
                                                        d1Var = d1Var2;
                                                        length = length;
                                                    }
                                                }
                                            } else if (strOptString.equalsIgnoreCase("applyMakeup")) {
                                                String strOptString5 = jSONObjectA3.optString("makeupType", null);
                                                if (x8.K0(strOptString5)) {
                                                    m2.s(i0Var.x(), "convertResourcePathWorkaroundAndOperateLivePusher2, makeupTypeStr is empty", null);
                                                    fVar2.k("fail:makeupType is empty", dVar3);
                                                } else {
                                                    JSONObject jSONObjectOptJSONObject2 = jSONObjectA3.optJSONObject("makeup");
                                                    if (jSONObjectOptJSONObject2 == null) {
                                                        m2.s(i0Var.x(), "convertResourcePathWorkaroundAndOperateLivePusher2, makeupJsonObj is null", null);
                                                        fVar2.k("fail:makeup is null or undefined", dVar3);
                                                    } else if (strOptString5.equalsIgnoreCase("lipStick")) {
                                                        o51.k1 k1VarG3 = ((n1) i0Var.f228509i).g("applyMakeup", jSONObjectA3);
                                                        m2.j(i0Var.x(), "convertResourcePathWorkaroundAndOperateLivePusher2, type:applyMakeup, error:[%s, %s]", Integer.valueOf(k1VarG3.f316580a), k1VarG3.f316581b);
                                                        if (k1VarG3.f316580a == 0) {
                                                            dVar = dVar2;
                                                        }
                                                        fVar2.b(dVar, k1VarG3.f316582c);
                                                    } else if (strOptString5.equalsIgnoreCase("eyeShadow")) {
                                                        String strOptString6 = jSONObjectOptJSONObject2.optString(ConstantsKinda.INTENT_LITEAPP_PATH, null);
                                                        if (x8.K0(strOptString6)) {
                                                            m2.s(i0Var.x(), "convertResourcePathWorkaroundAndOperateLivePusher2, path is empty", null);
                                                            fVar2.k("fail:path is empty", dVar3);
                                                        } else {
                                                            String strOptString7 = jSONObjectOptJSONObject2.optString("pathMd5", null);
                                                            String strOptString8 = jSONObjectOptJSONObject2.optString("shimmerPosition", null);
                                                            if (x8.K0(strOptString8)) {
                                                                strArr = new String[]{strOptString6};
                                                                strArr2 = new String[]{strOptString7};
                                                                strArr3 = new String[]{ConstantsKinda.INTENT_LITEAPP_PATH};
                                                            } else {
                                                                strArr = new String[]{strOptString6, strOptString8};
                                                                strArr2 = new String[]{strOptString7, jSONObjectOptJSONObject2.optString("shimmerPositionMD5", null)};
                                                                strArr3 = new String[]{ConstantsKinda.INTENT_LITEAPP_PATH, "shimmerPosition"};
                                                            }
                                                            i0Var.u(strArr, strArr2, strArr3, jSONObjectOptJSONObject2, fVar2, jSONObjectA3);
                                                        }
                                                    } else if (strOptString5.equalsIgnoreCase("blusherStick") || strOptString5.equalsIgnoreCase("faceContour") || strOptString5.equalsIgnoreCase("eyeBrow")) {
                                                        String strOptString9 = jSONObjectOptJSONObject2.optString(ConstantsKinda.INTENT_LITEAPP_PATH, null);
                                                        if (x8.K0(strOptString9)) {
                                                            m2.s(i0Var.x(), "convertResourcePathWorkaroundAndOperateLivePusher2, path is empty", null);
                                                            fVar2.k("fail:path is empty", dVar3);
                                                        } else {
                                                            i0Var.u(new String[]{strOptString9}, new String[]{jSONObjectOptJSONObject2.optString("pathMd5", null)}, new String[]{ConstantsKinda.INTENT_LITEAPP_PATH}, jSONObjectOptJSONObject2, fVar2, jSONObjectA3);
                                                        }
                                                    } else {
                                                        m2.s(i0Var.x(), "convertResourcePathWorkaroundAndOperateLivePusher2, makeupTypeStr is illegal", null);
                                                        fVar2.k("fail:makeupType is illegal", dVar3);
                                                    }
                                                }
                                            } else {
                                                m2.s(i0Var.x(), "convertResourcePathWorkaroundAndOperateLivePusher, type is illegal", null);
                                                fVar2.h(dVar);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (strJ.contains("remove")) {
                        i0Var.F(8);
                        i0Var.E();
                        fVar2.h(dVar2);
                        i0Var.Q.k(fVar2);
                    }
                }
                if (i0Var.f228512o != null) {
                    JSONObject jSONObjectA5 = fVar2.a();
                    if (jSONObjectA5 == null) {
                        m2.s(i0Var.x(), "handleAutoPlay, dataJsonObj is null", null);
                    } else if (jSONObjectA5.has(V2TXJSAdapterConstants.PUSHER_KEY_AUTO_PUSH)) {
                        ((p81.h) i0Var.f228512o).f325772k = jSONObjectA5.optBoolean(V2TXJSAdapterConstants.PUSHER_KEY_AUTO_PUSH, false);
                    }
                }
                JSONObject jSONObjectA6 = fVar2.a();
                if (jSONObjectA6 == null) {
                    m2.s(i0Var.x(), "handlePusherUrl, dataJsonObj is null", null);
                } else {
                    i0Var.M = jSONObjectA6.optString(V2TXJSAdapterConstants.PUSHER_KEY_PUSH_URL, i0Var.M);
                }
                i0Var.Q.j(fVar2, i0Var.M);
            }
        });
        return null;
    }

    @Override // lf.a, lf.b
    public void c(final MotionEvent motionEvent) {
        G(new Runnable() { // from class: ff.i0$$g
            @Override // java.lang.Runnable
            public final void run() {
                ScaleGestureDetector scaleGestureDetector;
                i0 i0Var = this.f228532d;
                String strX = i0Var.x();
                String strQ = i0Var.q();
                MotionEvent motionEvent2 = motionEvent;
                m2.j(strX, "*** handler(%s) handlePluginTouch(%s)", strQ, motionEvent2);
                if (i0Var.f228519v || i0Var.f228520w) {
                    int pointerCount = motionEvent2.getPointerCount();
                    e1 e1Var = i0Var.f228522y;
                    if (pointerCount == 1 && motionEvent2.getAction() == 0) {
                        m2.j(i0Var.x(), "handlePluginTouch, 1 pointer action down", null);
                        e1Var.f228487d = motionEvent2;
                        x3.i(e1Var, 100L);
                    } else {
                        if (motionEvent2.getPointerCount() <= 1 || motionEvent2.getAction() != 2) {
                            return;
                        }
                        m2.j(i0Var.x(), "handlePluginTouch, 2 pointer action move", null);
                        x3.l(e1Var);
                        i0Var.A(-1.0f, -1.0f);
                        if (!i0Var.f228520w || (scaleGestureDetector = i0Var.f228521x) == null) {
                            return;
                        }
                        scaleGestureDetector.onTouchEvent(motionEvent2);
                    }
                }
            }
        });
    }

    @Override // lf.b
    public void f() {
        G(new Runnable() { // from class: ff.i0$$i
            @Override // java.lang.Runnable
            public final void run() {
                i0 i0Var = this.f228536d;
                m2.j(i0Var.x(), "*** handler(%s) handlePluginDestroy", i0Var.q());
            }
        });
    }

    @Override // lf.b
    public boolean g(ze.f fVar) {
        return true;
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.F;
    }

    @Override // af.w
    public String h() {
        return String.format("%s_%s", this.f298015e, Integer.valueOf(this.f298014d));
    }

    @Override // lf.a, lf.b
    public void j(final Surface surface) {
        G(new Runnable() { // from class: ff.i0$$h
            @Override // java.lang.Runnable
            public final void run() {
                i0 i0Var = this.f228534d;
                m2.j(i0Var.x(), "*** handler(%s) handlePluginReady", i0Var.q());
                Surface surface2 = surface;
                i0Var.f228508h = surface2;
                o oVar = i0Var.f228509i;
                if (oVar != null) {
                    oVar.setSurface(surface2);
                    i0Var.f228507g.g(surface2);
                    i0Var.r();
                }
            }
        });
    }

    @Override // lf.a, lf.b
    public void l(Bitmap bitmap) {
        m2.j(x(), "*** handler(%s) handlePluginScreenshotTaken", q());
        ze.f fVar = this.I;
        if (fVar == null) {
            m2.s(x(), "handlePluginScreenshotTaken4JsApiCall, invokeContext is null", null);
            return;
        }
        this.I = null;
        gf.c cVar = this.f228512o;
        if (cVar == null) {
            m2.s(x(), "handlePluginScreenshotTaken4JsApiCall, customHandler is null", null);
        } else {
            ((p81.h) cVar).d(fVar, bitmap);
        }
    }

    @Override // af.w
    public void n() {
        G(new Runnable() { // from class: ff.i0$$n
            @Override // java.lang.Runnable
            public final void run() {
                i0 i0Var = this.f228542d;
                o oVar = i0Var.f228509i;
                if (oVar != null) {
                    ((n1) oVar).g("stop", new JSONObject());
                    ((n1) i0Var.f228509i).a();
                }
            }
        });
    }

    @Override // af.w
    public boolean o() {
        m2.j(x(), "startIfForeground", null);
        if (this.L) {
            m2.j(x(), "startIfForeground, not in foregound", null);
            return false;
        }
        G(new Runnable() { // from class: ff.i0$$e
            @Override // java.lang.Runnable
            public final void run() {
                i0 i0Var = this.f228529d;
                if (i0Var.f228509i != null) {
                    m2.j(i0Var.x(), "startIfForeground, do start", null);
                    i0Var.f228509i.g("start", new JSONObject());
                }
            }
        });
        return true;
    }

    @Override // lf.b
    public void p(SurfaceTexture surfaceTexture) {
        j(new Surface(surfaceTexture));
    }

    public final void r() {
        if (this.f228514q == 0 || this.f228515r == 0 || this.f228509i == null) {
            return;
        }
        m2.j(x(), "adjustHtmlSize, size:[%d, %d]", Integer.valueOf(this.f228514q), Integer.valueOf(this.f228515r));
        if (this.Q.a(this.f228513p) && this.L) {
            m2.j(x(), "adjustHtmlSize, i am pip player, isWebViewInBackground", null);
            return;
        }
        ((n1) this.f228509i).setSurfaceSize(this.f228514q, this.f228515r);
        this.f228507g.f(new Size(this.f228514q, this.f228515r));
    }

    public final void s(ze.f fVar) {
        gf.c cVar = this.f228512o;
        if (cVar != null) {
            b1 b1Var = new b1(this);
            p81.h hVar = (p81.h) cVar;
            hVar.getClass();
            if (fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b) {
                com.tencent.mm.plugin.appbrand.extendplugin.b bVar = (com.tencent.mm.plugin.appbrand.extendplugin.b) fVar;
                JSONObject jSONObjectA = bVar.a();
                String strOptString = jSONObjectA.has(V2TXJSAdapterConstants.PUSHER_KEY_BACKGROUND_IMAGE) ? jSONObjectA.optString(V2TXJSAdapterConstants.PUSHER_KEY_BACKGROUND_IMAGE) : null;
                String strOptString2 = jSONObjectA.optString("backgroundMD5");
                if (!x8.K0(strOptString)) {
                    l81.f.e(bVar.l(), strOptString, false, strOptString2, new p81.c(hVar, b1Var, strOptString));
                } else {
                    m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "convertBackgroundImageToLocalPath, url is null", null);
                    b1Var.b(strOptString, "");
                }
            }
        }
    }

    public final void t(ze.f fVar) {
        if (this.f228512o == null || x8.K0(this.f228516s)) {
            return;
        }
        gf.c cVar = this.f228512o;
        String str = this.f228516s;
        String str2 = this.f228517t;
        j0 j0Var = new j0(this);
        p81.h hVar = (p81.h) cVar;
        hVar.getClass();
        if (fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b) {
            com.tencent.mm.plugin.appbrand.extendplugin.b bVar = (com.tencent.mm.plugin.appbrand.extendplugin.b) fVar;
            if (x8.K0(str)) {
                m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "convertFilterImageToLocalPath, url is null", null);
            } else {
                l81.f.e(bVar.l(), str, false, str2, new p81.d(hVar, j0Var, str));
            }
        }
    }

    public final void u(String[] strArr, String[] strArr2, String[] strArr3, JSONObject jSONObject, ze.f fVar, JSONObject jSONObject2) {
        int length = strArr.length;
        d1 d1Var = new d1(null);
        d1Var.f228482a = length;
        for (int i16 = 0; i16 < length; i16++) {
            ((p81.h) this.f228512o).b(fVar, strArr[i16], strArr2[i16], false, new a1(this, i16, jSONObject, strArr3, fVar, d1Var, jSONObject2));
        }
    }

    public final void v(Activity activity, final ze.f fVar) throws JSONException {
        gf.c cVar;
        int i16 = this.f228518u;
        this.f228518u = i16 + 1;
        if (i16 > 5) {
            m2.j(x(), "doInvokeInsertAfterRequestPermission, avoid dead loop", null);
            m2.j(x(), "doInvokeInsertAfterRequestPermission, invoke insertInternal", null);
            fVar.h(f51.g.f225975n);
            return;
        }
        ib1.e1.a(fVar.getAppId(), new n0(this, activity, fVar));
        ib1.e1.a(fVar.getAppId(), new p0(this, activity, fVar));
        if (!ue.u.a(activity, fVar.l(), "android.permission.CAMERA", 117, "", "")) {
            m2.j(x(), "doInvokeInsertAfterRequestPermission, no Camera Permission", null);
            return;
        }
        if (!ue.u.a(activity, fVar.l(), "android.permission.RECORD_AUDIO", 118, "", "")) {
            m2.j(x(), "doInvokeInsertAfterRequestPermission, no Microphone Permission", null);
            return;
        }
        m2.j(x(), "doInvokeInsertAfterRequestPermission, invoke insertInternal", null);
        if (this.f228509i == null) {
            m2.j(x(), "insert, adapter is null", null);
            return;
        }
        TXLiveBase.setAppVersion(String.format("weixin_%s", fVar.getAppId()));
        this.f228513p = fVar;
        if (fVar.l() instanceof p5) {
            this.L = !((p5) r11).R;
        } else {
            m2.s(x(), "insert, component is not AppBrandPageView", null);
        }
        fVar.m(new x0(this));
        JSONObject jSONObjectA = fVar.a();
        D(fVar, jSONObjectA);
        C(jSONObjectA);
        if (jSONObjectA.has(V2TXJSAdapterConstants.PUSHER_KEY_FOCUS_MODE)) {
            this.f228519v = jSONObjectA.optInt(V2TXJSAdapterConstants.PUSHER_KEY_FOCUS_MODE, 0) != 0;
        }
        if (jSONObjectA.has(V2TXJSAdapterConstants.PUSHER_KEY_ZOOM)) {
            this.f228520w = jSONObjectA.optBoolean(V2TXJSAdapterConstants.PUSHER_KEY_ZOOM, false);
        }
        B(jSONObjectA);
        Bundle bundleB = cf.a.b(jSONObjectA);
        gf.c cVar2 = this.f228512o;
        if (cVar2 != null) {
            b41.c cVarR3 = b41.e.f11854e.R3(b41.d.f11851h, new p81.g((p81.h) cVar2, this, this));
            m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "checkCanInsertLivePusher, status: %s", cVarR3);
            final String str = cVarR3 instanceof b41.a ? ((b41.a) cVarR3).f11845a : null;
            if (!x8.K0(str)) {
                m2.j(x(), "insert fail, message:%s", str);
                fVar.k("fail: can not insert LivePusher now", f51.g.f225966e);
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: ff.i0$$m
                    @Override // java.lang.Runnable
                    public final void run() {
                        co.a.makeText(fVar.getContext(), str, 0).show();
                    }
                });
                return;
            }
        }
        o51.k1 k1VarH = ((n1) this.f228509i).h(bundleB);
        m2.j(x(), "insert, code:%d info:%s", Integer.valueOf(k1VarH.f316580a), k1VarH.f316581b);
        fVar.b(k1VarH.f316580a == 0 ? f51.f.f225946a : f51.f.f225949d, k1VarH.f316582c);
        s(fVar);
        t(fVar);
        if (k1VarH.f316580a != 0 || (cVar = this.f228512o) == null) {
            return;
        }
        ((p81.h) cVar).f(this, this.f228513p, bundleB);
    }

    public String w() {
        return q() + "@" + hashCode();
    }

    public final String x() {
        return String.format("%s(%s)", "MicroMsg.SameLayer.LivePusherPluginHandler", q());
    }

    public final int y() {
        if (a3.f181960a.getSystemService("window") != null) {
            return ((WindowManager) a3.f181960a.getSystemService("window")).getDefaultDisplay().getRotation();
        }
        m2.e(x(), "getRotationAngle, window service is null", null);
        return 0;
    }

    public final boolean z(int i16) {
        if (i16 == this.A) {
            return false;
        }
        this.A = i16;
        m2.j("MicroMsg.SameLayer.LivePusherPluginHandler", "notifyOrientationChanged, new angle:%s", Integer.valueOf(i16));
        o oVar = this.f228509i;
        if (oVar == null) {
            return false;
        }
        oVar.m(i16);
        this.f228507g.o().j(i16);
        return true;
    }
}
