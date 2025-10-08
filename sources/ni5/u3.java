package ni5;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w3 f311782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f311783e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(w3 w3Var, di5.a aVar) {
        super(0);
        this.f311782d = w3Var;
        this.f311783e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        ki5.z zVar;
        w3 w3Var = this.f311782d;
        List listU0 = w3Var.f311800d.u0();
        if (listU0.isEmpty()) {
            return ph5.p0.f327427d;
        }
        oh5.g gVarB = oh5.h.b(oh5.i.f319904e, new t3(w3Var));
        ArrayList arrayList = new ArrayList(ph5.d0.q(listU0, 10));
        int i16 = 0;
        for (Object obj : listU0) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            kk5.l2 l2Var = (kk5.l2) obj;
            if (l2Var.a()) {
                zVar = ki5.z.f290502c;
            } else {
                kk5.o0 type = l2Var.getType();
                kotlin.jvm.internal.o.f(type, "getType(...)");
                w3 w3Var2 = new w3(type, this.f311783e != null ? new s3(w3Var, i16, gVarB) : null);
                int iOrdinal = l2Var.b().ordinal();
                if (iOrdinal == 0) {
                    zVar = new ki5.z(ki5.a0.f290478d, w3Var2);
                } else if (iOrdinal == 1) {
                    zVar = new ki5.z(ki5.a0.f290479e, w3Var2);
                } else {
                    if (iOrdinal != 2) {
                        throw new oh5.j();
                    }
                    zVar = new ki5.z(ki5.a0.f290480f, w3Var2);
                }
            }
            arrayList.add(zVar);
            i16 = i17;
        }
        return arrayList;
    }
}
