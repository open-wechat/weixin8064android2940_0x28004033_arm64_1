package mk5;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kk5.c2;
import kotlin.jvm.internal.o;
import ph5.p0;

/* loaded from: classes14.dex */
public final class k implements c2 {

    /* renamed from: a */
    public final l f305720a;

    /* renamed from: b */
    public final String[] f305721b;

    /* renamed from: c */
    public final String f305722c;

    public k(l kind, String... formatParams) {
        o.g(kind, "kind");
        o.g(formatParams, "formatParams");
        this.f305720a = kind;
        this.f305721b = formatParams;
        b[] bVarArr = b.f305697d;
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(kind.f305742d, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        o.f(str, "format(...)");
        String str2 = String.format("[Error type: %s]", Arrays.copyOf(new Object[]{str}, 1));
        o.f(str2, "format(...)");
        this.f305722c = str2;
    }

    @Override // kk5.c2
    public Collection a() {
        return p0.f327427d;
    }

    @Override // kk5.c2
    public List getParameters() {
        return p0.f327427d;
    }

    @Override // kk5.c2
    public qi5.o h() {
        oh5.g gVar = qi5.i.f337492f;
        return (qi5.i) ((oh5.n) qi5.i.f337492f).getValue();
    }

    @Override // kk5.c2
    public ti5.j i() {
        m.f305744a.getClass();
        return m.f305746c;
    }

    @Override // kk5.c2
    public boolean j() {
        return false;
    }

    public String toString() {
        return this.f305722c;
    }
}
