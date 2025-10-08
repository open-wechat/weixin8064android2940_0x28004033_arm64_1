package f85;

import android.opengl.GLES20;
import android.util.Size;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes13.dex */
public class j extends a {

    /* renamed from: a */
    public final oh5.g f227387a = oh5.h.a(h.f227385d);

    /* renamed from: b */
    public final oh5.g f227388b = oh5.h.a(i.f227386d);

    public void a() {
        n85.c.f309425a.i("MicroMsg.MVR.TextureRenderLogic", "release", new Object[0]);
        GLES20.glDeleteProgram(((g85.c) ((n) this.f227387a).getValue()).f236787m);
        GLES20.glDeleteProgram(((g85.d) ((n) this.f227388b).getValue()).f236794m);
    }

    public Object b(g params) {
        o.g(params, "params");
        boolean z16 = params.f227381a;
        Size size = params.f227384d;
        f fVar = params.f227383c;
        int i16 = params.f227382b;
        if (z16) {
            g85.c cVar = (g85.c) ((n) this.f227387a).getValue();
            cVar.f236792r = i16;
            cVar.d(fVar.f227376a, fVar.f227377b);
            cVar.f236784j = fVar.f227379d;
            int width = size.getWidth();
            cVar.f236778d = size.getHeight();
            cVar.f236777c = width;
            cVar.f236783i = fVar.f227378c;
            cVar.b();
            return null;
        }
        g85.d dVar = (g85.d) ((n) this.f227388b).getValue();
        dVar.f236799r = i16;
        dVar.d(fVar.f227376a, fVar.f227377b);
        dVar.f236784j = fVar.f227379d;
        int width2 = size.getWidth();
        dVar.f236778d = size.getHeight();
        dVar.f236777c = width2;
        dVar.f236783i = fVar.f227378c;
        dVar.b();
        return null;
    }
}
