package com.tencent.liteav.audio2.route;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.eclipsesource.mmv8.Platform;
import com.tencent.liteav.base.Log;

/* loaded from: classes13.dex */
public final class a extends BroadcastReceiver {

    /* renamed from: a */
    final Context f27801a;

    /* renamed from: b */
    private final InterfaceC0012a f27802b;

    /* renamed from: com.tencent.liteav.audio2.route.a$a */
    public interface InterfaceC0012a {
        void onBluetoothConnectionChanged(boolean z16);

        void onBluetoothScoConnected(boolean z16);

        void onSystemVolumeChanged();

        void onUsbConnectionChanged(String str, boolean z16);

        void onWiredHeadsetConnectionChanged(boolean z16);
    }

    public a(Context context, InterfaceC0012a interfaceC0012a) {
        this.f27801a = context;
        this.f27802b = interfaceC0012a;
    }

    private static String a(int i16) {
        switch (i16) {
            case 10:
                return "STATE_OFF";
            case 11:
                return "STATE_TURNING_ON";
            case 12:
                return "STATE_ON";
            case 13:
                return "STATE_TURNING_OFF";
            default:
                return Platform.UNKNOWN;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:123:0x001f  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onReceive(android.content.Context r12, android.content.Intent r13) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.audio2.route.a.onReceive(android.content.Context, android.content.Intent):void");
    }

    private static int a(Intent intent, String str, int i16) {
        try {
            return intent.getIntExtra(str, i16);
        } catch (Exception e16) {
            Log.e("AudioEventBroadcastReceiver", "getIntentIntExtra ".concat(String.valueOf(e16)), new Object[0]);
            return i16;
        }
    }
}
