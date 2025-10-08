package com.tencent.mm.plugin.finder.feed.model.loader;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.plugin.finder.feed.model.internal.DataStore;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import e52.e;
import e52.g;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/loader/DataLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/r0;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tencent/mm/plugin/finder/feed/model/internal/DataStore;", "<init>", "()V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class DataLoader<T extends r0> extends DataStore<T> {

    /* renamed from: d */
    public final x0 f102284d = y0.a(p1.f293216c.plus(new w0("DataLoader")));

    public final void a(g task) {
        o.g(task, "task");
        l.d(this.f102284d, null, null, new e(this, task, null), 3, null);
    }
}
