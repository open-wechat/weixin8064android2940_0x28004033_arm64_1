package com.tencent.mm.plugin.remittance.ui;

import android.widget.EditText;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTrasnferCheckRealNameReportStruct;

/* loaded from: classes10.dex */
public class s implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ int f148626a;

    /* renamed from: b */
    public final /* synthetic */ String f148627b;

    /* renamed from: c */
    public final /* synthetic */ EditText f148628c;

    /* renamed from: d */
    public final /* synthetic */ a0 f148629d;

    public s(a0 a0Var, int i16, String str, EditText editText) {
        this.f148629d = a0Var;
        this.f148626a = i16;
        this.f148627b = str;
        this.f148628c = editText;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        a0 a0Var = this.f148629d;
        EditText editText = this.f148628c;
        String str2 = this.f148627b;
        int i16 = this.f148626a;
        if (z16) {
            WCPayTrasnferCheckRealNameReportStruct wCPayTrasnferCheckRealNameReportStruct = new WCPayTrasnferCheckRealNameReportStruct();
            wCPayTrasnferCheckRealNameReportStruct.f59194f = i16;
            wCPayTrasnferCheckRealNameReportStruct.p(str2);
            wCPayTrasnferCheckRealNameReportStruct.f59192d = 3L;
            wCPayTrasnferCheckRealNameReportStruct.k();
            a0Var.f148305b.onINputName(editText.getText().toString());
            return;
        }
        WCPayTrasnferCheckRealNameReportStruct wCPayTrasnferCheckRealNameReportStruct2 = new WCPayTrasnferCheckRealNameReportStruct();
        wCPayTrasnferCheckRealNameReportStruct2.f59194f = i16;
        wCPayTrasnferCheckRealNameReportStruct2.p(str2);
        wCPayTrasnferCheckRealNameReportStruct2.f59192d = 2L;
        wCPayTrasnferCheckRealNameReportStruct2.k();
        editText.clearFocus();
        a0Var.f148305b.onCancel();
    }
}
