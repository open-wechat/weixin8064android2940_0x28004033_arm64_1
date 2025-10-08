package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import android.widget.LinearLayout;

/* loaded from: classes6.dex */
public class k2 implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SDKOAuthUI f175534d;

    public k2(SDKOAuthUI sDKOAuthUI) {
        this.f175534d = sDKOAuthUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SDKOAuthUI sDKOAuthUI = this.f175534d;
        View viewFindViewById = sDKOAuthUI.f173672q.findViewById(((Integer) obj).intValue());
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams.bottomMargin = sDKOAuthUI.getResources().getDimensionPixelSize(((Integer) obj2).intValue());
        viewFindViewById.setLayoutParams(layoutParams);
        return null;
    }
}
