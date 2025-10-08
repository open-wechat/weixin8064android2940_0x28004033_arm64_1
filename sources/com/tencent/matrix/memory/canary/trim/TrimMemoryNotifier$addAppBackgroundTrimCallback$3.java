package com.tencent.matrix.memory.canary.trim;

import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import java.util.ArrayList;
import kotlin.Metadata;
import rh.a;
import rh.i;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0007\u00a8\u0006\u0004"}, d2 = {"com/tencent/matrix/memory/canary/trim/TrimMemoryNotifier$addAppBackgroundTrimCallback$3", "Landroidx/lifecycle/x;", "Loh5/f0;", "release", "matrix-memory-canary_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes9.dex */
public final class TrimMemoryNotifier$addAppBackgroundTrimCallback$3 implements x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f34327d;

    public TrimMemoryNotifier$addAppBackgroundTrimCallback$3(a aVar) {
        this.f34327d = aVar;
    }

    @l0(m.ON_DESTROY)
    public final void release() {
        ArrayList arrayList = i.f345933a;
        ArrayList arrayList2 = i.f345934b;
        synchronized (arrayList2) {
            arrayList2.remove(this.f34327d);
        }
    }
}
