package xa3;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import da3.f1;
import da3.h1;
import nt0.w1;

/* loaded from: classes10.dex */
public final class q implements c75.c {

    /* renamed from: p, reason: collision with root package name */
    public static final h f421947p = new h(null);

    /* renamed from: q, reason: collision with root package name */
    public static final Object f421948q = new Object();

    /* renamed from: d, reason: collision with root package name */
    public h1 f421949d;

    /* renamed from: e, reason: collision with root package name */
    public int f421950e;

    /* renamed from: f, reason: collision with root package name */
    public int f421951f;

    /* renamed from: g, reason: collision with root package name */
    public int f421952g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f421953h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f421954i;

    /* renamed from: m, reason: collision with root package name */
    public n f421955m;

    /* renamed from: n, reason: collision with root package name */
    public o f421956n;

    /* renamed from: o, reason: collision with root package name */
    public q f421957o;

    public q() {
        d dVarA = d.f421878f.a();
        this.f421955m = new i(dVarA);
        p pVar = new p(dVarA.a(), dVarA.a(), dVarA.f421883d, 0, 0, 24, null);
        pVar.f421941d = dVarA.f421881b;
        pVar.f421942e = dVarA.f421882c;
        pVar.f421943f = true;
        this.f421956n = pVar;
    }

    public final String a() {
        FinderObject finderObjectF;
        o oVar = this.f421956n;
        String strQ0 = x8.q0((oVar == null || (finderObjectF = oVar.f()) == null) ? 0L : finderObjectF.getId());
        kotlin.jvm.internal.o.f(strQ0, "getUnsignedLongString(...)");
        return strQ0;
    }

    public final String b() {
        String strS;
        FinderObject finderObjectF;
        o oVar = this.f421956n;
        if (oVar == null || (finderObjectF = oVar.f()) == null || (strS = finderObjectF.getUsername()) == null) {
            strS = w1.s();
        }
        return strS == null ? "" : strS;
    }

    public final String c(int i16) {
        f1 f1VarD;
        h1 h1Var = this.f421949d;
        if (h1Var == null || (f1VarD = h1Var.d(h1Var.a(i16))) == null) {
            return null;
        }
        return f1VarD.f209457b;
    }

    public final long d() {
        q qVar = this.f421957o;
        boolean z16 = false;
        if (qVar != null && qVar.f421952g == 0) {
            z16 = true;
        }
        return z16 ? 1L : 0L;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 4;
    }
}
