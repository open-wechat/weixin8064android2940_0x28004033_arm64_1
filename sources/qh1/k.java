package qh1;

import com.tencent.mm.plugin.backup.roambackup.ui.device.NewPcDeviceUI;

/* loaded from: classes7.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NewPcDeviceUI f336996d;

    public k(NewPcDeviceUI newPcDeviceUI) {
        this.f336996d = newPcDeviceUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NewPcDeviceUI newPcDeviceUI = this.f336996d;
        newPcDeviceUI.f87362t = false;
        newPcDeviceUI.K6();
    }
}
