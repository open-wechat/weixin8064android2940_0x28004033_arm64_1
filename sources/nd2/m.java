package nd2;

import android.view.MenuItem;
import wq4.xa1;
import wq4.zb1;
import zd2.t4;

/* loaded from: classes3.dex */
public final class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f310197d;

    public m(p pVar) {
        this.f310197d = pVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        zb1 zb1Var = new zb1();
        zb1Var.set(0, "MMFinderLiveGift100001");
        zb1Var.set(1, "\u6d4b\u8bd5\u6587\u672c\uff08\u672a\u9001\u6ee1\uff09");
        zb1Var.set(2, 3);
        com.tencent.mm.protobuf.g gVar = new com.tencent.mm.protobuf.g(zb1Var.toByteArray());
        p pVar = this.f310197d;
        xa1 xa1VarA = p.a(pVar, gVar, 20098);
        t4 t4Var = (t4) pVar.f310211b.a(t4.class);
        t4Var.f444085f.add(new sb2.t2(xa1VarA));
        return true;
    }
}
