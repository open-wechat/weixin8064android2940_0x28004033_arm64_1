package com.tencent.mm.plugin.wallet_core.utils;

import android.content.Context;
import android.view.View;
import com.tencent.mm.wallet_core.ui.z1;
import wq4.ko;

/* loaded from: classes4.dex */
public class l1 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f170887d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ko f170888e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f170889f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(Context context, ko koVar, View.OnClickListener onClickListener) {
        super(false);
        this.f170887d = context;
        this.f170888e = koVar;
        this.f170889f = onClickListener;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        y1.c(this.f170887d, this.f170888e.f403296e, null);
        View.OnClickListener onClickListener = this.f170889f;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
