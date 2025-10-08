package kb2;

import androidx.lifecycle.k0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.p1;

/* loaded from: classes.dex */
public final class w implements k0 {

    /* renamed from: d */
    public final /* synthetic */ b0 f288151d;

    public w(b0 b0Var) {
        this.f288151d = b0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        xd2.z zVar = (xd2.z) obj;
        m2.j("MicIntercomPlugin", "receive micCloseEvent: " + zVar, null);
        if (zVar != null) {
            b0 b0Var = this.f288151d;
            b0Var.getClass();
            ld2.u.n(b0Var, p1.f293216c, null, new v(b0Var, false, zVar, null), 2, null);
        }
    }
}
