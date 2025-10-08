package com.tencent.mm.plugin.base.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.e1;

/* loaded from: classes.dex */
public class ShortcutBroadCastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            m2.e("MicroMsg.ShortcutBroadCastReceiver", "shortcut receiver intent is null", null);
        } else {
            e1.S(context, context.getString(R.string.f45980i8));
        }
    }
}
