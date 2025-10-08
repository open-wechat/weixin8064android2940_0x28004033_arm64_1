package h62;

import ah0.b0;
import com.tencent.mm.sdk.platformtools.m2;
import qb2.nc;
import qb2.p9;
import qb2.y8;
import wq4.a52;
import wq4.jo1;
import wq4.z42;

/* loaded from: classes3.dex */
public final class v extends y8 {

    /* renamed from: b */
    public final /* synthetic */ w f259314b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, Class cls) {
        super(cls);
        this.f259314b = wVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        a52 result = (a52) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        w wVar = this.f259314b;
        m2.j(wVar.f259315f, "recevie oneclick msg = " + b0.g(result) + ", curSeq = " + wVar.f259316g, null);
        wVar.f259318i = result.getByteString(3);
        p9 p9Var = nc.f334695h;
        z42 z42Var = new z42();
        z42Var.set(0, wVar.f259318i);
        p9Var.h(17, z42Var);
        Long l16 = wVar.f259316g;
        if (l16 == null || l16.longValue() - result.getLong(0) > 0) {
            jo1 jo1Var = (jo1) result.getCustom(1);
            String string = result.getString(2);
            if (jo1Var == null || string == null) {
                return;
            }
            wVar.f259317h.postValue(result);
        }
    }
}
