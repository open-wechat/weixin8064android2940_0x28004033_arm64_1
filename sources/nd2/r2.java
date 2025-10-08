package nd2;

import android.view.MenuItem;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import wq4.db1;
import wq4.qx1;
import zd2.e5;

/* loaded from: classes.dex */
public final class r2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f310222d;

    public r2(x2 x2Var) {
        this.f310222d = x2Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        db1 db1Var = new db1();
        db1Var.set(0, 1);
        db1Var.set(2, 0L);
        db1Var.set(1, 1);
        LiveMutableData liveMutableData = ((e5) this.f310222d.f310257b.a(e5.class)).f443750f;
        qx1 qx1Var = new qx1();
        qx1Var.set(0, Integer.valueOf(TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND));
        qx1Var.set(2, new com.tencent.mm.protobuf.g(db1Var.toByteArray()));
        liveMutableData.postValue(qx1Var.toByteArray());
        return true;
    }
}
