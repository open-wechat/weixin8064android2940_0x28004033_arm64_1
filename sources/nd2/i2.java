package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import java.util.LinkedList;
import qb2.ia;
import qb2.nc;
import wq4.pp1;
import wq4.xa1;

/* loaded from: classes.dex */
public final class i2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final i2 f310180d = new i2();

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        vf vfVar;
        kotlin.jvm.internal.o.g(it, "it");
        LinkedList linkedList = new LinkedList();
        xa1 xa1Var = new xa1();
        xa1Var.set(1, 1000068);
        pp1 pp1Var = new pp1();
        pp1Var.set(1, "\u4f60\u4ee5\u300c\u6597\u6c14\u5927\u9646\u516b\u661f\u6597\u5e1d...\u300d\u7684\u8eab\u4efd\u8fdb\u5165\u76f4\u64ad\u95f4");
        pp1Var.set(0, 5);
        xa1Var.set(4, new com.tencent.mm.protobuf.g(pp1Var.toByteArray()));
        linkedList.add(new ia(xa1Var));
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null && (vfVar = (vf) k0Var.getPlugin(vf.class)) != null) {
            vfVar.G1(linkedList);
        }
        return true;
    }
}
