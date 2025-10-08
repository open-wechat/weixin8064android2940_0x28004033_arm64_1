package mk5;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kk5.c2;
import kk5.o0;
import kotlin.jvm.internal.o;
import ph5.o1;
import ph5.p0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class m {

    /* renamed from: a */
    public static final m f305744a = new m();

    /* renamed from: b */
    public static final v0 f305745b = f.f305700d;

    /* renamed from: c */
    public static final a f305746c;

    /* renamed from: d */
    public static final o0 f305747d;

    /* renamed from: e */
    public static final o0 f305748e;

    /* renamed from: f */
    public static final Set f305749f;

    static {
        b[] bVarArr = b.f305697d;
        String str = String.format("<Error class: %s>", Arrays.copyOf(new Object[]{"unknown class"}, 1));
        o.f(str, "format(...)");
        f305746c = new a(sj5.g.m(str));
        f305747d = c(l.f305729n, new String[0]);
        f305748e = c(l.A, new String[0]);
        f305749f = o1.a(new g());
    }

    public static final h a(i kind, boolean z16, String... formatParams) {
        o.g(kind, "kind");
        o.g(formatParams, "formatParams");
        return z16 ? new n(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)) : new h(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static final h b(i kind, String... formatParams) {
        o.g(kind, "kind");
        o.g(formatParams, "formatParams");
        return a(kind, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static final j c(l kind, String... formatParams) {
        o.g(kind, "kind");
        o.g(formatParams, "formatParams");
        p0 p0Var = p0.f327427d;
        String[] formatParams2 = (String[]) Arrays.copyOf(formatParams, formatParams.length);
        m mVar = f305744a;
        mVar.getClass();
        o.g(formatParams2, "formatParams");
        return mVar.e(kind, p0Var, mVar.d(kind, (String[]) Arrays.copyOf(formatParams2, formatParams2.length)), (String[]) Arrays.copyOf(formatParams2, formatParams2.length));
    }

    public static final boolean f(ti5.m mVar) {
        if (mVar != null) {
            m mVar2 = f305744a;
            mVar2.getClass();
            if (!(mVar instanceof a)) {
                ti5.m mVarE = mVar.e();
                mVar2.getClass();
                if ((mVarE instanceof a) || mVar == f305745b) {
                }
            }
            return true;
        }
        return false;
    }

    public final k d(l kind, String... formatParams) {
        o.g(kind, "kind");
        o.g(formatParams, "formatParams");
        return new k(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public final j e(l kind, List arguments, c2 typeConstructor, String... formatParams) {
        o.g(kind, "kind");
        o.g(arguments, "arguments");
        o.g(typeConstructor, "typeConstructor");
        o.g(formatParams, "formatParams");
        return new j(typeConstructor, b(i.f305709h, typeConstructor.toString()), kind, arguments, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }
}
