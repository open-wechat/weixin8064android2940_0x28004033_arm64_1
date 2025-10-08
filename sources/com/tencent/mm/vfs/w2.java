package com.tencent.mm.vfs;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Message;
import com.tencent.stubs.logger.Log;

/* loaded from: classes10.dex */
public final class w2 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public boolean f199909a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f199910b;

    /* renamed from: c, reason: collision with root package name */
    public CancellationSignal f199911c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f199912d;

    public w2(b3 b3Var, r2 r2Var) {
        this.f199912d = b3Var;
    }

    public final void a() {
        Log.i("VFS.FileSystemManager", "Idle status changed: charging = " + this.f199909a + ", interactive = " + this.f199910b);
        boolean z16 = this.f199909a;
        if (!z16 || this.f199910b || this.f199911c != null) {
            if ((!z16 || this.f199910b) && this.f199911c != null) {
                this.f199912d.f199512t.removeMessages(2);
                this.f199911c.cancel();
                this.f199911c = null;
                Log.i("VFS.FileSystemManager", "Exit idle state, maintenance cancelled.");
                return;
            }
            return;
        }
        long j16 = this.f199912d.f199514v;
        if (j16 < 0) {
            return;
        }
        CancellationSignal cancellationSignal = new CancellationSignal();
        this.f199911c = cancellationSignal;
        Handler handler = this.f199912d.f199512t;
        handler.sendMessageDelayed(Message.obtain(handler, 2, cancellationSignal), j16);
        Log.i("VFS.FileSystemManager", "System idle, trigger maintenance timer for " + (j16 / 1000) + " seconds.");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        switch (action) {
            case "android.intent.action.SCREEN_OFF":
                this.f199910b = false;
                break;
            case "android.intent.action.ACTION_POWER_DISCONNECTED":
                this.f199909a = false;
                break;
            case "android.intent.action.SCREEN_ON":
                this.f199910b = true;
                break;
            case "android.intent.action.ACTION_POWER_CONNECTED":
                this.f199909a = true;
                break;
        }
        a();
    }
}
