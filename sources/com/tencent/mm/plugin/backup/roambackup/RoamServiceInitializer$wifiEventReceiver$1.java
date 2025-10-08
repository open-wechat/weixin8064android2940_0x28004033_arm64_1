package com.tencent.mm.plugin.backup.roambackup;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/backup/roambackup/RoamServiceInitializer$wifiEventReceiver$1", "Landroid/content/BroadcastReceiver;", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class RoamServiceInitializer$wifiEventReceiver$1 extends BroadcastReceiver {

    /* renamed from: b */
    public static final /* synthetic */ int f87136b = 0;

    /* renamed from: a */
    public String f87137a = "uninitialized";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).q(new h2(this, context, intent), "notifyAffroamNetworkChanged");
    }
}
