package com.tencent.mm.wallet_core.ui;

import android.view.View;
import com.tencent.mm.autogen.events.DoOfflineShowCodeEventEvent;
import com.tencent.mm.ui.base.MMVerticalTextView;

/* loaded from: classes10.dex */
public class r extends z1 {

    /* renamed from: d */
    public final /* synthetic */ View f200861d;

    /* renamed from: e */
    public final /* synthetic */ MMVerticalTextView f200862e;

    /* renamed from: f */
    public final /* synthetic */ w f200863f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(w wVar, View view, MMVerticalTextView mMVerticalTextView) {
        super(false);
        this.f200863f = wVar;
        this.f200861d = view;
        this.f200862e = mMVerticalTextView;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f200863f.f200901n.setVisibility(8);
        DoOfflineShowCodeEventEvent doOfflineShowCodeEventEvent = new DoOfflineShowCodeEventEvent();
        doOfflineShowCodeEventEvent.f51439g.f212786a = 1;
        doOfflineShowCodeEventEvent.e();
        this.f200861d.setImportantForAccessibility(0);
        this.f200862e.sendAccessibilityEvent(8);
    }
}
