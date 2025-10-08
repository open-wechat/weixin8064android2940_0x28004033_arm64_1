package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;

/* loaded from: classes12.dex */
public class zb extends View.AccessibilityDelegate {

    /* renamed from: a */
    public final /* synthetic */ bc f61657a;

    public zb(bc bcVar) {
        this.f61657a = bcVar;
    }

    @Override // android.view.View.AccessibilityDelegate
    public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
        return this.f61657a.S;
    }
}
