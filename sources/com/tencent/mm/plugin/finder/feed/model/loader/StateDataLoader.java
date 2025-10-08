package com.tencent.mm.plugin.finder.feed.model.loader;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.plugin.finder.feed.model.z9;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/loader/StateDataLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/r0;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tencent/mm/plugin/finder/feed/model/loader/DataLoader;", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class StateDataLoader<T extends r0> extends DataLoader<T> {
    public StateDataLoader() {
        this(null);
    }

    public StateDataLoader(al2 al2Var) {
        new z9().f102645b = al2Var;
    }
}
