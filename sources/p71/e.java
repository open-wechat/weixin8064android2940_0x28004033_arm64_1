package p71;

import h9.j;
import h9.k;

/* loaded from: classes8.dex */
public final class e implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f325573a;

    public e(f fVar) {
        this.f325573a = fVar;
    }

    @Override // h9.j
    public final k createDataSource() {
        f fVar = this.f325573a;
        return new d(fVar.f325575b.createDataSource(), fVar);
    }
}
