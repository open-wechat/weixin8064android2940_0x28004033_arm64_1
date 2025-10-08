package hz0;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes4.dex */
public class a implements e65.e {

    /* renamed from: a */
    public final /* synthetic */ iz0.s f265782a;

    public a(c cVar, iz0.s sVar) {
        this.f265782a = sVar;
    }

    @Override // e65.e
    public void a(Object obj) {
        if (obj instanceof String) {
            co.a.makeText(a3.f181960a, obj.toString(), 0).show();
        } else {
            m2.e("CloseAAEventIListener", "close aa failed: %s", obj);
            co.a.makeText(a3.f181960a, R.string.b9b, 1).show();
        }
        iz0.p pVar = this.f265782a.f275185a;
        pVar.getClass();
        j1.i();
        j1.n().f345592b.s(1530, pVar);
    }
}
