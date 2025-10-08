package wl0;

import android.hardware.Camera;
import android.util.Range;
import com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import vn.d1;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public vn.h f393318a;

    /* renamed from: b, reason: collision with root package name */
    public Camera.Parameters f393319b;

    /* renamed from: c, reason: collision with root package name */
    public int f393320c;

    /* renamed from: d, reason: collision with root package name */
    public int f393321d;

    /* renamed from: e, reason: collision with root package name */
    public int f393322e;

    /* renamed from: f, reason: collision with root package name */
    public int f393323f;

    /* renamed from: g, reason: collision with root package name */
    public Range f393324g;

    /* renamed from: h, reason: collision with root package name */
    public int f393325h;

    public final void a(int i16) {
        Camera.Parameters parameters = this.f393319b;
        if (parameters != null) {
            parameters.setExposureCompensation(i16);
        }
        try {
            vn.h hVar = this.f393318a;
            d1 d1Var = hVar != null ? hVar.f384825a : null;
            if (d1Var != null) {
                d1Var.f(this.f393319b);
            }
            CameraReportStruct cameraReportStructA = dm0.a.f214982a.a(this.f393325h);
            if (cameraReportStructA != null) {
                cameraReportStructA.Z = 1;
            }
        } catch (Exception unused) {
            m2.e("MicroMsg.Camera1ExpoHelper", "enLargeExpo is error " + i16, null);
            CameraReportStruct cameraReportStructA2 = dm0.a.f214982a.a(this.f393325h);
            if (cameraReportStructA2 != null) {
                cameraReportStructA2.Z = 2;
            }
        }
    }
}
