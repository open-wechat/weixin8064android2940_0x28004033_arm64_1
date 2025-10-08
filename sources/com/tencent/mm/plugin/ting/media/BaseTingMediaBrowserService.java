package com.tencent.mm.plugin.ting.media;

import android.os.Bundle;
import androidx.media.MediaBrowserServiceCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import v4.l;
import v4.z;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/ting/media/BaseTingMediaBrowserService;", "Landroidx/media/MediaBrowserServiceCompat;", "<init>", "()V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class BaseTingMediaBrowserService extends MediaBrowserServiceCompat {
    @Override // androidx.media.MediaBrowserServiceCompat
    public l T(String clientPackageName, int i16, Bundle bundle) {
        o.g(clientPackageName, "clientPackageName");
        return new l("MicroMsg.BaseTingMediaBrowserService", null);
    }

    @Override // androidx.media.MediaBrowserServiceCompat
    public void a0(String parentId, z result) {
        o.g(parentId, "parentId");
        o.g(result, "result");
        result.a();
    }
}
