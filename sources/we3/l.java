package we3;

import com.tencent.mm.sdk.platformtools.x8;
import ht4.x0;
import ht4.y0;

/* loaded from: classes7.dex */
public class l implements x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f391474d;

    public l(n nVar) {
        this.f391474d = nVar;
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        String str = (String) obj;
        if (!x8.K0(str) && i16 == 5) {
            n nVar = this.f391474d;
            nVar.requireAccountInitialized();
            if (nVar.f391484u != null) {
                nVar.requireAccountInitialized();
                nVar.f391484u.a(new kf3.d(str));
            }
        }
    }
}
