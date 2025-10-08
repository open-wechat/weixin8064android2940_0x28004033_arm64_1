package hu0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mars.Mars;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes11.dex */
public class f1 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f264921a;

    public f1(h1 h1Var) {
        this.f264921a = h1Var;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "networkChangeReceiver: network change", null);
        if (w4.s(context)) {
            Mars.onNetworkChange();
        }
    }
}
