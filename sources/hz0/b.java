package hz0;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes4.dex */
public class b implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ iz0.s f265785a;

    public b(c cVar, iz0.s sVar) {
        this.f265785a = sVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        m2.j("CloseAAEventIListener", "close aa success: %s", (Boolean) obj);
        iz0.p pVar = this.f265785a.f275185a;
        pVar.getClass();
        j1.i();
        j1.n().f345592b.s(1530, pVar);
        co.a.makeText(a3.f181960a, R.string.b9_, 0).show();
        return null;
    }
}
