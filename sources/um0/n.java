package um0;

import android.os.HandlerThread;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.gpudetector.JniGPUDetector;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import eo.d0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final j f374270d = new j(null);

    /* renamed from: a, reason: collision with root package name */
    public HandlerThread f374271a;

    /* renamed from: b, reason: collision with root package name */
    public h f374272b;

    /* renamed from: c, reason: collision with root package name */
    public q3 f374273c;

    static {
        d0.o("GPUDetector");
    }

    public final void a() {
        try {
            j jVar = f374270d;
            if (jVar.c() != -1) {
                String string = jVar.d().getString("gl_extension_support_list", "");
                if (string == null) {
                    string = "";
                }
                if (!kotlin.jvm.internal.o.b(string, "") && jVar.b() != null && jVar.a() != null && kotlin.jvm.internal.o.b(JniGPUDetector.INSTANCE.getVersion(), jVar.a())) {
                    m2.j("MicroMsg.GpuDetectorUtil", "sp has value and not to do queryGpuInfo", null);
                    return;
                }
            }
            int i16 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a("GpuDetectorUtil", 5);
            this.f374271a = handlerThreadA;
            handlerThreadA.start();
            HandlerThread handlerThread = this.f374271a;
            q3 q3Var = new q3(handlerThread != null ? handlerThread.getLooper() : null);
            this.f374273c = q3Var;
            q3Var.post(new l(this));
        } catch (Exception e16) {
            m2.o("MicroMsg.GpuDetectorUtil", "error happened " + e16, new Object[0]);
        }
    }

    public final void b(int i16, int i17, int i18, String str, String str2, String str3, int i19, String str4, int i26) {
        m2.j("MicroMsg.GpuDetectorUtil", "report gpu info archName:" + i16 + ",code:" + i17 + ",coreSum:" + i18 + ",name:" + str + ",vendor:" + str2 + ",version:" + str3 + ",rating:" + i19 + ",archNameDetail:" + str4 + ",glOesExtensionSupported:" + i26, null);
        ql3.f.INSTANCE.q(20128, true, true, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, str2, str3, Integer.valueOf(i19), str4, Integer.valueOf(i26));
    }

    public final void c(JniGPUDetector.GpuDeviceModel gpuDeviceModel) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("arch", String.valueOf(gpuDeviceModel.getArch()));
        jSONObject.put("code", String.valueOf(gpuDeviceModel.getCode()));
        jSONObject.put("numCores", String.valueOf(gpuDeviceModel.getNumCores()));
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, gpuDeviceModel.getName());
        jSONObject.put("vendor", gpuDeviceModel.getVendor());
        jSONObject.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, gpuDeviceModel.getVersion());
        jSONObject.put("archDetail", JniGPUDetector.INSTANCE.getArchNameDetail(gpuDeviceModel.getArch()));
        f374270d.d().putString("gpu_info_device_model", jSONObject.toString());
    }
}
