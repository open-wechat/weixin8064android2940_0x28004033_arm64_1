package dm0;

import android.util.SparseArray;
import com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f214982a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final SparseArray f214983b = new SparseArray();

    public final CameraReportStruct a(int i16) {
        return (CameraReportStruct) f214983b.get(i16);
    }

    public final void b(int i16, boolean z16) {
        CameraReportStruct cameraReportStructA = a(i16);
        if (cameraReportStructA == null) {
            return;
        }
        cameraReportStructA.f52841g = z16 ? 1 : 0;
    }

    public final void c(int i16, int i17) {
        m2.j("MicroMsg.CameraKitReport", "markFallbackToReadPixel sessionId:" + i16 + ", status: " + i17, null);
        CameraReportStruct cameraReportStructA = a(i16);
        if (cameraReportStructA != null) {
            cameraReportStructA.R = i17;
        }
    }
}
