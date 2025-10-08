package nd2;

import android.view.MenuItem;
import wq4.kc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class t implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f310233d;

    public t(v vVar) {
        this.f310233d = vVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        kc1 kc1Var = new kc1();
        kc1Var.set(0, "\u4e3b\u64ad\u7684\u793c\u7269\u5899\u5df2\u70b9\u4eae\uff0c\u53bb\u56f4\u89c2");
        com.tencent.mm.protobuf.g gVar = new com.tencent.mm.protobuf.g(kc1Var.toByteArray());
        v vVar = this.f310233d;
        xa1 xa1VarA = v.a(vVar, gVar, 20092);
        ((ld2.e1) ((zd2.v0) vVar.f310243b.a(zd2.v0.class)).f444149g).b(new j82.c(xa1VarA));
        return true;
    }
}
