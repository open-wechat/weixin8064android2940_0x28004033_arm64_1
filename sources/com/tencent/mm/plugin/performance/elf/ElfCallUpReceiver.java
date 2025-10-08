package com.tencent.mm.plugin.performance.elf;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class ElfCallUpReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static int f144164a = -1;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        m2.j("MicroMsg.ElfCallUpReceiver", "[onReceive] call up! ", null);
        if (getClass().getName().equals(intent.getAction())) {
            f144164a = intent.getIntExtra("processId", 0);
        }
    }
}
