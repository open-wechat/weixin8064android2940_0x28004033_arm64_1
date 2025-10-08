package com.tencent.mm.plugin.scanner.ui;

import android.view.View;
import android.widget.EditText;
import com.tencent.mm.autogen.events.ScanBankCardConfirmResultEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ps;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ConfirmScanBankCardResultUI f150205d;

    public f(ConfirmScanBankCardResultUI confirmScanBankCardResultUI) {
        this.f150205d = confirmScanBankCardResultUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/ConfirmScanBankCardResultUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ConfirmScanBankCardResultUI confirmScanBankCardResultUI = this.f150205d;
        EditText editText = confirmScanBankCardResultUI.f149944h;
        if (editText != null) {
            String string = editText.getEditableText().toString();
            if (x8.K0(string)) {
                ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ConfirmScanBankCardResultUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            confirmScanBankCardResultUI.finish();
            ScanBankCardConfirmResultEvent scanBankCardConfirmResultEvent = new ScanBankCardConfirmResultEvent();
            ps psVar = scanBankCardConfirmResultEvent.f52072g;
            psVar.f213872b = 1;
            psVar.f213871a = string;
            psVar.f213873c = confirmScanBankCardResultUI.f149941e;
            scanBankCardConfirmResultEvent.e();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ConfirmScanBankCardResultUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
