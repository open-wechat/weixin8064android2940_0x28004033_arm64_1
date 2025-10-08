package eb0;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.widget.RemoteViews;
import bv4.w;
import com.tencent.mm.sdk.platformtools.x3;
import eo.h;
import kotlin.jvm.internal.o;

@cv4.b
/* loaded from: classes11.dex */
public final class a extends w implements fb0.e {
    public void aa(Context context, Intent intent, RemoteViews remoteViews, String description, String str, boolean z16, String channelId, boolean z17, boolean z18) {
        o.g(context, "context");
        o.g(intent, "intent");
        o.g(description, "description");
        o.g(channelId, "channelId");
        x3.i(new v55.a(h.b(28) || o.b(Build.VERSION.CODENAME, "Q"), remoteViews, intent, context, description, str, channelId, z17, z18), z16 ? 0L : 800L);
    }

    public void da(Context context, String plugin, String entry, Intent intent, RemoteViews remoteViews, String description, boolean z16, String channelId, boolean z17) {
        o.g(context, "context");
        o.g(plugin, "plugin");
        o.g(entry, "entry");
        o.g(intent, "intent");
        o.g(description, "description");
        o.g(channelId, "channelId");
        x3.i(new v55.b(h.b(28) || o.b(Build.VERSION.CODENAME, "Q"), remoteViews, intent, plugin, entry, context, description, channelId, z17), z16 ? 0L : 800L);
    }
}
