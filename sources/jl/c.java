package jl;

import ah0.v;
import bv4.n0;
import com.tencent.mm.storage.i8;
import hs.y;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import nt0.kc;
import s53.d0;
import s53.e0;
import s53.z;

/* loaded from: classes7.dex */
public final class c implements z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f280831d;

    public c(f fVar) {
        this.f280831d = fVar;
    }

    @Override // s53.z
    public final void T0(e0 e0Var, d0 d0Var) {
        ArrayList arrayList;
        if (o.b(d0Var != null ? d0Var.f351945b : null, "delete") || d0Var == null || (arrayList = d0Var.f351946c) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i8 i8Var = (i8) it.next();
            if (i8Var.J0() == 1 && (i8Var.S0() == 5 || ((gs.e) ((y) n0.c(y.class))).Fa(i8Var, null) == 100)) {
                if (i8Var.getCreateTime() >= kc.c() - 21600000) {
                    f fVar = this.f280831d;
                    fVar.getClass();
                    v.P("AndroidSendMsgFailReport", false, new d(i8Var, null, fVar), 5000L, 2, null);
                }
            }
        }
    }
}
