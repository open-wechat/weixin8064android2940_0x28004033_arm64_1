package com.tencent.mm.rfx;

/* loaded from: classes12.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RfxPagView f181748d;

    public d(RfxPagView rfxPagView) {
        this.f181748d = rfxPagView;
    }

    @Override // java.lang.Runnable
    public void run() {
        RfxPagView rfxPagView = this.f181748d;
        boolean zIsOpaque = rfxPagView.isOpaque();
        rfxPagView.setOpaque(!zIsOpaque);
        rfxPagView.setOpaque(zIsOpaque);
    }
}
