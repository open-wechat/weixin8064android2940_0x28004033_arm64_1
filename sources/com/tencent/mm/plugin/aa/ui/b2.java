package com.tencent.mm.plugin.aa.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class b2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ BaseAAPresenterActivity f68385d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(BaseAAPresenterActivity baseAAPresenterActivity) {
        super(false);
        this.f68385d = baseAAPresenterActivity;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f68385d.hideTenpayKB();
    }
}
