package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes7.dex */
public class kh implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f138488d;

    public kh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2, MMActivity mMActivity) {
        this.f138488d = mMActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f138488d.finish();
    }
}
