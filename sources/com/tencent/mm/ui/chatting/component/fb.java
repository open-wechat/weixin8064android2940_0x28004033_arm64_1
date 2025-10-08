package com.tencent.mm.ui.chatting.component;

import androidx.core.widget.NestedScrollView;

/* loaded from: classes7.dex */
public class fb implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb f187377d;

    public fb(pb pbVar) {
        this.f187377d = pbVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        NestedScrollView nestedScrollView = this.f187377d.f187928g;
        if (nestedScrollView != null) {
            nestedScrollView.f(33);
        }
    }
}
