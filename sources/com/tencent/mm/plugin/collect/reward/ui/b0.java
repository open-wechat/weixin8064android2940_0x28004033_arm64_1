package com.tencent.mm.plugin.collect.reward.ui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class b0 implements DialogInterface.OnClickListener {
    public b0(c0 c0Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.QrRewardMainUI", "RealnameVerifyUtil cancel", null);
    }
}
