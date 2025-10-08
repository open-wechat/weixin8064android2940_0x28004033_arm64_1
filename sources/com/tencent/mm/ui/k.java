package com.tencent.mm.ui;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* loaded from: classes12.dex */
public class k extends g4.c {

    /* renamed from: e */
    public final /* synthetic */ AddressView f195845e;

    public k(AddressView addressView) {
        this.f195845e = addressView;
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, h4.l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        AddressView addressView = this.f195845e;
        CharSequence contentDescription = addressView.getContentDescription();
        if (com.tencent.mm.sdk.platformtools.x8.K0((String) contentDescription)) {
            contentDescription = addressView.nickName;
        }
        lVar.v(contentDescription);
    }

    @Override // g4.c
    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        AddressView addressView = this.f195845e;
        CharSequence contentDescription = addressView.getContentDescription();
        if (com.tencent.mm.sdk.platformtools.x8.K0((String) contentDescription)) {
            contentDescription = addressView.nickName;
        }
        accessibilityEvent.getText().add(contentDescription);
    }
}
