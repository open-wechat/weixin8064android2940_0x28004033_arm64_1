package com.tencent.mm.plugin.address.ui;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class r1 implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: a */
    public final /* synthetic */ WalletAddAddressUI f70247a;

    public r1(WalletAddAddressUI walletAddAddressUI) {
        this.f70247a = walletAddAddressUI;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        WalletAddAddressUI walletAddAddressUI = this.f70247a;
        MMEditText mMEditText = walletAddAddressUI.f70107t;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("addrCaptureET");
            throw null;
        }
        boolean zCanScrollVertically = mMEditText.canScrollVertically(-1);
        MMEditText mMEditText2 = walletAddAddressUI.f70107t;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("addrCaptureET");
            throw null;
        }
        boolean zCanScrollVertically2 = mMEditText2.canScrollVertically(1);
        View view = walletAddAddressUI.f70111x;
        if (view == null) {
            kotlin.jvm.internal.o.o("addrCaptureETTopMask");
            throw null;
        }
        int i16 = zCanScrollVertically ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$10", "onScrollChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$10", "onScrollChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = walletAddAddressUI.f70112y;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("addrCaptureETBottomMask");
            throw null;
        }
        int i17 = zCanScrollVertically2 ? 0 : 4;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$10", "onScrollChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$10", "onScrollChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
