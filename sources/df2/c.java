package df2;

import android.view.View;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import lq1.v;
import mz.m;
import nz.r;
import oh5.l;
import oh5.n;
import ph5.c1;
import s65.m0;
import sf2.j5;
import wq4.al2;

/* loaded from: classes2.dex */
public final class c extends m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f210912a;

    public c(k kVar) {
        this.f210912a = kVar;
    }

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        o.g(parent, "parent");
        o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            h3 h3Var = (h3) it.next();
            if (h3Var instanceof s0) {
                j5 j5Var = (j5) ((s0) h3Var).f20435i;
                if (j5Var instanceof cf2.c) {
                    v vVar = (v) n0.c(v.class);
                    l lVar = new l("view_id", "watch_later_card");
                    ((m) ((r) n0.c(r.class))).getClass();
                    ((kq1.a) vVar).Qb("view_exp", null, c1.j(lVar, new l("finder_context_id", fx1.b.c()), new l("comment_scene", Integer.valueOf(((al2) ((n) this.f210912a.f210921e).getValue()).getInteger(5))), new l("feed_id", ah0.v.t(j5Var.getItemId())), new l("session_buffer", ((cf2.c) j5Var).getFeedObject().getFeedObject().getSessionBuffer())), 1, true);
                }
            }
        }
    }
}
