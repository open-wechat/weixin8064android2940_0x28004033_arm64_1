package df2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import c75.y;
import com.tencent.mm.plugin.finder.megavideo.topstory.seelaterflow.SeeLaterLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.widget.dialog.i1;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.l;
import oh5.n;
import ph5.c1;
import we2.f0;
import we2.u0;
import we2.z;
import wq4.al2;

/* loaded from: classes2.dex */
public final class b implements y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f210911d;

    public b(k kVar) {
        this.f210911d = kVar;
    }

    @Override // c75.y
    public boolean e(c2 adapter, View view, int i16, h3 h3Var) {
        String string;
        s0 holder = (s0) h3Var;
        o.g(adapter, "adapter");
        o.g(view, "view");
        o.g(holder, "holder");
        u0 u0Var = u0.f391426a;
        k kVar = this.f210911d;
        String tag = kVar.f210920d;
        AppCompatActivity context = kVar.getActivity();
        al2 al2Var = (al2) ((n) kVar.f210921e).getValue();
        i iVar = (i) ((n) kVar.f210925i).getValue();
        SeeLaterLoader loader = kVar.B3();
        Object obj = holder.f20435i;
        o.f(obj, "getAssociatedObject(...)");
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj;
        o.g(tag, "tag");
        o.g(context, "context");
        o.g(loader, "loader");
        i1 i1Var = new i1((Context) context, 1, false);
        i1Var.f198461i = new z(context);
        i1Var.f198469q = new f0(loader, baseFinderFeed, tag, al2Var, context, iVar);
        i1Var.u();
        v vVar = (v) n0.c(v.class);
        l[] lVarArr = new l[4];
        lVarArr[0] = new l("view_id", "remove_watch_later_card");
        if (al2Var == null || (string = al2Var.getString(1)) == null) {
            string = "";
        }
        lVarArr[1] = new l("finder_context_id", string);
        lVarArr[2] = new l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : "");
        lVarArr[3] = new l("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
        ((kq1.a) vVar).Qb("view_exp", null, c1.j(lVarArr), 1, true);
        return true;
    }
}
