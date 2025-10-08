package rc2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import gf5.m20;
import md2.k4;
import wq4.hr1;
import wq4.lx1;

/* loaded from: classes.dex */
public final class s2 implements n2 {

    /* renamed from: a */
    public final hr1 f344296a;

    public s2(hr1 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f344296a = item;
    }

    @Override // rc2.n2
    public String a() {
        m20 m20VarS0 = k4.f304092a.S0(this.f344296a);
        if (m20VarS0 != null) {
            return m20VarS0.c();
        }
        return null;
    }

    @Override // rc2.n2
    public String b() {
        m20 m20VarS0 = k4.f304092a.S0(this.f344296a);
        if (m20VarS0 != null) {
            return m20VarS0.b();
        }
        return null;
    }

    @Override // rc2.n2
    public String c() {
        Context context = a3.f181960a;
        Object[] objArr = new Object[2];
        k4 k4Var = k4.f304092a;
        Context context2 = a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        hr1 hr1Var = this.f344296a;
        objArr[0] = k4Var.h1(context2, k4Var.S0(hr1Var));
        m20 m20VarS0 = k4Var.S0(hr1Var);
        objArr[1] = Integer.valueOf(m20VarS0 != null ? m20VarS0.f242171m : 0);
        return context.getString(R.string.m5q, objArr);
    }

    @Override // rc2.n2
    public String d() {
        return "";
    }

    @Override // rc2.n2
    public lx1 e() {
        lx1 lx1Var = new lx1();
        lx1Var.set(0, 19);
        lx1Var.set(2, new com.tencent.mm.protobuf.g(this.f344296a.toByteArray()));
        return lx1Var;
    }

    @Override // rc2.n2
    public oh5.l f() {
        return null;
    }

    @Override // rc2.n2
    public Object getData() {
        return this.f344296a;
    }

    @Override // rc2.n2
    public String getTitle() {
        m20 m20VarS0 = k4.f304092a.S0(this.f344296a);
        if (m20VarS0 != null) {
            return m20VarS0.d();
        }
        return null;
    }

    @Override // rc2.n2
    public int getType() {
        return 19;
    }
}
