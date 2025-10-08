package rc2;

import android.content.Context;
import org.json.JSONException;
import qb2.nc;
import wq4.lx1;
import wq4.mx1;
import wq4.nt2;

/* loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f344322e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(f0 f0Var, Context context) {
        super(3);
        this.f344321d = f0Var;
        this.f344322e = context;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        tb2.e eVar;
        n82.b bVar;
        String string;
        String string2;
        String string3;
        int iIntValue = ((Number) obj).intValue();
        String uri = (String) obj2;
        nt2 nt2Var = (nt2) obj3;
        kotlin.jvm.internal.o.g(uri, "uri");
        if (iIntValue == 1) {
            f0 f0Var = this.f344321d;
            yk2.a aVar = f0Var.I;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            lx1 lx1Var = new lx1();
            lx1Var.set(0, 2);
            mx1 mx1Var = new mx1();
            String str = "";
            if (nt2Var == null || (string = nt2Var.getString(3)) == null) {
                string = "";
            }
            mx1Var.set(2, string);
            mx1Var.set(3, uri);
            if (nt2Var == null || (string2 = nt2Var.getString(0)) == null) {
                string2 = "";
            }
            mx1Var.set(0, string2);
            if (nt2Var != null && (string3 = nt2Var.getString(2)) != null) {
                str = string3;
            }
            mx1Var.set(4, str);
            lx1Var.set(2, new com.tencent.mm.protobuf.g(mx1Var.toByteArray()));
            yk2.a.p(aVar, lx1Var, null, 2, null);
            yk2.a aVar2 = f0Var.I;
            if (aVar2 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            tb2.e eVarU2 = aVar2.U2();
            if (eVarU2 != null) {
                w62.c.b(w62.c.f389175a, eVarU2, 3, 2, uri, 0, 16, null);
            }
        } else if (iIntValue == 2 && (eVar = nc.E) != null && (bVar = eVar.f363005i) != null) {
            kotlinx.coroutines.l.d(bVar, null, null, new v(this.f344322e, uri, nt2Var, this.f344321d, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
