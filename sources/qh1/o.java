package qh1;

import com.tencent.mm.plugin.backup.roambackup.ui.device.UsbAccessoryReceiveUI;

/* loaded from: classes7.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ UsbAccessoryReceiveUI f337001d;

    public o(UsbAccessoryReceiveUI usbAccessoryReceiveUI) {
        this.f337001d = usbAccessoryReceiveUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UsbAccessoryReceiveUI usbAccessoryReceiveUI = this.f337001d;
        usbAccessoryReceiveUI.finish();
        usbAccessoryReceiveUI.overridePendingTransition(0, 0);
    }
}
