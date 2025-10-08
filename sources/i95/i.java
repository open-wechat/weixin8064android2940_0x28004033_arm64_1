package i95;

import android.opengl.GLES20;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes13.dex */
public class i extends a {

    /* renamed from: a */
    public final oh5.g f268595a = oh5.h.a(g.f268593d);

    /* renamed from: b */
    public final oh5.g f268596b = oh5.h.a(h.f268594d);

    public void a() {
        m2.j("MicroMsg.MVR.TextureRenderLogic", "release", null);
        GLES20.glDeleteProgram(((j95.c) ((n) this.f268595a).getValue()).f278748m);
        GLES20.glDeleteProgram(((j95.d) ((n) this.f268596b).getValue()).f278755m);
    }

    public Object b(f params) {
        o.g(params, "params");
        boolean z16 = params.f268589a;
        Size size = params.f268592d;
        e eVar = params.f268591c;
        int i16 = params.f268590b;
        if (z16) {
            j95.c cVar = (j95.c) ((n) this.f268595a).getValue();
            cVar.f278753r = i16;
            cVar.d(eVar.f268584a, eVar.f268585b);
            cVar.f278745j = eVar.f268587d;
            int width = size.getWidth();
            cVar.f278739d = size.getHeight();
            cVar.f278738c = width;
            cVar.f278744i = eVar.f268586c;
            cVar.b();
            return null;
        }
        j95.d dVar = (j95.d) ((n) this.f268596b).getValue();
        dVar.f278760r = i16;
        dVar.d(eVar.f268584a, eVar.f268585b);
        dVar.f278745j = eVar.f268587d;
        int width2 = size.getWidth();
        dVar.f278739d = size.getHeight();
        dVar.f278738c = width2;
        dVar.f278744i = eVar.f268586c;
        dVar.b();
        return null;
    }
}
