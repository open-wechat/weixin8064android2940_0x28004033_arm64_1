package nd4;

import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.util.Size;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import com.tencent.mm.repairer.config.ilink_voip.RepairerConfigVoIPBluetoothQuickAcceptEnable;
import com.tencent.mm.repairer.config.voip.setting.RepairerConfigVoIPSupportShortcutAnswer;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wxmm.v2helper;
import java.util.Iterator;
import jt.s0;
import rg0.j1;
import v55.c1;
import vn.w0;

/* loaded from: classes13.dex */
public final class b0 {

    /* renamed from: a */
    public static final b0 f310384a = new b0();

    /* renamed from: b */
    public static boolean f310385b = true;

    /* renamed from: c */
    public static boolean f310386c = true;

    /* renamed from: d */
    public static boolean f310387d = false;

    /* renamed from: e */
    public static boolean f310388e = true;

    /* renamed from: f */
    public static boolean f310389f;

    /* renamed from: g */
    public static boolean f310390g;

    /* renamed from: h */
    public static boolean f310391h;

    /* renamed from: i */
    public static boolean f310392i;

    /* renamed from: j */
    public static boolean f310393j;

    /* renamed from: k */
    public static final boolean f310394k;

    /* renamed from: l */
    public static boolean f310395l;

    /* renamed from: m */
    public static boolean f310396m;

    static {
        f310394k = Process.myUid() / 100000 != 0;
    }

