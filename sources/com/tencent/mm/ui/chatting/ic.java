package com.tencent.mm.ui.chatting;

import android.content.DialogInterface;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class ic implements DialogInterface.OnCancelListener {
    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = dc.f188468a;
        if (r3Var != null) {
            r3Var.dismiss();
            dc.f188468a = null;
        }
        dc.f188469b = false;
        ((ConcurrentHashMap) dc.f188470c).clear();
    }
}
