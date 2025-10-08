package com.tencent.mm.plugin.address.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletAddAddressUI f70259d;

    public u1(WalletAddAddressUI walletAddAddressUI) {
        this.f70259d = walletAddAddressUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletAddAddressUI lifecycleOwner = this.f70259d;
        MMEditText mMEditText = lifecycleOwner.f70107t;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("addrCaptureET");
            throw null;
        }
        String string = mMEditText.getText().toString();
        AppCompatActivity context = lifecycleOwner.getContext();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = lifecycleOwner.getString(R.string.f5s);
        b4Var.f198357g = 2;
        b4Var.f198355e = true;
        t1 t1Var = new t1(b4Var.c(), lifecycleOwner);
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        if (string == null || wk5.n0.K(string)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AnalyseRcptInfoCgi", "doCgi addr is empty", null);
            t1Var.invoke(null);
        } else {
            us4.i.d(new LifecycleScope("AnalyseRcptInfoCgi", lifecycleOwner, 0, 4, null), null, new o01.c(string, t1Var, null), 1, null);
        }
        lifecycleOwner.hideVKB();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("recognize_address_edit", "view_clk", lifecycleOwner.f70100m, 33328);
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