    public static final boolean c() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_decode_thread_independence, true);
    }

    public static final boolean e() {
        boolean zBa = ((jk.g) ((s0) bv4.n0.c(s0.class))).Ba();
        m2.j("MicroMsg.VoipRendererHelper", "checkVoIPShortcutAnswer: isBluetoothScoSupported: " + zBa, null);
        if (!zBa) {
            return false;
        }
        fd4.f fVar = fd4.f.f227957a;
        int i16 = fd4.f.f227958b;
        m2.j("MicroMsg.VoipRendererHelper", "checkVoIPShortcutAnswer: voipCoreType: " + i16, null);
        if (i16 == 1) {
            c1 c1Var = c1.f378898a;
            int iG = c1Var.g(new RepairerConfigVoIPSupportShortcutAnswer());
            new RepairerConfigVoIPSupportShortcutAnswer();
            Integer num = -1;
            return ((num instanceof Integer) && iG == num.intValue()) ? qy1.d.g().c(new RepairerConfigVoIPSupportShortcutAnswer()) == 1 : c1Var.g(new RepairerConfigVoIPSupportShortcutAnswer()) == 1;
        }
        if (i16 != 3) {
            m2.j("MicroMsg.VoipRendererHelper", "checkVoIPShortcutAnswer: Invalid VoipCoreType", null);
            return false;
        }
        if (Settings.Global.getInt(a3.f181960a.getContentResolver(), "bluetooth_voip_state", 0) == 1) {
            return f310384a.l();
        }
        return false;
    }

    public static final boolean f() {
        fd4.f fVar = fd4.f.f227957a;
        int i16 = fd4.f.f227958b;
        m2.j("MicroMsg.VoipRendererHelper", "checkVoIPShortcutAnswer: voipCoreType: " + i16, null);
        if (i16 != 1) {
            if (i16 == 3) {
                return f310384a.l();
            }
            m2.j("MicroMsg.VoipRendererHelper", "checkVoIPShortcutAnswer: Invalid VoipCoreType", null);
            return false;
        }
        c1 c1Var = c1.f378898a;
        int iG = c1Var.g(new RepairerConfigVoIPSupportShortcutAnswer());
        new RepairerConfigVoIPSupportShortcutAnswer();
        Integer num = -1;
        return ((num instanceof Integer) && iG == num.intValue()) ? qy1.d.g().c(new RepairerConfigVoIPSupportShortcutAnswer()) == 1 : c1Var.g(new RepairerConfigVoIPSupportShortcutAnswer()) == 1;
    }

    public static final boolean g() {
        Object next;
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_android_support_shortcut_voip_manufacture_list, "", true);
        kotlin.jvm.internal.o.f(strFa, "getExpt(...)");
        if (kotlin.jvm.internal.o.b(strFa, "")) {
            return true;
        }
        Iterator it = wk5.n0.b0(strFa, new String[]{","}, false, 0, 6, null).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (wk5.i0.n((String) next, Build.MANUFACTURER, false)) {
                break;
            }
        }
        return next != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int h() {
        /*
            nd4.b0 r0 = nd4.b0.f310384a
            boolean r0 = r0.b()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L3b
            v55.c1 r0 = v55.c1.f378898a
            v55.y r3 = v55.y.RepairerConfig_VOIP_FaceBeautyParams_Int
            r4 = -1
            int r5 = r0.i(r3, r4)
            r6 = 2
            if (r5 == r4) goto L20
            int r0 = r0.i(r3, r4)
            if (r0 != r6) goto L1e
            r0 = r2
            goto L36
        L1e:
            r0 = r1
            goto L36
        L20:
            vn.o r0 = vn.v1.f384945m
            int r0 = r0.f384879y
            if (r0 != r2) goto L1e
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r3 = iw1.d0.clicfg_voip_xsetting_allow_voip_use_facebeautyrank
            oy1.e r0 = (oy1.e) r0
            boolean r0 = r0.Na(r3, r1)
        L36:
            if (r0 == 0) goto L39
            goto L3c
        L39:
            r6 = r2
            goto L3c
        L3b:
            r6 = r1
        L3c:
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_VOIP_FACEBEAUTY_CUSTOM_STRING
            r4 = 0
            java.lang.String r0 = r0.v(r3, r4)
            if (r0 != 0) goto L4e
            return r6
        L4e:
            lf0.g r3 = new lf0.g
            r3.<init>(r0)
            java.lang.String r0 = "version"
            boolean r4 = r3.has(r0)     // Catch: java.lang.Exception -> L65
            if (r4 != r2) goto L5d
            r1 = r2
        L5d:
            if (r1 == 0) goto L72
            int r0 = r3.getInt(r0)     // Catch: java.lang.Exception -> L65
            r6 = r0
            goto L72
        L65:
            r0 = move-exception
            java.lang.String r1 = ""
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "safeGetInt"
            com.tencent.mm.sdk.platformtools.m2.m(r2, r1, r0)
        L72:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: nd4.b0.h():int");
    }

    public static final Size i() {
        int i16 = c1.f378898a.i(v55.y.RepairerConfig_VOIP_ForceHardCameraInit_Int, 0);
        if (i16 == 0) {
            return null;
        }
        if (i16 == 1) {
            return new Size(480, v2helper.VOIP_ENC_HEIGHT_LV1);
        }
        if (i16 == 2) {
            return new Size(640, 480);
        }
        if (i16 == 3) {
            return new Size(1280, TAVExporter.VIDEO_EXPORT_WIDTH);
        }
        if (i16 != 4) {
            return null;
        }
        return new Size(1920, 1080);
    }

    public static final Size j() {
        int i16 = c1.f378898a.i(v55.y.RepairerConfig_VOIP_ForceHardEncode_Int, 0);
        if (i16 == 1) {
            return new Size(480, v2helper.VOIP_ENC_HEIGHT_LV1);
        }
        if (i16 == 2) {
            return new Size(640, 480);
        }
        if (i16 == 3) {
            return new Size(1280, TAVExporter.VIDEO_EXPORT_WIDTH);
        }
        if (i16 != 4) {
            return null;
        }
        return new Size(1920, 1080);
    }

    public static final XEffectConfig k() {
        String strV = j1.u().d().v(y2.USERINFO_VOIP_FACEBEAUTY_CUSTOM_STRING, "");
        return kotlin.jvm.internal.o.b(strV, "") ? m() : new XEffectConfig(new lf0.g(strV));
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.tencent.mm.plugin.xlabeffect.XEffectConfig m() {
        /*
            Method dump skipped, instructions count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nd4.b0.m():com.tencent.mm.plugin.xlabeffect.XEffectConfig");
    }

    public static final void n() {
        f310387d = true;
        f310395l = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_fix_camera_fold_up, true);
        ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_voip_camera_black_retry_timeout, 10);
        f310385b = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_xsetting_allow_voip_decode_use_cropsize, true);
        c1 c1Var = c1.f378898a;
        v55.y yVar = v55.y.RepairerConfig_VOIP_VoIPPreRender_Int;
        f310386c = c1Var.i(yVar, 0) != 0 ? c1Var.i(yVar, 0) == 1 : ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_xsetting_voip_prerender, true);
        f310389f = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_orientation_enable, false);
        f310393j = a3.d().getBoolean("settings_landscape_mode", false);
        boolean zA = oj.A();
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voip_orientation_pad_ignore_landscape_mode, false);
        boolean zNa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voip_orientation_check_landscape_mode, true);
        if ((!zA || !zNa) && zNa2) {
            f310389f &= f310393j;
        }
        boolean z16 = f310389f;
        boolean z17 = f310394k;
        f310389f = z16 && !z17;
        f310390g = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_orientation_apply_system_rotate_locked_enable, false);
        f310391h = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_orientation_float_window_enable, false);
        m2.j("MicroMsg.VoipRendererHelper", "initVoIPStrategy, isPad:" + zA + ", padIgnoreLandscapeMode:" + zNa + ", checkLandscapeMode:" + zNa2 + ", isLandscapeMode:" + f310393j + ", isMultipleUser:" + z17 + ", adaptiveRotateEnable:" + f310389f + ", adaptiveRotateApplySystemRotateLockedEnable:" + f310390g + ", adaptiveRotateFloatWindowEnable:" + f310391h, null);
        f310392i = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voip_launch_fs_wait_flutter_engine_android, false);
        f310388e = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_ringtone_ilink_floatcard_playing, true);
        f310396m = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voip_fix_render_reuse_error, false);
    }

    public static final boolean o() {
        c1 c1Var = c1.f378898a;
        v55.y yVar = v55.y.RepairerConfig_VOIP_CameraChangePreviewSizeLow_Int;
        if (c1Var.i(yVar, 0) != 0) {
            return c1Var.i(yVar, 0) == 1;
        }
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_camera_change_previewsize_lower, false);
    }

    public static final boolean p() {
        return (w0.m().equals("MI 5C") && eo.e0.i()) ? false : true;
    }

    public static final int r() {
        if (c1.f378898a.i(v55.y.RepairerConfig_VOIP_CameraChangePreviewSizeLow_Int, 0) != 0) {
            return 0;
        }
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_temperature_threshold, 38);
    }

    public final boolean a() {
        String strV = j1.u().d().v(y2.USERINFO_VOIP_FACEBEAUTY_CUSTOM_STRING, "");
        if (kotlin.jvm.internal.o.b(strV, "") || strV == null) {
            return b();
        }
        lf0.g gVar = new lf0.g(strV);
        try {
        } catch (Exception e16) {
            m2.m("safeGetInt", "", e16);
        }
        int i16 = gVar.has(ProviderConstants.API_COLNAME_FEATURE_VERSION) ? gVar.getInt(ProviderConstants.API_COLNAME_FEATURE_VERSION) : 0;
        return i16 != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x01dd A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b() {
        /*
            Method dump skipped, instructions count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nd4.b0.b():boolean");
    }

    public final boolean d(String str) {
        lf0.g gVar = new lf0.g(str);
        int iOptInt = gVar.optInt("code");
        m2.j("MicroMsg.VoipRendererHelper", "gpu faceBeauty black list is " + str, null);
        String strE = um0.n.f374270d.e();
        if (x8.K0(strE)) {
            return false;
        }
        try {
            lf0.g gVar2 = new lf0.g(strE);
            boolean z16 = true;
            if (iOptInt != 0) {
                if (iOptInt != gVar2.optInt("code")) {
                    z16 = false;
                }
                if (z16) {
                    m2.j("MicroMsg.VoipRendererHelper", "code is fit " + z16 + " cause code fit", null);
                }
            } else {
                if (!kotlin.jvm.internal.o.b(gVar.optString("vendor"), gVar2.optString("vendor")) || !kotlin.jvm.internal.o.b(gVar.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME), gVar2.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)) || !kotlin.jvm.internal.o.b(gVar.optString(ProviderConstants.API_COLNAME_FEATURE_VERSION), gVar2.optString(ProviderConstants.API_COLNAME_FEATURE_VERSION))) {
                    z16 = false;
                }
                if (z16) {
                    m2.j("MicroMsg.VoipRendererHelper", "code is fit " + z16 + " cause name and vendor and version fit", null);
                }
            }
            return z16;
        } catch (Exception e16) {
            m2.n("MicroMsg.VoipRendererHelper", e16, "checkPermissionByGpuInfo error", new Object[0]);
            return false;
        }
    }

    public final boolean l() {
        int iG = c1.f378898a.g(new RepairerConfigVoIPBluetoothQuickAcceptEnable());
        if (iG == -1) {
            return false;
        }
        if (iG == 1) {
            return true;
        }
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_ilink_bluetooth_quick_accept_enable, false);
    }

    public final XEffectConfig q(lf0.g gVar) {
        XEffectConfig xEffectConfig = new XEffectConfig();
        double d16 = 100;
        xEffectConfig.f178383g = (int) (gVar.optDouble("skinSmooth") * d16);
        xEffectConfig.f178386m = (int) (gVar.optDouble("skinBright") * d16);
        xEffectConfig.B = (int) (gVar.optDouble("eyeBigger") * d16);
        xEffectConfig.f178387n = (int) (gVar.optDouble("eyeBright") * d16);
        xEffectConfig.f178385i = (int) (gVar.optDouble("faceThin") * d16);
        xEffectConfig.f178391r = (int) (gVar.optDouble("sharpenFilter") * d16);
        xEffectConfig.f178393t = (int) (gVar.optDouble("smallHead") * d16);
        xEffectConfig.f178390q = (int) (gVar.optDouble("smileFolds") * d16);
        xEffectConfig.f178389p = (int) (gVar.optDouble("eyePouch") * d16);
        xEffectConfig.f178392s = (int) (gVar.optDouble("teethBright") * d16);
        xEffectConfig.f178396w = (int) (gVar.optDouble("wingOfNose") * d16);
        xEffectConfig.f178395v = (int) (gVar.optDouble("lowerJawbone") * d16);
        xEffectConfig.f178394u = (int) (gVar.optDouble("cheekBone") * d16);
        xEffectConfig.H = (int) (gVar.optDouble("naturalFilter") * d16);
        return xEffectConfig;
    }
}
