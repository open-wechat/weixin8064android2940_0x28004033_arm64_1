package um0;

import android.content.SharedPreferences;
import com.tencent.gpudetector.JniGPUDetector;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes13.dex */
public final class j {
    public j(kotlin.jvm.internal.i iVar) {
    }

    public final String a() {
        String string = d().getString("gpu_detector_version", null);
        if (string == null || string.length() == 0) {
            g();
        }
        return string;
    }

    public final String b() {
        String string = d().getString("gpu_info_device_model", null);
        if (string == null || string.length() == 0) {
            g();
        }
        return string;
    }

    public final int c() {
        int i16 = d().getInt("gpu_info_rating", -1);
        if (i16 == -1) {
            g();
        }
        return i16;
    }

    public final r4 d() {
        r4 r4VarH = r4.H("mmkv_gpu_info");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return r4VarH;
    }

    public final String e() {
        try {
            String strB = b();
            if (strB != null) {
                return strB;
            }
            new n().a();
            return strB;
        } catch (Exception e16) {
            m2.o("MicroMsg.GpuDetectorUtil", "error happened " + e16, new Object[0]);
            return null;
        }
    }

    public final int f() {
        try {
            int iC = c();
            String strA = a();
            String version = JniGPUDetector.INSTANCE.getVersion();
            if (iC == -1 || strA == null || !kotlin.jvm.internal.o.b(version, version)) {
                new n().a();
            }
            return iC;
        } catch (Exception e16) {
            m2.o("MicroMsg.GpuDetectorUtil", "error happened " + e16, new Object[0]);
            return -1;
        }
    }

    public final void g() {
        r4 r4VarD = d();
        try {
            m2.j("MicroMsg.GpuDetectorUtil", "spToMMKV: ", null);
            SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences(a3.e(), 0);
            int i16 = sharedPreferences.getInt("gpu_info_rating", -1);
            if (i16 != -1) {
                r4VarD.putInt("gpu_info_rating", i16);
            }
            String string = sharedPreferences.getString("gpu_info_device_model", null);
            boolean z16 = true;
            if (!(string == null || string.length() == 0)) {
                r4VarD.putString("gpu_info_device_model", string);
            }
            String string2 = sharedPreferences.getString("gpu_detector_version", null);
            if (string2 != null && string2.length() != 0) {
                z16 = false;
            }
            if (z16) {
                return;
            }
            r4VarD.putString("gpu_detector_version", string2);
        } catch (Exception e16) {
            m2.n("MicroMsg.GpuDetectorUtil", e16, "", new Object[0]);
        }
    }
}
