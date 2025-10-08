package aq3;

import com.tencent.mm.autogen.mmdata.rpt.ShakeActionReportStruct;

/* loaded from: classes9.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeActionReportStruct f8728d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8729e;

    public a(ShakeActionReportStruct shakeActionReportStruct, int i16) {
        this.f8728d = shakeActionReportStruct;
        this.f8729e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ShakeActionReportStruct shakeActionReportStruct = this.f8728d;
        if (shakeActionReportStruct == null) {
            shakeActionReportStruct = new ShakeActionReportStruct();
        }
        shakeActionReportStruct.f57406d = this.f8729e;
        shakeActionReportStruct.f57417o = shakeActionReportStruct.b("SessionID", b.f8730a, true);
        shakeActionReportStruct.f57407e = System.currentTimeMillis();
        shakeActionReportStruct.f57415m = b.f8732c;
        shakeActionReportStruct.f57414l = b.f8731b;
        shakeActionReportStruct.k();
    }
}
