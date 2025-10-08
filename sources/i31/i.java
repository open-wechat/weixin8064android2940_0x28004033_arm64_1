package i31;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import j20.u;
import j20.x;
import java.util.HashMap;
import java.util.Map;
import jd.o;
import org.json.JSONObject;
import p31.a0;
import p31.d0;
import p31.e0;
import p31.g0;
import p31.h0;
import p31.j0;
import p31.k0;
import p31.p0;
import p31.q0;
import p31.r0;
import p31.s0;
import p31.t0;

/* loaded from: classes6.dex */
public class i extends d {
    public static final int CTRL_INDEX = 666;
    public static final String NAME = "operateGameRecorder";

    /* renamed from: g, reason: collision with root package name */
    public final a f266553g = new a();

    /* renamed from: h, reason: collision with root package name */
    public r11.f f266554h = null;

    /* renamed from: i, reason: collision with root package name */
    public String f266555i = null;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, final int i16) {
        final c0 c0Var = (c0) lVar;
        String strOptString = jSONObject.optString("operationType");
        m2.j("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: operating game screen recorder: %s json: %s", strOptString, jSONObject.toString());
        if (((u) ((x) n0.c(x.class))).fa(c0Var.getAppId(), c0Var.I0().a0().f72851g).booleanValue()) {
            m2.s("MicroMsg.WAGameJsApiScreenRecorderOperate", "is game living", null);
            F(c0Var, i16, 1, 112, "game is living, not support record now");
            return;
        }
        if (!"start".equalsIgnoreCase(strOptString)) {
            if ("pause".equalsIgnoreCase(strOptString)) {
                if (!c0Var.l0().R) {
                    m2.s("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: current game is not in foreground. ignore pause!", null);
                    F(c0Var, i16, 2, -2, "can not pause in background");
                    return;
                }
                q0 q0VarB = q0.b(c0Var.getAppId(), c0Var);
                t0 t0Var = new t0() { // from class: i31.i$$c
                    @Override // p31.t0
                    public final void a(int i17, int i18, String str, Object obj) {
                        t8 t8Var = c0Var;
                        int i19 = i16;
                        i iVar = this.f266559a;
                        iVar.getClass();
                        m2.j("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: pause result %d, %d, %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
                        if (i17 != 0 || i18 != 0) {
                            iVar.F(t8Var, i19, i17, i18, str);
                        } else {
                            iVar.G(t8Var, i19, null);
                            iVar.f266553g.y(t8Var);
                        }
                    }
                };
                q0VarB.getClass();
                m2.j("MicroMsg.GameRecorderMgr", "hy: trigger pause", null);
                q0VarB.f324046a.postToWorker(new d0(q0VarB, t0Var));
                return;
            }
            if ("resume".equalsIgnoreCase(strOptString)) {
                if (!c0Var.l0().R) {
                    m2.s("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: current game is not in foreground. ignore resume!", null);
                    F(c0Var, i16, 2, -2, "can not resume in background");
                    return;
                }
                q0 q0VarB2 = q0.b(c0Var.getAppId(), c0Var);
                t0 t0Var2 = new t0() { // from class: i31.i$$a
                    @Override // p31.t0
                    public final void a(int i17, int i18, String str, Object obj) {
                        t8 t8Var = c0Var;
                        int i19 = i16;
                        i iVar = this.f266556a;
                        iVar.getClass();
                        m2.j("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: resume result %d, %d, %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
                        if (i17 != 0 || i18 != 0) {
                            iVar.F(t8Var, i19, i17, i18, str);
                        } else {
                            iVar.G(t8Var, i19, null);
                            iVar.f266553g.z(t8Var);
                        }
                    }
                };
                q0VarB2.getClass();
                m2.j("MicroMsg.GameRecorderMgr", "hy: trigger resume", null);
                q0VarB2.f324046a.postToWorker(new e0(q0VarB2, t0Var2));
                return;
            }
            if ("abort".equalsIgnoreCase(strOptString)) {
                q0 q0VarB3 = q0.b(c0Var.getAppId(), c0Var);
                t0 t0Var3 = new t0() { // from class: i31.i$$g
                    @Override // p31.t0
                    public final void a(int i17, int i18, String str, Object obj) {
                        t8 t8Var = c0Var;
                        int i19 = i16;
                        i iVar = this.f266571a;
                        iVar.getClass();
                        m2.j("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: abort result %d, %d, %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
                        if (i17 != 0 || i18 != 0) {
                            iVar.F(t8Var, i19, i17, i18, str);
                            return;
                        }
                        iVar.G(t8Var, i19, null);
                        a aVar = iVar.f266553g;
                        aVar.u(t8Var);
                        m2.j("MicroMsg.OnGameRecorderStateChangeEvent", "hy: dispatch abort", null);
                        HashMap map = new HashMap(1);
                        map.put("state", "abort");
                        aVar.t(map);
                        aVar.m();
                    }
                };
                q0VarB3.getClass();
                m2.j("MicroMsg.GameRecorderMgr", "hy: trigger abort", null);
                q0VarB3.f324046a.postToWorker(new h0(q0VarB3, t0Var3));
                return;
            }
            if (!"stop".equalsIgnoreCase(strOptString)) {
                m2.e("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: invalid operate type: %s", strOptString);
                c0Var.a(i16, o(String.format("fail: not valid operate type: %s", strOptString)));
                return;
            }
            q0 q0VarB4 = q0.b(c0Var.getAppId(), c0Var);
            t0 t0Var4 = new t0() { // from class: i31.i$$f
                @Override // p31.t0
                public final void a(int i17, int i18, String str, Object obj) {
                    r0 r0Var;
                    final t8 t8Var = c0Var;
                    final int i19 = i16;
                    p0 p0Var = (p0) obj;
                    final i iVar = this.f266568a;
                    iVar.getClass();
                    m2.j("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: stop result %d, %d, %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
                    if (i17 != 0 || i18 != 0) {
                        iVar.F(t8Var, i19, i17, i18, str);
                        return;
                    }
                    iVar.f266555i = null;
                    if (p0Var == null || (r0Var = p0Var.f324041a) == null || x8.K0(((c) r0Var).f266540a)) {
                        m2.e("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: callback ok without path!", null);
                        iVar.F(t8Var, i19, 1, -1, "stop success without filePath!");
                    } else {
                        final c cVar = (c) p0Var.f324041a;
                        final c cVar2 = (c) p0Var.f324042b;
                        q0 q0VarB5 = q0.b(t8Var.getAppId(), t8Var);
                        q0VarB5.f324046a.postToWorker(new j0(q0VarB5, cVar.f266540a, new t0() { // from class: i31.i$$h
                            @Override // p31.t0
                            public final void a(int i26, int i27, String str2, Object obj2) {
                                t8 t8Var2 = t8Var;
                                int i28 = i19;
                                k0 k0Var = (k0) obj2;
                                i iVar2 = iVar;
                                iVar2.getClass();
                                if (i26 != 0 || i27 != 0) {
                                    iVar2.F(t8Var2, i28, i26, i27, str2);
                                    return;
                                }
                                HashMap map = new HashMap();
                                c cVar3 = cVar;
                                map.put(ConstantsKinda.INTENT_LITEAPP_PATH, cVar3.f266541b);
                                c cVar4 = cVar2;
                                map.put("thumbPath", cVar4.f266541b);
                                iVar2.G(t8Var2, i28, map);
                                long j16 = k0Var.f324017a * 1000;
                                long j17 = k0Var.f324018b;
                                a aVar = iVar2.f266553g;
                                aVar.u(t8Var2);
                                Long lValueOf = Long.valueOf(j16);
                                Long lValueOf2 = Long.valueOf(j17);
                                String str3 = cVar3.f266541b;
                                m2.j("MicroMsg.OnGameRecorderStateChangeEvent", "hy: dispatch stop: %s, %d, %d", str3, lValueOf, lValueOf2);
                                HashMap map2 = new HashMap(4);
                                map2.put("state", "stop");
                                map2.put("tempFilePath", str3);
                                map2.put("tempThumbPath", cVar4.f266541b);
                                map2.put("duration", Long.valueOf(j16));
                                map2.put("fileSize", Long.valueOf(j17));
                                aVar.t(map2);
                                aVar.m();
                            }
                        }));
                    }
                }
            };
            q0VarB4.getClass();
            m2.j("MicroMsg.GameRecorderMgr", "hy: trigger stop", null);
            q0VarB4.f324046a.postToWorker(new g0(q0VarB4, t0Var4));
            return;
        }
        jd.g gVar = (l31.a) c0Var.l0().P0(l31.a.class);
        MagicBrushView magicBrushView = gVar == null ? null : ((o) gVar).f279266g;
        if (magicBrushView == null) {
            m2.e("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: cannot retrieve magicbrush view!", null);
            F(c0Var, i16, 1, 111, "game view not prepared");
            return;
        }
        if (!c0Var.l0().R) {
            m2.s("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: current game is not in foreground. ignore start!", null);
            F(c0Var, i16, 2, -2, "can not start in background");
            return;
        }
        m31.u uVar = (m31.u) magicBrushView.getF30090e();
        int surfaceWidth = uVar.getSurfaceWidth();
        int surfaceHeight = uVar.getSurfaceHeight();
        int iOptInt = jSONObject.optInt("duration");
        int iOptInt2 = jSONObject.optInt(V2TXJSAdapterConstants.PUSHER_KEY_FPS);
        int iOptInt3 = jSONObject.optInt(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE) * 1000;
        int iOptInt4 = jSONObject.optInt("gop");
        boolean zOptBoolean = jSONObject.optBoolean("hookBgm", true);
        if (c0Var.getFileSystem() == null) {
            m2.s("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: not file system", null);
            F(c0Var, i16, 1, -1, "no file system!");
            return;
        }
        c cVarC = C(c0Var, "src_game_screenrecord.mp4", true);
        c cVarC2 = C(c0Var, "src_game_screenrecord_thumb.jpg", true);
        if (cVarC == null || cVarC2 == null) {
            m2.e("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: WAGameJsApiScreenRecorderOperate, alloc file failed", null);
            F(c0Var, i16, 1, -1, "internal create file failed!");
            return;
        }
        m2.j("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: given duration: %d, fps: %d, bitrate: %d, gop: %d, width: %d, height: %d, srcFileName: %s, srcThumbPath: %s, hookBgm: %b", Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2), Integer.valueOf(iOptInt3), Integer.valueOf(iOptInt4), Integer.valueOf(surfaceWidth), Integer.valueOf(surfaceHeight), cVarC.f266540a, cVarC2.f266540a, Boolean.valueOf(zOptBoolean));
        s0 s0Var = new s0();
        s0Var.f324056a = surfaceWidth;
        s0Var.f324057b = surfaceHeight;
        s0Var.f324063h = iOptInt;
        s0Var.f324060e = iOptInt2;
        s0Var.f324061f = iOptInt3;
        s0Var.f324062g = iOptInt4;
        s0Var.f324058c = cVarC;
        s0Var.f324059d = cVarC2;
        s0Var.f324064i = zOptBoolean;
        boolean z16 = x8.f182599a;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        q0 q0VarB5 = q0.b(c0Var.getAppId(), c0Var);
        t0 t0Var5 = new t0() { // from class: i31.i$$d
            @Override // p31.t0
            public final void a(int i17, int i18, String str, Object obj) {
                final i iVar = this.f266562a;
                long j16 = jElapsedRealtime;
                final c0 c0Var2 = c0Var;
                int i19 = i16;
                iVar.getClass();
                boolean z17 = x8.f182599a;
                m2.j("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: request start done! using: %d ms, %d, %d, %s", Long.valueOf(SystemClock.elapsedRealtime() - j16), Integer.valueOf(i17), Integer.valueOf(i18), str);
                if (i17 != 0 || i18 != 0) {
                    iVar.F(c0Var2, i19, i17, i18, str);
                    return;
                }
                iVar.f266555i = c0Var2.getAppId();
                iVar.f266554h = new r11.f() { // from class: i31.i$$i
                    @Override // r11.f
                    public final void a(String str2, r11.b bVar) {
                        final i iVar2 = iVar;
                        final c0 c0Var3 = c0Var2;
                        iVar2.getClass();
                        if (bVar == r11.b.BACKGROUND && !x8.K0(str2) && str2.equals(iVar2.f266555i)) {
                            m2.j("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: %s trigger background, pause recording", str2);
                            q0 q0VarB6 = q0.b(c0Var3.getAppId(), c0Var3);
                            t0 t0Var6 = new t0() { // from class: i31.i$$j
                                @Override // p31.t0
                                public final void a(int i26, int i27, String str3, Object obj2) {
                                    i iVar3 = iVar2;
                                    iVar3.getClass();
                                    m2.j("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: active pause result %d, %d, %s", Integer.valueOf(i26), Integer.valueOf(i27), str3);
                                    if (i26 == 0 && i27 == 0) {
                                        iVar3.f266553g.y(c0Var3);
                                    }
                                }
                            };
                            q0VarB6.getClass();
                            m2.j("MicroMsg.GameRecorderMgr", "hy: trigger pause", null);
                            q0VarB6.f324046a.postToWorker(new d0(q0VarB6, t0Var6));
                            return;
                        }
                        if (bVar == r11.b.FOREGROUND && !x8.K0(str2) && str2.equals(iVar2.f266555i)) {
                            m2.j("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: %s trigger foreground, resume recording", str2);
                            q0 q0VarB7 = q0.b(c0Var3.getAppId(), c0Var3);
                            t0 t0Var7 = new t0() { // from class: i31.i$$k
                                @Override // p31.t0
                                public final void a(int i26, int i27, String str3, Object obj2) {
                                    i iVar3 = iVar2;
                                    iVar3.getClass();
                                    m2.j("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: active resume result %d, %d, %s", Integer.valueOf(i26), Integer.valueOf(i27), str3);
                                    if (i26 == 0 && i27 == 0) {
                                        iVar3.f266553g.z(c0Var3);
                                    }
                                }
                            };
                            q0VarB7.getClass();
                            m2.j("MicroMsg.GameRecorderMgr", "hy: trigger resume", null);
                            q0VarB7.f324046a.postToWorker(new e0(q0VarB7, t0Var7));
                            return;
                        }
                        if (bVar == r11.b.DESTROYED) {
                            Map map = q0.f324044g;
                            synchronized (q0.class) {
                                ((HashMap) q0.f324044g).remove(str2);
                            }
                            if (!x8.K0(str2) && str2.equals(iVar2.f266555i)) {
                                q0 q0VarB8 = q0.b(c0Var3.getAppId(), c0Var3);
                                i$$b i__b = new i$$b();
                                q0VarB8.getClass();
                                m2.j("MicroMsg.GameRecorderMgr", "hy: trigger abort", null);
                                q0VarB8.f324046a.postToWorker(new h0(q0VarB8, i__b));
                            }
                            iVar2.f266555i = null;
                            if (c0Var3.I0() == null || c0Var3.I0().M == null) {
                                return;
                            }
                            c0Var3.I0().M.c(iVar2.f266554h);
                        }
                    }
                };
                if (c0Var2.I0() != null && c0Var2.I0().M != null) {
                    c0Var2.I0().M.a(iVar.f266554h);
                }
                iVar.G(c0Var2, i19, null);
                a aVar = iVar.f266553g;
                aVar.u(c0Var2);
                m2.j("MicroMsg.OnGameRecorderStateChangeEvent", "hy: dispatch start", null);
                HashMap map = new HashMap(1);
                map.put("state", "start");
                aVar.t(map);
                aVar.m();
            }
        };
        i$$e i__e = new i$$e(this, c0Var);
        MagicBrushView magicBrushView2 = (MagicBrushView) q0VarB5.f324047b.f323986b.get();
        if (magicBrushView2 != null) {
            magicBrushView2.b(false, 1, new a0(q0VarB5, t0Var5, s0Var, i__e, magicBrushView2));
        } else {
            m2.s("MicroMsg.GameRecorderMgr", "hy: view lost", null);
            t0Var5.a(1, -2, "view lost", null);
        }
    }

    public final void F(t8 t8Var, int i16, int i17, int i18, String str) {
        String str2 = String.format("fail: errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        HashMap map = new HashMap(1);
        map.put("errCode", Integer.valueOf(i18));
        t8Var.a(i16, r(str2, map));
        this.f266553g.x(t8Var, i18, str);
    }

    public final void G(t8 t8Var, int i16, Map map) {
        HashMap map2 = new HashMap(1);
        map2.put("errCode", 0);
        if (map != null) {
            map2.putAll(map);
        }
        t8Var.a(i16, r("ok", map2));
    }
}
