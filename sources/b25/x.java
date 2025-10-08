package b25;

import com.tencent.mm.sdk.platformtools.m2;
import hu0.g2;
import hu0.j1;

/* loaded from: classes3.dex */
public final class x implements g2 {

    /* renamed from: a, reason: collision with root package name */
    public final w f11439a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f11440b;

    /* renamed from: c, reason: collision with root package name */
    public final e30.d f11441c;

    /* renamed from: d, reason: collision with root package name */
    public final e30.d f11442d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11443e;

    /* renamed from: f, reason: collision with root package name */
    public final float f11444f;

    /* renamed from: g, reason: collision with root package name */
    public float f11445g;

    /* renamed from: h, reason: collision with root package name */
    public float f11446h;

    public x(w mediaInfo, di5.l progressCallback) {
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        kotlin.jvm.internal.o.g(progressCallback, "progressCallback");
        this.f11439a = mediaInfo;
        this.f11440b = progressCallback;
        this.f11441c = mediaInfo.g();
        this.f11442d = mediaInfo.h();
        this.f11443e = 0.5f;
        this.f11444f = 0.5f;
        on4.d dVar = new on4.d();
        String strJ = mediaInfo.f11436a.j();
        kotlin.jvm.internal.o.f(strJ, "getContent(...)");
        dVar.fromXml(strJ);
        long jW = dVar.o().w();
        on4.c cVarY = dVar.o().y();
        long jR = cVarY != null ? cVarY.r() : 1L;
        float f16 = jW;
        float f17 = jW + jR;
        this.f11443e = f16 / f17;
        this.f11444f = jR / f17;
    }

    @Override // hu0.g2
    public void b(j1 j1Var) {
        dm.f fVar;
        dm.f fVar2;
        dm.f fVar3;
        dm.f fVar4;
        String str = j1Var != null ? j1Var.f264994b : null;
        e30.d dVar = this.f11441c;
        boolean zB = kotlin.jvm.internal.o.b(str, dVar != null ? dVar.f218110e : null);
        float f16 = -1.0f;
        float f17 = 0.0f;
        w wVar = this.f11439a;
        if (zB) {
            float f18 = (j1Var == null || (fVar4 = j1Var.f264997e) == null) ? 0.0f : fVar4.field_finishedLength;
            float f19 = (j1Var == null || (fVar3 = j1Var.f264997e) == null) ? -1.0f : fVar3.field_toltalLength;
            wVar.getId();
            this.f11445g = f18 / f19;
        }
        String str2 = j1Var != null ? j1Var.f264994b : null;
        e30.d dVar2 = this.f11442d;
        if (kotlin.jvm.internal.o.b(str2, dVar2 != null ? dVar2.f218110e : null)) {
            if (j1Var != null && (fVar2 = j1Var.f264997e) != null) {
                f17 = fVar2.field_finishedLength;
            }
            if (j1Var != null && (fVar = j1Var.f264997e) != null) {
                f16 = fVar.field_toltalLength;
            }
            wVar.getId();
            this.f11446h = f17 / f16;
        }
        float f26 = this.f11445g;
        float f27 = this.f11443e;
        float f28 = this.f11446h;
        float f29 = this.f11444f;
        float f36 = (f26 * f27) + (f28 * f29);
        m2.j("MediaGallery.ChatLiveStateManager", "mediaId: " + wVar.getId() + " onFinalProgress: " + f36 + " = " + this.f11445g + " * " + f27 + " + " + this.f11446h + " * " + f29, null);
        this.f11440b.invoke(Float.valueOf(f36));
    }
}
