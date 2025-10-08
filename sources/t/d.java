package t;

import androidx.appcompat.app.AppCompatActivity;
import as.s;
import bs.a0;
import bv4.n0;
import com.tencent.mm.pluginsdk.model.g3;
import com.tencent.mm.ui.report.l;
import d05.z;
import ft4.f;
import jy4.e;
import jy4.n;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import nz4.m2;
import nz4.v;
import oh5.f0;

/* loaded from: classes15.dex */
public final class d extends q implements di5.a {
    public final /* synthetic */ AppCompatActivity C;
    public final /* synthetic */ m2 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity appCompatActivity, m2 m2Var) {
        super(0);
        this.C = appCompatActivity;
        this.D = m2Var;
    }

    @Override // di5.a
    public Object invoke() {
        f fVarD3;
        AppCompatActivity activity = this.C;
        o.g(activity, "activity");
        ((v) z.f207384a.a(activity).a(v.class)).N3(0L);
        m2 m2Var = this.D;
        m2Var.getClass();
        a0 a0Var = (a0) n0.c(a0.class);
        e eVarJ3 = m2Var.J3();
        String str = eVarJ3 != null ? eVarJ3.f284748w : null;
        ((s) a0Var).getClass();
        if (g3.l(str) && (fVarD3 = m2Var.D3()) != null) {
            n nVar = new n(l.f196545o);
            nVar.f284760d = false;
            nVar.f284761e = false;
            fVarD3.v(nVar);
        }
        return f0.f319900a;
    }
}
