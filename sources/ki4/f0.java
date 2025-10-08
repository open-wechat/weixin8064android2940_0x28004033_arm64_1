package ki4;

import java.lang.ref.WeakReference;
import ji4.o0;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class f0 extends c0 {
    /* JADX WARN: Illegal instructions before constructor call */
    public f0(y session, boolean z16, String title, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        z17 = (i16 & 8) != 0 ? true : z17;
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(title, "title");
        super(session, z16, title, z17);
    }

    @Override // ki4.c0
    public String c() {
        if (this.f290357b) {
            hi4.g[] gVarArr = hi4.g.f262029d;
            return "1006";
        }
        hi4.g[] gVarArr2 = hi4.g.f262029d;
        return "1007";
    }

    @Override // ki4.c0
    public boolean d() {
        return this.f290357b;
    }

    @Override // ki4.c0
    public void e(boolean z16) throws JSONException {
        li4.d dVar;
        this.f290357b = z16;
        WeakReference weakReference = this.f290360e;
        if (weakReference == null || (dVar = (li4.d) weakReference.get()) == null) {
            return;
        }
        ((o0) dVar).k(z16);
    }
}
