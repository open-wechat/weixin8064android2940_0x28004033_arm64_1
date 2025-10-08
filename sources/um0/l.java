package um0;

import android.opengl.GLES20;
import com.tencent.gpudetector.JniGPUDetector;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f374268d;

    public l(n nVar) {
        this.f374268d = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = i.f374260a;
        h hVarL = g.l(gVar, null, null, 1, 1, null, 16, null);
        n nVar = this.f374268d;
        nVar.f374272b = hVarL;
        String strGlGetString = GLES20.glGetString(7939);
        kotlin.jvm.internal.o.f(strGlGetString, "glGetString(...)");
        nVar.getClass();
        j jVar = n.f374270d;
        jVar.d().putString("gl_extension_support_list", strGlGetString);
        nVar.getClass();
        try {
            JniGPUDetector.GpuDeviceModel gpuDeviceModel = new JniGPUDetector.GpuDeviceModel();
            JniGPUDetector jniGPUDetector = new JniGPUDetector();
            if (jniGPUDetector.GetGPUDeviceModel(gpuDeviceModel)) {
                int i16 = gVar.d("GL_OES_EGL_image_external_essl3") ? 1 : 0;
                int arch = gpuDeviceModel.getArch();
                int code = gpuDeviceModel.getCode();
                int numCores = gpuDeviceModel.getNumCores();
                String name = gpuDeviceModel.getName();
                String vendor = gpuDeviceModel.getVendor();
                String version = gpuDeviceModel.getVersion();
                int gpuPerfScoreInfo = jniGPUDetector.getGpuPerfScoreInfo();
                JniGPUDetector.Companion companion = JniGPUDetector.INSTANCE;
                nVar.b(arch, code, numCores, name, vendor, version, gpuPerfScoreInfo, companion.getArchNameDetail(gpuDeviceModel.getArch()), i16);
                jVar.d().putInt("gpu_info_rating", jniGPUDetector.getGpuPerfScoreInfo());
                jVar.d().putString("gpu_detector_version", companion.getVersion());
                nVar.c(gpuDeviceModel);
            }
        } catch (Exception e16) {
            m2.o("MicroMsg.GpuDetectorUtil", "Failed to detect GPU " + e16, new Object[0]);
        }
        q3 q3Var = nVar.f374273c;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        q3 q3Var2 = nVar.f374273c;
        if (q3Var2 != null) {
            q3Var2.post(new k(nVar));
        }
    }
}
