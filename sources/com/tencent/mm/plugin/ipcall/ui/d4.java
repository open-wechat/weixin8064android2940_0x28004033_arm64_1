package com.tencent.mm.plugin.ipcall.ui;

import android.widget.EditText;
import com.tencent.mm.R;
import nt0.n8;

/* loaded from: classes10.dex */
public class d4 implements com.tencent.mm.ui.widget.dialog.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditText f134306a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f134307b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f134308c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallShareCouponCardUI f134309d;

    public d4(IPCallShareCouponCardUI iPCallShareCouponCardUI, EditText editText, String str, int i16) {
        this.f134309d = iPCallShareCouponCardUI;
        this.f134306a = editText;
        this.f134307b = str;
        this.f134308c = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.h
    public void a(boolean z16) {
        if (z16) {
            EditText editText = this.f134306a;
            dv0.q0 q0Var = new dv0.q0(this.f134308c, editText == null ? this.f134307b : editText.getText().toString());
            IPCallShareCouponCardUI iPCallShareCouponCardUI = this.f134309d;
            iPCallShareCouponCardUI.f134206p = tw4.e1.P(iPCallShareCouponCardUI, iPCallShareCouponCardUI.getString(R.string.f46545yv), this.f134309d.getString(R.string.f46524yb), true, true, new c4(this, q0Var));
            n8.e().g(q0Var);
        }
    }
}
