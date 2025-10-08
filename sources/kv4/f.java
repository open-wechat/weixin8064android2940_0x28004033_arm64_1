package kv4;

import com.google.protobuf.y;
import lv4.m0;
import lv4.n;
import lv4.n0;
import lv4.o;
import lv4.u;
import lv4.v;

/* loaded from: classes13.dex */
public final class f extends c {

    /* renamed from: b, reason: collision with root package name */
    public n f294320b = o.f301021g.toBuilder();

    public f() {
        this.f294315a = n0.f301001z.toBuilder();
    }

    public final String c() {
        String strS;
        m0 m0Var = (m0) a();
        Object obj = m0Var.f300982e;
        if (obj instanceof String) {
            strS = (String) obj;
        } else {
            strS = ((y) obj).s();
            m0Var.f300982e = strS;
        }
        kotlin.jvm.internal.o.c(strS, "innerBuilder.path");
        return strS;
    }

    public void d(byte[] data) {
        kotlin.jvm.internal.o.h(data, "data");
        this.f294315a = ((n0) n0.A.parseFrom(data)).toBuilder();
        o oVar = ((m0) a()).f300995u;
        if (oVar == null) {
            oVar = o.f301021g;
        }
        this.f294320b = oVar.toBuilder();
    }

    public final void e(int i16) {
        m0 m0Var = (m0) a();
        v vVar = i16 != 0 ? i16 != 1 ? i16 != 2 ? v.UNRECOGNIZED : v.CenterInside : v.CenterCrop : v.Custom;
        m0Var.getClass();
        m0Var.f300997w = vVar.getNumber();
        m0Var.onChanged();
    }

    public final void f(e value) {
        kotlin.jvm.internal.o.h(value, "value");
        m0 m0Var = (m0) a();
        m0Var.f300984g = value.f294318a;
        m0Var.onChanged();
        m0 m0Var2 = (m0) a();
        m0Var2.f300985h = value.f294319b;
        m0Var2.onChanged();
    }

    public final void g(e value) {
        kotlin.jvm.internal.o.h(value, "value");
        m0 m0Var = (m0) a();
        m0Var.f300986i = value.f294318a;
        m0Var.onChanged();
        m0 m0Var2 = (m0) a();
        m0Var2.f300987m = value.f294319b;
        m0Var2.onChanged();
    }

    public String toString() {
        int i16;
        StringBuilder sb6 = new StringBuilder("Track(trackId:");
        sb6.append(((m0) a()).f300981d);
        sb6.append(" path:");
        sb6.append(c());
        sb6.append(" trackType:");
        u uVarA = u.a(((m0) a()).f300983f);
        if (uVarA == null) {
            uVarA = u.UNRECOGNIZED;
        }
        int iOrdinal = uVarA.ordinal();
        if (iOrdinal != 1) {
            i16 = 3;
            if (iOrdinal != 2) {
                i16 = iOrdinal != 3 ? 0 : 1;
            }
        } else {
            i16 = 2;
        }
        sb6.append(i16);
        sb6.append(" source:");
        sb6.append(new e(((m0) a()).f300984g, ((m0) a()).f300985h));
        sb6.append("  track:");
        sb6.append(new e(((m0) a()).f300986i, ((m0) a()).f300987m));
        sb6.append(" playRate:");
        sb6.append(((m0) a()).f300994t);
        sb6.append(" volume:");
        sb6.append(((m0) a()).f300992r);
        sb6.append(" rotate:");
        sb6.append(((m0) a()).f300993s);
        sb6.append(" resolution:");
        sb6.append(new d(((m0) a()).f300989o, ((m0) a()).f300990p));
        sb6.append(" contentCrop:");
        v vVarA = v.a(((m0) a()).f300997w);
        if (vVarA == null) {
            vVarA = v.UNRECOGNIZED;
        }
        int iOrdinal2 = vVarA.ordinal();
        sb6.append(iOrdinal2 != 0 ? iOrdinal2 != 1 ? iOrdinal2 != 2 ? 4 : 2 : 1 : 0);
        sb6.append(" displayRect:");
        o oVar = ((m0) a()).f300995u;
        if (oVar == null) {
            oVar = o.f301021g;
        }
        kotlin.jvm.internal.o.c(oVar, "innerBuilder.cropInfo");
        lv4.y yVarH = oVar.h();
        kotlin.jvm.internal.o.c(yVarH, "innerBuilder.cropInfo.displayRect");
        sb6.append(a.b(yVarH));
        sb6.append(')');
        return sb6.toString();
    }
}
