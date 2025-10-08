package h62;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;
import wq4.b02;
import wq4.jx3;
import wq4.y6;
import yc2.p0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class z extends zd2.e {

    /* renamed from: f */
    public final String f259325f;

    /* renamed from: g */
    public int f259326g;

    /* renamed from: h */
    public int f259327h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f259325f = "LiveSeiDataSlice";
    }

    public final int A3() {
        return this.f259327h;
    }

    public final int B3() {
        return this.f259326g;
    }

    public final b02 C3() {
        String string;
        b02 b02Var = new b02();
        jx3 jx3Var = ((x0) business(x0.class)).f444310g;
        if (jx3Var == null || (string = jx3Var.getString(3)) == null) {
            string = "";
        }
        if (string.length() == 0) {
            ((mz.m) ((nz.q) n0.c(nz.q.class))).getClass();
            string = ex1.a.f224471n;
        }
        b02Var.set(0, string);
        b02Var.set(1, "LiveCdn_" + ((p0) n0.c(p0.class)).ma(((x0) business(x0.class)).f444317q.getLong(0)));
        y6 y6Var = new y6();
        y6Var.set(0, Integer.valueOf(this.f259326g));
        y6Var.set(1, Integer.valueOf(this.f259327h));
        b02Var.set(2, y6Var);
        b02Var.set(3, Long.valueOf(((x0) business(x0.class)).f444313m));
        b02Var.set(4, Long.valueOf(((x0) business(x0.class)).f444317q.getLong(0)));
        b02Var.set(5, 0);
        return b02Var;
    }

    public final void D3(int i16, String str) {
        try {
            long jA = kc.a();
            lf0.d dVar = new lf0.d(str);
            sh0.v vVar = sh0.v.f356151e;
            E3((int) Math.abs(jA - (i16 == 16 ? dVar.f298018a.optLong("st", 0L) : 0L)));
        } catch (Exception e16) {
            m2.e(this.f259325f, "recordDelayMs " + e16.getMessage(), null);
        }
    }

    public final void E3(int i16) {
        if (i16 != this.f259327h) {
            m2.j(this.f259325f, "anchorDelayMs from " + this.f259327h + " to " + i16, null);
        }
        this.f259327h = i16;
    }

    public final void F3(int i16) {
        if (i16 != this.f259326g) {
            m2.j(this.f259325f, "anchorStatus from " + this.f259326g + " to " + i16, null);
        }
        this.f259326g = i16;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        F3(0);
        E3(0);
    }
}
