package ob2;

import h72.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import tb2.e;
import wq4.ws1;
import zd2.n4;
import zd2.r4;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f317653d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(0);
        this.f317653d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        n4 n4VarC3;
        n4 n4VarC32;
        ws1 ws1Var;
        c cVar = this.f317653d;
        cVar.f317657c--;
        String str = cVar.f317658d;
        boolean z16 = str == null || str.length() == 0;
        e eVar = cVar.f317656b;
        if (!z16) {
            String str2 = cVar.f317658d;
            n4 n4VarC33 = ((r4) eVar.a(r4.class)).C3();
            if (o.b(str2, (n4VarC33 == null || (ws1Var = n4VarC33.f443958d) == null) ? null : ws1Var.f413671d) && (n4VarC32 = ((r4) eVar.a(r4.class)).C3()) != null) {
                n4VarC32.f443956b = cVar.f317657c;
            }
        }
        if (cVar.f317657c >= 0) {
            n4 n4VarC34 = ((r4) eVar.a(r4.class)).C3();
            if ((n4VarC34 != null && n4VarC34.f443955a == 1) && (n4VarC3 = ((r4) eVar.a(r4.class)).C3()) != null) {
                p.a(cVar.f317655a, n4VarC3, true, false, false);
            }
        }
        int i16 = cVar.f317657c;
        if (i16 <= 0) {
            cVar.c(i16);
        }
        return f0.f319900a;
    }
}
