package pf1;

import android.os.SystemClock;
import com.tencent.mm.autogen.mmdata.rpt.AudioDeviceInfoKvReportStruct;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f326866a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static long f326867b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f326868c = -1;

    public final void a(int i16) {
        int i17 = f326868c;
        if (i17 == -1) {
            f326868c = i16;
            boolean z16 = x8.f182599a;
            f326867b = SystemClock.elapsedRealtime();
            return;
        }
        AudioDeviceInfoKvReportStruct audioDeviceInfoKvReportStruct = new AudioDeviceInfoKvReportStruct();
        audioDeviceInfoKvReportStruct.f52644d = i17;
        long j16 = f326867b;
        boolean z17 = x8.f182599a;
        audioDeviceInfoKvReportStruct.f52645e = (SystemClock.elapsedRealtime() - j16) / 1000;
        audioDeviceInfoKvReportStruct.k();
        f326868c = i16;
        f326867b = SystemClock.elapsedRealtime();
    }
}
