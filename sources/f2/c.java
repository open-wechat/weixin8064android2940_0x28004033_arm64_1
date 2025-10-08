package f2;

import a2.a0;
import a2.e1;
import a2.r;
import a2.s;
import android.graphics.Shader;
import w3.d;

/* loaded from: classes12.dex */
public abstract class c {
    public static final r a(d dVar) {
        Shader shader = dVar.f388702a;
        boolean z16 = true;
        if (!(shader != null) && dVar.f388703b == 0) {
            z16 = false;
        }
        if (z16) {
            return shader != null ? new s(shader) : new e1(a0.b(dVar.f388703b), null);
        }
        return null;
    }
}
