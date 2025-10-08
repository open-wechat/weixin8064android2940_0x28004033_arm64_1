package com.tencent.mm.plugin.offline.ui;

import android.view.View;

/* loaded from: classes4.dex */
public class s extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f143912d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(OfflineAlertView offlineAlertView, View.OnClickListener onClickListener) {
        super(false);
        this.f143912d = onClickListener;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        View.OnClickListener onClickListener = this.f143912d;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
