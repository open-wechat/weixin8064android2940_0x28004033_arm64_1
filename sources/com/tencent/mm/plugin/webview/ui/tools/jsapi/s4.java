package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public class s4 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f175277a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f175278b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f175279c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f175280d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175281e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f175282f;

    public s4(y0 y0Var, String str, String str2, String str3, int i16, gj4.y2 y2Var) {
        this.f175282f = y0Var;
        this.f175277a = str;
        this.f175278b = str2;
        this.f175279c = str3;
        this.f175280d = i16;
        this.f175281e = y2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        gj4.y2 y2Var = this.f175281e;
        y0 y0Var = this.f175282f;
        if (!z16) {
            y0Var.j5(y2Var, "doResendRemittanceMsg:fail", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(oa.b.TRANSACTION_ID, this.f175277a);
        intent.putExtra("transfer_id", this.f175278b);
        intent.putExtra("receiver_name", this.f175279c);
        intent.putExtra("resend_msg_from_flag", 4);
        intent.putExtra("is_open_im", this.f175280d);
        oq4.l.j(y0Var.f175432d, "remittance", ".ui.RemittanceResendMsgUI", intent, null);
        y0Var.j5(y2Var, "doResendRemittanceMsg:ok", null);
    }
}
