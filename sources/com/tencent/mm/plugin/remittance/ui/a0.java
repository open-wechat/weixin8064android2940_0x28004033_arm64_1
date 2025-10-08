package com.tencent.mm.plugin.remittance.ui;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTrasnferCheckRealNameReportStruct;
import com.tencent.mm.ui.widget.MMNeat7extView;
import wq4.uy;

/* loaded from: classes10.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f148304a;

    /* renamed from: b, reason: collision with root package name */
    public z f148305b;

    /* renamed from: c, reason: collision with root package name */
    public uy f148306c;

    public a0(Context context) {
        this.f148304a = context;
    }

    public void a(int i16, String str, uy uyVar, z zVar, String str2, String str3) {
        this.f148305b = zVar;
        this.f148306c = uyVar;
        Context context = this.f148304a;
        View viewInflate = View.inflate(context, R.layout.ccc, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.ht7);
        EditText editText = (EditText) viewInflate.findViewById(R.id.g6u);
        ((MMNeat7extView) viewInflate.findViewById(R.id.cgi)).b(this.f148306c.f412078e);
        textView.setText(uyVar.f412079f);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.t(this.f148306c.f412077d);
        r1Var.d(viewInflate);
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.remittance.model.r1) zVar2.a((AppCompatActivity) context).a(com.tencent.mm.plugin.remittance.model.r1.class)).setValue("real_name_dialog_title_key", this.f148306c.f412077d);
        String string = !com.tencent.mm.sdk.platformtools.x8.K0(str2) ? str2 : context.getResources().getString(R.string.f46478x1);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            str3 = context.getResources().getString(R.string.f46319sg);
        }
        r1Var.n(string);
        r1Var.j(str3);
        a45.f fVarB = a45.f.b(editText);
        fVarB.f1005g = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_1;
        fVarB.f1004f = 1;
        fVarB.f1003e = 1;
        fVarB.f999a = false;
        fVarB.f1000b = false;
        fVarB.d(null);
        editText.setMaxLines(1);
        editText.addTextChangedListener(new q(this, r1Var, editText));
        com.tencent.mm.sdk.platformtools.x3.i(new r(this, editText), 200L);
        WCPayTrasnferCheckRealNameReportStruct wCPayTrasnferCheckRealNameReportStruct = new WCPayTrasnferCheckRealNameReportStruct();
        wCPayTrasnferCheckRealNameReportStruct.f59194f = i16;
        wCPayTrasnferCheckRealNameReportStruct.p(str);
        wCPayTrasnferCheckRealNameReportStruct.f59192d = 1L;
        wCPayTrasnferCheckRealNameReportStruct.k();
        r1Var.b(new s(this, i16, str, editText));
        r1Var.o();
        if (r1Var.f198589c == null || !com.tencent.mm.sdk.platformtools.x8.J0(editText.getText())) {
            return;
        }
        r1Var.f198589c.g(-1).setEnabled(false);
        r1Var.f198589c.y(-2141754475);
    }
}
