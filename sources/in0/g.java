package in0;

import android.graphics.SurfaceTexture;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class g extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pm0.c f271224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f271225e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(pm0.c cVar, h hVar) {
        super(1);
        this.f271224d = cVar;
        this.f271225e = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture it = (SurfaceTexture) obj;
        o.g(it, "it");
        pm0.c cVar = this.f271224d;
        lm0.c cVarJ = cVar.j();
        int i16 = cVarJ != null ? cVarJ.f298746e : -1;
        cVar.f328721m = i16;
        rm0.a aVar = cVar.f328715g;
        if (aVar != null) {
            aVar.r(i16);
        }
        this.f271225e.f271215a.requestRender();
        return f0.f319900a;
    }
}
