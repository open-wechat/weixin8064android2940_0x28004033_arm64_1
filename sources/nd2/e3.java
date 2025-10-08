package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import java.util.LinkedList;
import qb2.b7;
import qb2.nc;
import wq4.th1;
import wq4.xa1;
import wq4.yc1;
import zd2.t4;

/* loaded from: classes.dex */
public final class e3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f310147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ th1 f310148e;

    public e3(g3 g3Var, th1 th1Var) {
        this.f310147d = g3Var;
        this.f310148e = th1Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        vf vfVar;
        kotlin.jvm.internal.o.g(it, "it");
        LinkedList linkedList = new LinkedList();
        xa1 xa1Var = new xa1();
        th1 th1Var = this.f310148e;
        xa1Var.set(13, th1Var);
        xa1Var.set(1, 20125);
        yc1 yc1Var = new yc1();
        yc1Var.set(0, 2);
        yc1Var.set(1, "\u9884\u7ea6\u4e86\u4e0b\u4e00\u573a\u76f4\u64ad");
        yc1Var.set(2, 1);
        xa1Var.set(4, j42.b.a(yc1Var));
        linkedList.add(new b7(xa1Var));
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null && (vfVar = (vf) k0Var.getPlugin(vf.class)) != null) {
            vfVar.G1(linkedList);
        }
        xa1 xa1Var2 = new xa1();
        xa1Var2.set(13, th1Var);
        xa1Var2.set(1, 20125);
        yc1 yc1Var2 = new yc1();
        yc1Var2.set(0, 2);
        yc1Var2.set(1, "\u9884\u7ea6\u4e86\u4e0b\u4e00\u573a\u76f4\u64ad");
        yc1Var2.set(2, 1);
        xa1Var2.set(4, j42.b.a(yc1Var2));
        ((t4) this.f310147d.f310159b.a(t4.class)).f444085f.add(new b7(xa1Var2));
        return true;
    }
}
