package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import java.util.LinkedList;
import qb2.nc;
import wq4.ak1;
import wq4.w75;
import wq4.xa1;
import y62.nk;

/* loaded from: classes.dex */
public final class h2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final h2 f310164d = new h2();

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        nk nkVar;
        vf vfVar;
        kotlin.jvm.internal.o.g(it, "it");
        ak1 ak1Var = new ak1();
        ak1Var.set(0, new LinkedList());
        LinkedList list = ak1Var.getList(0);
        w75 w75Var = new w75();
        w75Var.set(0, "http://wxapp.tc.qq.com/251/20350/stodownload?m=3160625468244fa280ab0f75cc3d983d&filekey=30340201010420301e020200fb0402535a04103160625468244fa280ab0f75cc3d983d02022809040d00000004627466730000000132&hy=SZ&storeid=5659501fa000782b5be6887ae000000fb00004f7e535a20efa151566414040&dotrans=0&bizid=1023");
        list.add(w75Var);
        LinkedList list2 = ak1Var.getList(0);
        w75 w75Var2 = new w75();
        w75Var2.set(0, "http://wxapp.tc.qq.com/251/20350/stodownload?m=3160625468244fa280ab0f75cc3d983d&filekey=30340201010420301e020200fb0402535a04103160625468244fa280ab0f75cc3d983d02022809040d00000004627466730000000132&hy=SZ&storeid=5659501fa000782b5be6887ae000000fb00004f7e535a20efa151566414040&dotrans=0&bizid=1023");
        list2.add(w75Var2);
        ak1Var.set(1, "testtest");
        LinkedList linkedList = new LinkedList();
        xa1 xa1Var = new xa1();
        xa1Var.set(1, 1000067);
        xa1Var.set(4, new com.tencent.mm.protobuf.g(ak1Var.toByteArray()));
        linkedList.add(new qb2.j(xa1Var));
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null && (vfVar = (vf) k0Var.getPlugin(vf.class)) != null) {
            vfVar.G1(linkedList);
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = nc.f334687d;
        if (k0Var2 != null && (nkVar = (nk) k0Var2.getController(nk.class)) != null) {
            nkVar.d4();
        }
        return true;
    }
}
