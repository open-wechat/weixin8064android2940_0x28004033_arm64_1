package sl0;

import android.util.SparseArray;
import com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct;
import com.tencent.mm.media.camera.CameraSupportInfo;

/* loaded from: classes13.dex */
public abstract class g0 extends m {

    /* renamed from: r */
    public static int f357105r;

    public g0() {
        dm0.a aVar = dm0.a.f214982a;
        int i16 = this.f357096d;
        int i17 = f357105r;
        f357105r = i17 + 1;
        SparseArray sparseArray = dm0.a.f214983b;
        if (sparseArray.get(i16) == null) {
            sparseArray.put(i16, new CameraReportStruct());
        }
        Object obj = sparseArray.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        CameraReportStruct cameraReportStruct = (CameraReportStruct) obj;
        cameraReportStruct.f52847m = System.currentTimeMillis();
        tl0.a aVar2 = tl0.a.f365394a;
        cameraReportStruct.f52839e = aVar2.d(true) ? 2 : 1;
        cameraReportStruct.f52840f = aVar2.a();
        cameraReportStruct.f52856v = aVar2.c() ? 1 : 0;
        CameraSupportInfo cameraSupportInfo = ql0.a.f337917c;
        cameraReportStruct.F = cameraReportStruct.b("FrontCameraId", cameraSupportInfo.f64848d, true);
        cameraReportStruct.G = cameraReportStruct.b("FrontCameraSupportLevel", cameraSupportInfo.f64851g, true);
        CameraSupportInfo cameraSupportInfo2 = ql0.a.f337918d;
        cameraReportStruct.H = cameraReportStruct.b("BackCameraId", cameraSupportInfo2.f64848d, true);
        cameraReportStruct.I = cameraReportStruct.b("BackCameraSupportLevel", cameraSupportInfo2.f64851g, true);
        cameraReportStruct.f52836J = i17;
    }
}
