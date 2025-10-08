package com.tencent.mm.plugin.finder.video;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/finder/video/FinderThumbPlayerPostProcessor$CachedSurface", "Landroid/view/Surface;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FinderThumbPlayerPostProcessor$CachedSurface extends Surface {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderThumbPlayerPostProcessor$CachedSurface(SurfaceTexture surfaceTexture) {
        super(surfaceTexture);
        o.g(surfaceTexture, "surfaceTexture");
    }

    public final void a() {
        super.release();
        toString();
    }

    @Override // android.view.Surface
    public void release() {
        toString();
    }
}
