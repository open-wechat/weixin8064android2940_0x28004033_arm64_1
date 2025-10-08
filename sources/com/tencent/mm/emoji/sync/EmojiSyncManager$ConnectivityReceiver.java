package com.tencent.mm.emoji.sync;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.w4;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/emoji/sync/EmojiSyncManager$ConnectivityReceiver", "Landroid/content/BroadcastReceiver;", "plugin-emojisdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class EmojiSyncManager$ConnectivityReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        o.g(context, "context");
        o.g(intent, "intent");
        if (!w4.s(context)) {
            throw null;
        }
        if (!(w4.i(context) == 0)) {
            throw null;
        }
        throw null;
    }
}
