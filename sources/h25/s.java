package h25;

import com.tencent.mm.sdk.platformtools.m2;
import hu0.g2;
import hu0.j1;

/* loaded from: classes3.dex */
public final class s implements g2 {

    /* renamed from: a */
    public final /* synthetic */ l43.k f258601a;

    /* renamed from: b */
    public final /* synthetic */ t f258602b;

    /* renamed from: c */
    public final /* synthetic */ d53.c f258603c;

    public s(l43.k kVar, t tVar, d53.c cVar) {
        this.f258601a = kVar;
        this.f258602b = tVar;
        this.f258603c = cVar;
    }

    @Override // hu0.g2
    public void b(j1 j1Var) {
        dm.f fVar;
        dm.f fVar2;
        float f16 = (j1Var == null || (fVar2 = j1Var.f264997e) == null) ? 0.0f : fVar2.field_finishedLength;
        float f17 = (j1Var == null || (fVar = j1Var.f264997e) == null) ? -1.0f : fVar.field_toltalLength;
        float f18 = f16 / f17;
        StringBuilder sb6 = new StringBuilder("onProgress: ");
        l43.k kVar = this.f258601a;
        sb6.append(kVar.getId());
        sb6.append(", progress: ");
        sb6.append(f18);
        sb6.append('(');
        sb6.append(f16);
        sb6.append('/');
        sb6.append(f17);
        sb6.append(')');
        m2.j("MediaGallery.RecordVideoStateManager", sb6.toString(), null);
        this.f258602b.L3(kVar, d53.d.f208203d, this.f258603c, new d53.e(null, 0, f18, 3, null));
    }
}
