package wy;

import android.content.Context;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lq1.v;
import ph5.b1;
import ph5.n0;
import qo4.w1;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f418100d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f418101e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f418102f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f418103g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f418104h;

    public m(Context context, List list, List list2, a aVar, Object obj) {
        this.f418100d = context;
        this.f418101e = list;
        this.f418102f = list2;
        this.f418103g = aVar;
        this.f418104h = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f418100d;
        boolean z16 = false;
        i1 i1Var = new i1(context, 0, false);
        List list = this.f418101e;
        i1Var.f198461i = new d(context, list);
        Object obj = this.f418104h;
        i1Var.f198466p = new g(obj);
        a aVar = this.f418103g;
        i1Var.f198469q = new h(aVar);
        List list2 = this.f418102f;
        i1Var.f198463m = new e(context, list2, aVar);
        i1Var.f198475t = new i(aVar);
        Iterator it = ((ArrayList) n0.r0(list, list2)).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            o oVar = (o) it.next();
            if (oVar.f418106a == b.f418080f && !oVar.f418108c) {
                z16 = true;
                break;
            }
        }
        if (z16 && ((w1) bv4.n0.c(w1.class)) != null) {
            new com.tencent.mm.pluginsdk.forward.m().ga(this.f418100d, i1Var, 1, j.f418096d, new k(aVar));
        }
        i1Var.f198453d = new l(obj, aVar);
        i1Var.u();
        v vVar = (v) bv4.n0.c(v.class);
        if (vVar != null) {
            ((kq1.a) vVar).gc("ecs_share_dialog", "page_enter", b1.d(new oh5.l("source_report_data", obj)), 12, false);
        }
    }
}
