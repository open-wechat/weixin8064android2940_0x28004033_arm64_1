package jk;

import android.os.SystemClock;
import com.tencent.mm.autogen.mmdata.rpt.AudioRouteReportStruct;
import jt.r0;

/* loaded from: classes13.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public r0 f280463a;

    /* renamed from: b, reason: collision with root package name */
    public long f280464b;

    public final void a(int i16, int i17, int i18) {
        AudioRouteReportStruct audioRouteReportStruct = new AudioRouteReportStruct();
        audioRouteReportStruct.f52647e = i16;
        audioRouteReportStruct.f52652j = i17;
        if (i17 == 0 && i18 != -1) {
            r0 r0Var = this.f280463a;
            audioRouteReportStruct.f52653k = audioRouteReportStruct.b("CurrentDevice", String.valueOf(r0Var != null ? Integer.valueOf(r0Var.f284104a) : null), true);
            StringBuilder sb6 = new StringBuilder();
            r0 r0Var2 = this.f280463a;
            sb6.append(r0Var2 != null ? Integer.valueOf(r0Var2.f284104a) : null);
            sb6.append('-');
            sb6.append(i18);
            audioRouteReportStruct.f52649g = audioRouteReportStruct.b("RouteTo", sb6.toString(), true);
        }
        audioRouteReportStruct.f52646d = 4;
        audioRouteReportStruct.o();
        audioRouteReportStruct.k();
    }

    public final void b(int i16, r0 targetDevice, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(targetDevice, "targetDevice");
        AudioRouteReportStruct audioRouteReportStruct = new AudioRouteReportStruct();
        audioRouteReportStruct.f52647e = i16;
        r0 r0Var = this.f280463a;
        audioRouteReportStruct.f52653k = audioRouteReportStruct.b("CurrentDevice", String.valueOf(r0Var != null ? Integer.valueOf(r0Var.f284104a) : null), true);
        StringBuilder sb6 = new StringBuilder();
        r0 r0Var2 = this.f280463a;
        sb6.append(r0Var2 != null ? Integer.valueOf(r0Var2.f284104a) : null);
        sb6.append('-');
        sb6.append(targetDevice.f284104a);
        audioRouteReportStruct.f52649g = audioRouteReportStruct.b("RouteTo", sb6.toString(), true);
        long j16 = this.f280464b;
        audioRouteReportStruct.f52651i = j16 != 0 ? SystemClock.elapsedRealtime() - j16 : 0L;
        audioRouteReportStruct.f52646d = 1;
        audioRouteReportStruct.f52648f = i17;
        audioRouteReportStruct.f52650h = z16 ? 1 : 0;
        audioRouteReportStruct.o();
        audioRouteReportStruct.k();
        this.f280463a = targetDevice;
        this.f280464b = SystemClock.elapsedRealtime();
    }
}
