package com.tencent.mm.plugin.address.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class v1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletAddAddressUI f70262d;

    public v1(WalletAddAddressUI walletAddAddressUI) {
        this.f70262d = walletAddAddressUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CharSequence charSequenceA = com.tencent.mm.sdk.platformtools.b0.a();
        kotlin.jvm.internal.o.f(charSequenceA, "getText(...)");
        int length = charSequenceA.length();
        if (120 <= length) {
            length = 120;
        }
        CharSequence charSequenceSubSequence = charSequenceA.subSequence(0, length);
        WalletAddAddressUI walletAddAddressUI = this.f70262d;
        MMEditText mMEditText = walletAddAddressUI.f70107t;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("addrCaptureET");
            throw null;
        }
        mMEditText.setText(charSequenceSubSequence);
        TextView textView = walletAddAddressUI.f70109v;
        if (textView == null) {
            kotlin.jvm.internal.o.o("addrCaptureRecognizeTV");
            throw null;
        }
        textView.performClick();
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
