package com.tencent.mm.ui.chatting;

/* loaded from: classes3.dex */
public class ob implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SendDataToDeviceProgressBar f189816d;

    public ob(SendDataToDeviceProgressBar sendDataToDeviceProgressBar) {
        this.f189816d = sendDataToDeviceProgressBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f189816d.invalidate();
    }
}
