package hn0;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f263388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f263389e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f263390f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Surface f263391g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(k kVar, int i16, int i17, Surface surface) {
        super(0);
        this.f263388d = kVar;
        this.f263389e = i16;
        this.f263390f = i17;
        this.f263391g = surface;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f263388d;
        kVar.getClass();
        Surface surface = this.f263391g;
        kVar.f263400e = surface;
        kVar.f263399d = um0.g.l(um0.i.f374260a, surface, null, 0, 0, null, 30, null);
        pm0.c cVar = kVar.f263403h;
        if (cVar != null) {
            cVar.onSurfaceCreated(null, null);
        }
        pm0.c cVar2 = kVar.f263403h;
        if (cVar2 != null) {
            cVar2.t(this.f263389e, this.f263390f);
        }
        pm0.c cVar3 = kVar.f263403h;
        if (cVar3 != null) {
            cVar3.k(true);
        }
        kVar.f263405m = true;
        m2.j("MicroMsg.CameraPreviewGLTextureRender", "previewCallback?.invoke", null);
        di5.l lVar = kVar.f263406n;
        if (lVar != null) {
            in0.d dVar = kVar.f263404i;
            lVar.invoke(dVar != null ? dVar.b() : null);
        }
        return f0.f319900a;
    }
}
