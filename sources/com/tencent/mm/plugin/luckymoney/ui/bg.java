package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class bg implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f138112d;

    public bg(LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI, MMActivity mMActivity) {
        this.f138112d = mMActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f138112d.finish();
    }
}
