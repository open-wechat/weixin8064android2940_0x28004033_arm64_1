package um0;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import org.webrtc.EglBase;

/* loaded from: classes11.dex */
public abstract class i {

    /* renamed from: b */
    public static int f374261b = -1;

    /* renamed from: a */
    public static final g f374260a = new g(null);

    /* renamed from: c */
    public static final float[] f374262c = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: d */
    public static final float[] f374263d = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* renamed from: e */
    public static final float[] f374264e = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: f */
    public static final int[] f374265f = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344};

    /* renamed from: g */
    public static final int[] f374266g = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344};

    static {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            ConfigurationInfo deviceConfigurationInfo = activityManager != null ? activityManager.getDeviceConfigurationInfo() : null;
            if (deviceConfigurationInfo != null) {
                int i16 = (deviceConfigurationInfo.reqGlEsVersion & (-65536)) >> 16;
                r4 r4VarH = r4.H("mmkv_gl_key");
                int iN = r4VarH.n("support_egl_context_client_version", 3);
                m2.j("MicroMsg.GLEnvironmentUtil", "egl support version " + deviceConfigurationInfo.getGlEsVersion() + "   configurationInfo.reqGlEsVersion : " + deviceConfigurationInfo.reqGlEsVersion + "   major:" + i16 + "  curVersion:" + iN, null);
                int i17 = 2;
                if (iN >= 3 && i16 == 2) {
                    m2.j("MicroMsg.GLEnvironmentUtil", "markEglVersion2", null);
                    ql3.f.INSTANCE.t(985L, 11L, 1L);
                }
                if (!r4VarH.i("has_reported_egl_version", false)) {
                    m2.j("MicroMsg.GLEnvironmentUtil", "markEglVersion3", null);
                    ql3.f.INSTANCE.t(985L, 12L, 1L);
                    r4VarH.C("has_reported_egl_version", true);
                }
                if (i16 >= 3) {
                    i16 = 3;
                }
                if (i16 > 2) {
                    i17 = i16;
                }
                r4VarH.x("support_egl_context_client_version", i17);
            }
            if (deviceConfigurationInfo == null) {
                m2.e("MicroMsg.GLEnvironmentUtil", "configurationInfo == null", null);
            }
            if (qy1.d.g().l("clicfg_gles_version_enable", true, true, true)) {
                return;
            }
            r4.H("mmkv_gl_key").x("support_egl_context_client_version", 3);
        } catch (Exception e16) {
            m2.n("MicroMsg.GLEnvironmentUtil", e16, "", new Object[0]);
        }
    }
}
