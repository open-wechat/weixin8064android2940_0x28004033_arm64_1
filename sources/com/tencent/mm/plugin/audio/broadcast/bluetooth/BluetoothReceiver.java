package com.tencent.mm.plugin.audio.broadcast.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import eo.h;
import java.util.Set;
import jk.g;
import jt.s0;

/* loaded from: classes13.dex */
public class BluetoothReceiver extends BroadcastReceiver {
    public final Boolean a(BluetoothAdapter bluetoothAdapter) {
        if (!h.c(31)) {
            Set<BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
            if (bondedDevices == null || bondedDevices.size() == 0) {
                m2.j("MicroMsg.BluetoothReceiver", "getBondedDevices == null", null);
                return Boolean.FALSE;
            }
        } else if (!((g) ((s0) n0.c(s0.class))).Ba()) {
            m2.j("MicroMsg.BluetoothReceiver", "bluetooth sco not support", null);
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2 A[ADDED_TO_REGION, REMOVE, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0115  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(android.content.Context r25, android.content.Intent r26) {
        /*
            Method dump skipped, instructions count: 1324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.audio.broadcast.bluetooth.BluetoothReceiver.onReceive(android.content.Context, android.content.Intent):void");
    }
}
