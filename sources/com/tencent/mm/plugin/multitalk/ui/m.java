package com.tencent.mm.plugin.multitalk.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.multitalk.model.e3;

/* loaded from: classes3.dex */
public class m implements DialogInterface.OnClickListener {
    public m(MultiTalkMainUI multiTalkMainUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        e3.sa().f(false, false);
    }
}
