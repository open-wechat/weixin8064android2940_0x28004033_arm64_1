package com.tencent.kinda.framework.widget.base;

import android.view.View;
import com.tencent.mm.wallet_core.ui.m;

/* loaded from: classes10.dex */
public interface IExtendUI {
    void hideTenpayKB();

    void scrollTo(View view, int i16, int i17);

    void scrollToFormEditPosAfterShowTenPay(View view, View view2, int i16);

    void setEditFocusListener(View view, int i16, boolean z16);

    void setEditFocusListener(View view, int i16, boolean z16, boolean z17);

    void setTenpayKBStateListener(m mVar);

    void showTenpayKB();

    void showVKB();
}
