package to2;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class y1 extends androidx.lifecycle.c1 {

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f366421d = new ConcurrentHashMap();

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        this.f366421d.clear();
    }
}
