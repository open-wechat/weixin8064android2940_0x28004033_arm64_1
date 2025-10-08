package com.tencent.mm.plugin.wallet_core.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class q2 implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f170547a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r2 f170548b;

    public q2(r2 r2Var, com.tencent.mm.ui.widget.picker.b0 b0Var) {
        this.f170548b = r2Var;
        this.f170547a = b0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f170547a;
        if (z16) {
            r2 r2Var = this.f170548b;
            String str = (String) obj;
            r2Var.f170562d.F.setText(str);
            if (str.equalsIgnoreCase(r2Var.f170562d.getString(R.string.j1n))) {
                r2Var.f170562d.f169871f2 = 0;
            } else {
                r2Var.f170562d.f169871f2 = 1;
            }
            b0Var.i(r2Var.f170562d.f169871f2);
        }
        b0Var.d();
    }
}
