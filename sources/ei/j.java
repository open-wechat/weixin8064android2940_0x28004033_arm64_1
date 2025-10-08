package ei;

import com.eclipsesource.mmv8.Platform;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import vi.m;
import wk5.n0;

/* loaded from: classes10.dex */
public final class j extends q implements di5.a {

    /* renamed from: d */
    public static final j f221371d = new j();

    public j() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        pg.d dVarD = pg.d.d();
        o.f(dVarD, "Matrix.with()");
        if (m.c(dVarD.f326958b)) {
            return "Main";
        }
        pg.d dVarD2 = pg.d.d();
        o.f(dVarD2, "Matrix.with()");
        String strB = m.b(dVarD2.f326958b);
        o.f(strB, "MatrixUtil.getProcessNam\u2026atrix.with().application)");
        Object[] array = n0.b0(strB, new String[]{":"}, false, 0, 6, null).toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        return strArr.length > 1 ? strArr[1] : Platform.UNKNOWN;
    }
}
