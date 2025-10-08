package nx0;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import gl.n8;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class q0 extends ht4.l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f315071f = {ht4.l0.getCreateSQLs(g0.f315035r1, "OpenIMKefuContact")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f315072d;

    /* renamed from: e, reason: collision with root package name */
    public final h7 f315073e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(ht4.i0 storage) {
        super(storage, g0.f315035r1, "OpenIMKefuContact", n8.D);
        kotlin.jvm.internal.o.g(storage, "storage");
        ht4.e0 e0Var = g0.f315035r1;
        this.f315072d = storage;
        o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
        kotlin.jvm.internal.o.f(o3VarFa, "getContactStg(...)");
        this.f315073e = o3VarFa;
    }

    @Override // ht4.q0
    public void extraStepsAfterNotifying(ht4.u0 u0Var) {
        zq.g.b(o0.class, new p0(u0Var));
    }

    public final g0 x0(String username) {
        g0 g0Var;
        kotlin.jvm.internal.o.g(username, "username");
        Cursor cursorA = this.f315072d.a("SELECT *, rowid FROM OpenIMKefuContact WHERE username = " + xu4.a0.q(username), null, 2);
        boolean z16 = false;
        if (cursorA != null) {
            try {
                if (cursorA.moveToFirst()) {
                    z16 = true;
                }
            } finally {
            }
        }
        if (z16) {
            g0Var = new g0();
            g0Var.convertFrom(cursorA);
            g0Var.f315037q1 = g0Var.systemRowid;
            g0Var.f315036p1 = true;
        } else {
            g0Var = null;
        }
        ai5.b.a(cursorA, null);
        return g0Var;
    }
}
