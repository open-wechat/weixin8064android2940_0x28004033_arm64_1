package com.tencent.mm.plugin.ting.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/ting/notification/BaseTingBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public abstract class BaseTingBroadcastReceiver extends BroadcastReceiver {
    public void a(Context context, int i16, int i17) {
        o.g(context, "context");
    }

    public abstract void b();

    public abstract void c();

    public abstract void d();

    public abstract void e();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        o.g(context, "context");
        o.g(intent, "intent");
        int intExtra = intent.getIntExtra("com.tencent.mm.ting.ActionCode", 0);
        m2.j("MicroMsg.BaseTingBroadcastReceiver", "onReceive:" + intExtra, null);
        if (intExtra == 1) {
            d();
            return;
        }
        if (intExtra == 2) {
            c();
            return;
        }
        if (intExtra == 3) {
            b();
        } else if (intExtra == 4) {
            e();
        } else {
            if (intExtra != 5) {
                return;
            }
            a(context, intent.getIntExtra("com.tent.mm.ting.TingBizType", 0), intent.getIntExtra("com.tent.mm.ting.PlayAppId", -1));
        }
    }
}
