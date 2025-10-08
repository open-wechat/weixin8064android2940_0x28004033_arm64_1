package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.tencent.mm.autogen.events.ScanCardResultEvent;
import dl.rs;

/* loaded from: classes10.dex */
public class c1 implements com.tencent.mm.plugin.scanner.view.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScanCardUI f150185a;

    public c1(ScanCardUI scanCardUI) {
        this.f150185a = scanCardUI;
    }

    @Override // com.tencent.mm.plugin.scanner.view.q
    public void a(long j16, Bundle bundle) {
        if (bundle.containsKey("param_card_bitmap")) {
            Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(bundle.getByteArray("param_card_bitmap"));
            ScanCardUI scanCardUI = this.f150185a;
            if (scanCardUI.f149985e == 11) {
                ScanCardResultEvent scanCardResultEvent = new ScanCardResultEvent();
                rs rsVar = scanCardResultEvent.f52074g;
                rsVar.f214014a = "identity_pay_auth";
                rsVar.f214015b = 1;
                rsVar.f214016c = bitmapC;
                scanCardResultEvent.e();
                scanCardUI.finish();
            }
        }
    }
}
