package com.tencent.mm.plugin.address.ui;

import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletAddAddressUI f70250d;

    public s1(WalletAddAddressUI walletAddAddressUI) {
        this.f70250d = walletAddAddressUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MMEditText mMEditText = this.f70250d.f70107t;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("addrCaptureET");
            throw null;
        }
        mMEditText.setText("");
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
