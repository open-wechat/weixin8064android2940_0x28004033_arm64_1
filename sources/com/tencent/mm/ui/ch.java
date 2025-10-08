package com.tencent.mm.ui;

/* loaded from: classes7.dex */
public class ch implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ServiceNotifySettingsUI f186466a;

    public ch(ServiceNotifySettingsUI serviceNotifySettingsUI) {
        this.f186466a = serviceNotifySettingsUI;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        int i16 = ServiceNotifySettingsUI.f185466p;
        this.f186466a.getClass();
        nt0.n8.b().q().x(com.tencent.mm.storage.y2.USERINFO_SUBSCRIBEMSG_VOICE_BROADCAST_BOOLEAN, Boolean.valueOf(z16));
    }
}
