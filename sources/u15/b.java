package u15;

import ah0.v;

/* loaded from: classes9.dex */
public final class b extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a */
    public final /* synthetic */ d f368963a;

    public b(d dVar) {
        this.f368963a = dVar;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        v.V(new a(this.f368963a));
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
    }
}
