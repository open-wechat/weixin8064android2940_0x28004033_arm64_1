package bz2;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.y0;

/* loaded from: classes4.dex */
public class j extends y0 {

    /* renamed from: d */
    public final /* synthetic */ k f18738d;

    public j(k kVar) {
        this.f18738d = kVar;
    }

    @Override // ht4.y0
    public boolean f() {
        k kVar = this.f18738d;
        i0 i0Var = kVar.f18740d;
        if (i0Var != null && !i0Var.m()) {
            return true;
        }
        Object[] objArr = new Object[1];
        i0 i0Var2 = kVar.f18740d;
        objArr[0] = i0Var2 == null ? "null" : Boolean.valueOf(i0Var2.m());
        m2.s("MicroMsg.IPCallPopularCountryStorage", "shouldProcessEvent db is close :%s", objArr);
        return false;
    }
}
