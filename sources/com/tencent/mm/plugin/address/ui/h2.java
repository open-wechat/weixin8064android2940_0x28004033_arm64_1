package com.tencent.mm.plugin.address.ui;

import android.text.Editable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletAddAddressUI f70184d;

    public h2(WalletAddAddressUI walletAddAddressUI) {
        this.f70184d = walletAddAddressUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletAddAddressUI walletAddAddressUI = this.f70184d;
        TextView textView = walletAddAddressUI.f70110w;
        if (textView == null) {
            kotlin.jvm.internal.o.o("addrCapturePasteRecognizeTV");
            throw null;
        }
        textView.performClick();
        MMEditText mMEditText = walletAddAddressUI.f70107t;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("addrCaptureET");
            throw null;
        }
        Editable text = mMEditText.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        if (text.length() > 0) {
            LinearLayout linearLayout = walletAddAddressUI.f70106s;
            if (linearLayout == null) {
                kotlin.jvm.internal.o.o("addrCaptureContainer");
                throw null;
            }
            linearLayout.setVisibility(0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
