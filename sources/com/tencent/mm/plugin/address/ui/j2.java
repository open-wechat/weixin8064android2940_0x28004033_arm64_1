package com.tencent.mm.plugin.address.ui;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class j2 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ WalletAddAddressUI f70193d;

    public j2(WalletAddAddressUI walletAddAddressUI) {
        this.f70193d = walletAddAddressUI;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$9", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        WalletAddAddressUI walletAddAddressUI = this.f70193d;
        MMEditText mMEditText = walletAddAddressUI.f70107t;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("addrCaptureET");
            throw null;
        }
        walletAddAddressUI.getClass();
        int scrollY = mMEditText.getScrollY();
        int height = mMEditText.getLayout().getHeight() - ((mMEditText.getHeight() - mMEditText.getCompoundPaddingTop()) - mMEditText.getCompoundPaddingBottom());
        if (height != 0 && (scrollY > 0 || scrollY < height - 1)) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            if (motionEvent.getAction() == 1) {
                view.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/address/ui/WalletAddAddressUI$onCreate$9", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
