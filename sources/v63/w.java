package v63;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.Camera;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i9;
import com.tencent.mm.storage.y2;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import rg0.j1;
import tw4.u7;
import vn.g1;
import vn.v1;

/* loaded from: classes13.dex */
public abstract class w {

    /* renamed from: a */
    public static boolean f379436a = true;

    /* renamed from: b */
    public static boolean f379437b;

    /* renamed from: c */
    public static boolean f379438c;

    /* renamed from: d */
    public static f0 f379439d;

    /* renamed from: e */
    public static int f379440e;

    /* renamed from: f */
    public static double f379441f;

    public static void a(Camera.Parameters parameters, boolean z16, VideoTransPara videoTransPara) {
        int iO;
        int iO2;
        int iO3;
        boolean z17;
        boolean z18 = false;
        if (f379437b) {
            Context context = a3.f181960a;
            Resources resources = a3.f181964e;
            Object[] objArr = new Object[1];
            f0 f0Var = f379439d;
            objArr[0] = f0Var == null ? "" : Integer.valueOf(f0Var.f379371c);
            u7.makeText(context, resources.getString(R.string.fz2, objArr), 1).show();
            return;
        }
        g1 g1Var = v1.f384941i;
        m2.j("MicroMsg.MMSightRecorderConfig", "autoConfig, recorderOption: %s, isUseRecorderOption: %s", Integer.valueOf(g1Var.f384806h), Boolean.valueOf(f379438c));
        if (f379438c) {
            return;
        }
        Point pointJ = s63.d.j();
        if (CaptureMMProxy.getInstance() == null || a3.q()) {
            int iO4 = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("SightMediaCodecMinApiLevel"), 19);
            iO = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("Sight1080pRecordMinApiLevel"), 19);
            iO2 = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("Sight720pRecordMinApiLevel"), 19);
            iO3 = iO4;
        } else {
            iO3 = x8.O(CaptureMMProxy.getInstance().getDynamicConfig("SightMediaCodecMinApiLevel"), 19);
            iO = x8.O(CaptureMMProxy.getInstance().getDynamicConfig("Sight1080pRecordMinApiLevel"), 19);
            iO2 = x8.O(CaptureMMProxy.getInstance().getDynamicConfig("Sight720pRecordMinApiLevel"), 19);
        }
        m2.j("MicroMsg.MMSightRecorderConfig", "apiLevel: %s record1080pApiLevel: %s, record720pApiLevel: %s", Integer.valueOf(iO3), Integer.valueOf(iO), Integer.valueOf(iO2));
        int i16 = g1Var.f384805g;
        if (i16 == -1 || (i16 & 1) != 0) {
            if (i16 == -1 || (i16 & 1) == 0) {
                if (eo.h.c(iO) && f379440e >= 512 && f379441f >= 1725.0d && Math.min(pointJ.x, pointJ.y) >= 1080) {
                    f0 f0Var2 = f379439d;
                    f0Var2.getClass();
                    s sVarE = t.e(parameters, s63.d.j(), f0Var2.f379370b.f66753d * 2, 0, z16);
                    if ((sVarE == null || sVarE.f379426a == null) ? false : true) {
                        f0 f0Var3 = f379439d;
                        f0Var3.b();
                        f0Var3.f379374f = true;
                    }
                }
                z17 = false;
            } else {
                f0 f0Var4 = f379439d;
                f0Var4.b();
                f0Var4.f379374f = true;
            }
            z17 = true;
        } else {
            z17 = false;
        }
        int i17 = g1Var.f384800b;
        if (i17 != -1) {
            f379439d.f379373e = i17 == 1;
        } else {
            f379439d.f379373e = false;
        }
        int i18 = g1Var.f384805g;
        if (i18 == -1 || (i18 & 2) != 0) {
            if (i18 != -1 && (i18 & 2) != 0) {
                f0 f0Var5 = f379439d;
                f0Var5.f379375g = TAVExporter.VIDEO_EXPORT_WIDTH;
                f0Var5.f379374f = false;
                f0Var5.c();
            } else if (!z17 && eo.h.c(iO2) && f379440e >= 512 && f379441f >= 1725.0d && Math.min(pointJ.x, pointJ.y) >= 720) {
                f379439d.getClass();
                s sVarE2 = t.e(parameters, s63.d.j(), TAVExporter.VIDEO_EXPORT_WIDTH, 0, z16);
                if (sVarE2 != null && sVarE2.f379426a != null) {
                    z18 = true;
                }
                if (z18) {
                    f0 f0Var6 = f379439d;
                    f0Var6.f379375g = TAVExporter.VIDEO_EXPORT_WIDTH;
                    f0Var6.f379374f = true;
                }
            }
        }
        f0 f0Var7 = f379439d;
        f0Var7.f379371c = -1;
        m2.j("MicroMsg.MMSightRecorderConfig", "autoConfig parameter byserver %s", f0Var7.toString());
    }

    public static boolean b(Point point) {
        if (f379437b) {
            Context context = a3.f181960a;
            Resources resources = a3.f181964e;
            Object[] objArr = new Object[1];
            f0 f0Var = f379439d;
            objArr[0] = f0Var == null ? "" : Integer.valueOf(f0Var.f379371c);
            u7.makeText(context, resources.getString(R.string.fz2, objArr), 1).show();
            return false;
        }
        g1 g1Var = v1.f384941i;
        m2.j("MicroMsg.MMSightRecorderConfig", "checkMediaCodecHappy, deviceInfo recorderType: %s, recorderOption: %s, isUseRecorderOption: %s", Integer.valueOf(g1Var.f384799a), Integer.valueOf(g1Var.f384806h), Boolean.valueOf(f379438c));
        if (f379438c) {
            return false;
        }
        if (g1Var.f384799a != -1) {
            return true;
        }
        f0 f0Var2 = f379439d;
        if (f0Var2 != null && 1 == f0Var2.f379369a) {
            return true;
        }
        if (point == null) {
            return false;
        }
        int i16 = point.x;
        boolean z16 = s63.d.f352260a;
        if (i16 % 16 == 0) {
            if (point.y % 16 == 0) {
                return true;
            }
        }
        if (f379439d != null) {
            m2.j("MicroMsg.MMSightRecorderConfig", "checkMediaCodecHappy not happy %s", point.toString());
            f379439d.f379369a = 1;
        }
        return false;
    }

    public static void c(s sVar) {
        if (sVar.f379426a == null) {
            m2.j("MicroMsg.MMSightRecorderConfig", "checkMore start %s", sVar.toString());
            sVar.f379426a = sVar.f379429d;
            Point point = sVar.f379430e;
            sVar.f379427b = point;
            sVar.f379428c = sVar.f379431f;
            int iMin = Math.min(point.y, point.x);
            f0 f0Var = f379439d;
            if (iMin >= f0Var.f379370b.f66753d + 16) {
                f0Var.c();
                f0 f0Var2 = f379439d;
                f0Var2.f379374f = false;
                f0Var2.f379373e = false;
                m2.j("MicroMsg.MMSightRecorderConfig", "checkMore out %s", sVar.toString());
            }
        }
    }

    public static void d() {
        m2.j("MicroMsg.MMSightRecorderConfig", "initSimple", null);
        f0 f0Var = new f0();
        f379439d = f0Var;
        f0Var.f379373e = false;
        f0Var.f379374f = false;
        if (eo.h.c(19)) {
            f379439d.f379369a = 2;
        } else {
            f379439d.f379369a = 1;
        }
    }

    public static void e(VideoTransPara videoTransPara, v vVar) {
        int iR;
        int iR2;
        int i16;
        f379437b = false;
        f379438c = false;
        f379440e = ((ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getLargeMemoryClass();
        f379441f = s63.d.o(a3.f181960a);
        String strE0 = i9.e0();
        boolean z16 = vVar == v.MMSightCameraNotLoginConfig && !j1.b().n();
        int iO = z16 ? 19 : (CaptureMMProxy.getInstance() == null || a3.q()) ? x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("SightMediaCodecMinApiLevel"), 19) : x8.O(CaptureMMProxy.getInstance().getDynamicConfig("SightMediaCodecMinApiLevel"), 19);
        m2.j("MicroMsg.MMSightRecorderConfig", "MXM_DynaCfg_AV_Item_Key_SightMediaCodecMinApiLevel: %s", Integer.valueOf(iO));
        if (!z16) {
            if (CaptureMMProxy.getInstance() == null || a3.q()) {
                j1.i();
                v1.a(j1.u().j().q0(77825));
            } else {
                v1.a(CaptureMMProxy.getInstance().getDeviceInfoConfig());
            }
        }
        Integer numValueOf = Integer.valueOf(f379440e);
        Double dValueOf = Double.valueOf(f379441f);
        g1 g1Var = v1.f384941i;
        m2.j("MicroMsg.MMSightRecorderConfig", "init large memory class: %sMB, totalMemory: %sGB  fingerprint: %s mmSightRecorderInfo: %s", numValueOf, dValueOf, strE0, g1Var);
        if (z16) {
            iR2 = 1;
            iR = -1;
        } else if (CaptureMMProxy.getInstance() == null || a3.q()) {
            j1.i();
            iR = j1.u().d().r(y2.USERINFO_LOCAL_SIGHT_SETTING_PRESET_INT_SYNC, -1);
            j1.i();
            iR2 = j1.u().d().r(y2.USERINFO_LOCAL_SIGHT_FOCUS_INT_SYNC, 1);
            j1.i();
            j1.u().d().r(y2.USERINFO_LOCAL_SIGHT_CAPTURE_TYPE_INT_SYNC, 1);
            j1.i();
            j1.u().d().r(y2.USERINFO_LOCAL_SIGHT_CAMERA_API_INT_SYNC, 2);
        } else {
            iR = CaptureMMProxy.getInstance().getInt(y2.USERINFO_LOCAL_SIGHT_SETTING_PRESET_INT_SYNC, -1);
            iR2 = CaptureMMProxy.getInstance().getInt(y2.USERINFO_LOCAL_SIGHT_FOCUS_INT_SYNC, 1);
            CaptureMMProxy.getInstance().getInt(y2.USERINFO_LOCAL_SIGHT_CAPTURE_TYPE_INT_SYNC, 1);
            CaptureMMProxy.getInstance().getInt(y2.USERINFO_LOCAL_SIGHT_CAMERA_API_INT_SYNC, 2);
        }
        f0 f0VarA = f0.a(iR, videoTransPara);
        f379439d = f0VarA;
        if (f0VarA != null) {
            f0VarA.f379376h = iR2 == 1;
            f379437b = true;
            Context context = a3.f181960a;
            Resources resources = a3.f181964e;
            Object[] objArr = new Object[1];
            f0 f0Var = f379439d;
            objArr[0] = f0Var == null ? "" : Integer.valueOf(f0Var.f379371c);
            u7.makeText(context, resources.getString(R.string.fz2, objArr), 1).show();
            return;
        }
        if (vVar.ordinal() != 1) {
            i16 = g1Var.f384806h;
        } else {
            int i17 = v1.f384942j.f384806h;
            i16 = 12;
        }
        m2.j("MicroMsg.MMSightRecorderConfig", "recorderOption: %s", Integer.valueOf(i16));
        if (i16 != -1) {
            f379439d = f0.a(i16, videoTransPara);
        }
        f0 f0Var2 = f379439d;
        if (f0Var2 != null) {
            if (iR2 == 1) {
                f0Var2.f379376h = true;
            } else {
                f0Var2.f379376h = false;
            }
            f379438c = true;
            return;
        }
        f0 f0VarA2 = f0.a(1, videoTransPara);
        f379439d = f0VarA2;
        if (iR2 == 1) {
            f0VarA2.f379376h = true;
        } else {
            f0VarA2.f379376h = false;
        }
        f0VarA2.getClass();
        f379439d.getClass();
        int i18 = g1Var.f384799a;
        if (i18 != -1) {
            f379439d.f379369a = i18;
        } else {
            if (eo.h.c(iO)) {
                f379439d.f379369a = 2;
            } else {
                f379439d.f379369a = 1;
            }
            if (((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_face_flash_record_use_soft, false)) {
                f379439d.f379369a = 1;
            }
        }
        int i19 = g1Var.f384802d;
        if (i19 != -1) {
            f379436a = i19 == 1;
        }
        int i26 = g1Var.f384800b;
        if (i26 != -1) {
            f379439d.f379373e = i26 == 1;
        } else {
            f379439d.f379373e = false;
        }
    }
}
