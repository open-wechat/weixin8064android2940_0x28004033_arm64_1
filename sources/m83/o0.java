package m83;

import java.util.TimerTask;

/* loaded from: classes13.dex */
public final class o0 extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f303489d;

    public o0(v0 v0Var) {
        this.f303489d = v0Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        v0 v0Var = this.f303489d;
        k1 mScreenReportData = v0Var.getMScreenReportData();
        if (mScreenReportData == null) {
            return;
        }
        k1 mScreenReportData2 = v0Var.getMScreenReportData();
        int i16 = mScreenReportData2 != null ? mScreenReportData2.f303465f : 0;
        v0Var.getClass();
        mScreenReportData.f303465f = (i16 + 0) / 2;
    }
}
