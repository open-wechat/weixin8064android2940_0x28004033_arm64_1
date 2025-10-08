package androidx.appcompat.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes12.dex */
public class a0 extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ b0 f4929a;

    public a0(b0 b0Var) {
        this.f4929a = b0Var;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        b0 b0Var = this.f4929a;
        boolean zA = b0Var.f4930a.a();
        if (zA != b0Var.f4931b) {
            b0Var.f4931b = zA;
            b0Var.f4934e.a();
        }
    }
}
