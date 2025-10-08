package nd2;

import android.view.MenuItem;
import qb2.x6;
import wq4.lc1;
import wq4.xa1;
import zd2.t4;

/* loaded from: classes3.dex */
public final class r implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f310219d;

    public r(v vVar) {
        this.f310219d = vVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        lc1 lc1Var = new lc1();
        lc1Var.set(1, "test \u6210\u4e3a\u70b9\u4eae \u7231\u5fc3 \u7684\u6700\u5927\u52a9\u529b");
        v vVar = this.f310219d;
        lc1Var.set(0, v.b(vVar));
        xa1 xa1VarA = v.a(vVar, new com.tencent.mm.protobuf.g(lc1Var.toByteArray()), 20090);
        ((ld2.e1) ((zd2.v0) vVar.f310243b.a(zd2.v0.class)).f444149g).b(new j82.c(xa1VarA));
        t4 t4Var = (t4) vVar.f310243b.a(t4.class);
        t4Var.f444085f.add(new x6(xa1VarA));
        return true;
    }
}
