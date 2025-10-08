package d83;

import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.m2;
import e83.g;
import kotlin.coroutines.Continuation;
import lc0.w;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONException;
import wm4.k4;

/* loaded from: classes13.dex */
public final class a implements w73.c {

    /* renamed from: a */
    public d f209016a;

    @Override // w73.c
    public Object b(Continuation continuation) {
        d dVar = this.f209016a;
        if (dVar != null) {
            synchronized (dVar) {
                sd4.d dVar2 = dVar.f209022a;
                if (dVar2 != null) {
                    dVar2.a();
                }
                dVar.f209022a = null;
                GLES20.glDeleteProgram(dVar.f209023b);
                sd4.c cVar = sd4.c.f354941a;
                sd4.c.f354942b = null;
                sd4.c.f354943c = false;
            }
        }
        this.f209016a = null;
        f0 f0Var = f0.f319900a;
        uh5.a aVar = uh5.a.f373049d;
        return f0Var;
    }

    @Override // w73.c
    /* renamed from: d */
    public Object c(b bVar, Continuation continuation) throws JSONException {
        if (this.f209016a == null) {
            sd4.c.f354941a.b(w.f297423e);
            d dVar = new d();
            this.f209016a = dVar;
            sd4.d dVar2 = dVar.f209022a;
            if (dVar2 != null && dVar2.f354950f) {
                dVar2.f354950f = false;
                k4 k4Var = dVar2.f354949e;
                if (k4Var != null) {
                    k4Var.D(false);
                }
            }
        }
        g gVar = bVar.f209017a;
        lm0.c cVar = bVar.f209018b;
        int i16 = gVar.f219764a;
        int i17 = gVar.f219765b;
        cVar.f298751m = i16;
        cVar.f298752n = i17;
        lm0.c cVar2 = bVar.f209019c;
        cVar2.f298751m = i16;
        cVar2.f298752n = i17;
        d dVar3 = this.f209016a;
        if (dVar3 != null) {
            int i18 = gVar.f219766c;
            boolean z16 = gVar.f219767d;
            int i19 = cVar.f298746e;
            sd4.c cVar3 = sd4.c.f354941a;
            if (!sd4.c.f354943c) {
                m2.j("MicroMsg.VirtualBackgroundFilter", "initRenderProc", null);
                sd4.c.f354943c = true;
                sd4.c.f354944d = new JSONArray();
            }
            if (i19 != -1) {
                if (dVar3.f209022a == null) {
                    dVar3.f209022a = new sd4.d();
                    sd4.d dVar4 = dVar3.f209022a;
                    if (dVar4 != null) {
                        dVar4.c(i19, cVar2, true);
                    }
                }
                sd4.d dVar5 = dVar3.f209022a;
                if (dVar5 != null && dVar5.f354950f) {
                    dVar5.f354950f = false;
                    k4 k4Var2 = dVar5.f354949e;
                    if (k4Var2 != null) {
                        k4Var2.D(false);
                    }
                }
                sd4.d dVar6 = dVar3.f209022a;
                if (dVar6 != null) {
                    dVar6.d(i16, i17);
                    dVar6.f354945a = i19;
                    dVar6.f354946b = cVar2;
                    dVar6.b(i18, 0, z16);
                }
                GLES20.glFinish();
            }
        }
        return new c(bVar.f209017a, bVar.f209019c.f298746e);
    }
}
