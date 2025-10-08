package fk2;

import com.tencent.mm.plugin.finder.storage.e30;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class x implements im2.t0 {
    @Override // im2.t0
    public void a(long j16, boolean z16) {
        Object next;
        try {
            Iterator it = y.f230690b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((e30) next).field_localId == j16) {
                        break;
                    }
                }
            }
            e30 e30Var = (e30) next;
            if (e30Var != null) {
                y.f230689a.b(e30Var.y0(), false);
                k2.f230402a.I(false, e30Var);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // im2.t0
    public void onPostOk(long j16, long j17) {
        Object next;
        try {
            Iterator it = y.f230690b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((e30) next).field_localId == j16) {
                        break;
                    }
                }
            }
            e30 e30Var = (e30) next;
            if (e30Var != null) {
                y.f230689a.b(e30Var.y0(), true);
                k2 k2Var = k2.f230402a;
                e30Var.field_objectId = j17;
                k2Var.I(true, e30Var);
                k2.s(k2Var, null, null, new e2("saveSucc", null), 3, null);
            }
        } catch (Throwable unused) {
        }
    }
}
