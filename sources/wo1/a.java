package wo1;

import android.opengl.GLES20;
import kotlin.coroutines.Continuation;
import lc0.w;
import oh5.f0;
import org.json.JSONException;
import po1.c;
import s.e;
import sd4.d;
import wm4.k4;

/* loaded from: classes13.dex */
public final class a implements c {

    /* renamed from: a */
    public b f394098a;

    @Override // po1.c
    public Object b(Continuation continuation) {
        b bVar = this.f394098a;
        if (bVar != null) {
            synchronized (bVar) {
                d dVar = bVar.f394099a;
                if (dVar != null) {
                    dVar.a();
                }
                bVar.f394099a = null;
                GLES20.glDeleteProgram(bVar.f394100b);
                sd4.c cVar = sd4.c.f354941a;
                sd4.c.f354942b = null;
                sd4.c.f354943c = false;
            }
        }
        this.f394098a = null;
        f0 f0Var = f0.f319900a;
        uh5.a aVar = uh5.a.f373049d;
        return f0Var;
    }

    @Override // po1.c
    public Object c(po1.a aVar, Continuation continuation) throws JSONException {
        e.a(aVar);
        if (this.f394098a == null) {
            sd4.c.f354941a.b(w.f297423e);
            b bVar = new b();
            this.f394098a = bVar;
            d dVar = bVar.f394099a;
            if (dVar != null && dVar.f354950f) {
                dVar.f354950f = false;
                k4 k4Var = dVar.f354949e;
                if (k4Var != null) {
                    k4Var.D(false);
                }
            }
        }
        throw null;
    }
}
