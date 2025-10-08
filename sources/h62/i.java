package h62;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class i extends zd2.e {

    /* renamed from: f */
    public t21.h f259273f;

    /* renamed from: g */
    public final ArrayList f259274g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f259274g = new ArrayList();
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        this.f259273f = null;
        this.f259274g.clear();
    }
}
