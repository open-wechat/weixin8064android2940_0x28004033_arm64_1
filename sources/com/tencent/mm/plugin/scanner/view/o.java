package com.tencent.mm.plugin.scanner.view;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanFlashSwitchEvent;
import com.tencent.mm.plugin.scanner.ui.ScannerFlashSwitcher;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCardRectView f150598d;

    public o(ScanCardRectView scanCardRectView) {
        this.f150598d = scanCardRectView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/view/ScanCardRectView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ScanCardRectView scanCardRectView = this.f150598d;
        if (scanCardRectView.f150526u.f150135g) {
            ScanFlashSwitchEvent scanFlashSwitchEvent = new ScanFlashSwitchEvent();
            scanFlashSwitchEvent.f52076g.f214181a = 2;
            scanFlashSwitchEvent.e();
            scanCardRectView.f150526u.a();
        } else {
            ScanFlashSwitchEvent scanFlashSwitchEvent2 = new ScanFlashSwitchEvent();
            scanFlashSwitchEvent2.f52076g.f214181a = 1;
            scanFlashSwitchEvent2.e();
            ScannerFlashSwitcher scannerFlashSwitcher = scanCardRectView.f150526u;
            scannerFlashSwitcher.getClass();
            m2.j("MicroMsg.ScannerFlashSwitcher", "openFlashStatus", null);
            scannerFlashSwitcher.f150135g = true;
            scannerFlashSwitcher.f150132d.setImageResource(R.raw.scanner_flash_open_on);
            scannerFlashSwitcher.f150133e.setText(R.string.i9j);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/view/ScanCardRectView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
