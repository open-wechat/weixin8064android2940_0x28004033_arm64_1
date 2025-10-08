package nd2;

import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import qb2.j8;
import qb2.x6;
import wq4.rc1;
import wq4.th1;
import wq4.xa1;
import zd2.t4;

/* loaded from: classes3.dex */
public final class s implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f310223d;

    public s(v vVar) {
        this.f310223d = vVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        rc1 rc1Var = new rc1();
        rc1Var.set(1, "test\u70b9\u4eae\u4e86");
        v vVar = this.f310223d;
        rc1Var.set(0, v.b(vVar));
        com.tencent.mm.protobuf.g gVar = new com.tencent.mm.protobuf.g(rc1Var.toByteArray());
        xa1 xa1VarA = v.a(vVar, gVar, 20091);
        ((ld2.e1) ((zd2.v0) vVar.f310243b.a(zd2.v0.class)).f444149g).b(new j82.c(xa1VarA));
        t4 t4Var = (t4) vVar.f310243b.a(t4.class);
        t4Var.f444085f.add(new x6(xa1VarA));
        xa1 xa1VarA2 = v.a(vVar, gVar, 20020);
        th1 th1Var = (th1) xa1VarA2.getCustom(13);
        if (th1Var != null) {
            FinderContact finderContact = new FinderContact();
            finderContact.setNickname("***");
            th1Var.set(0, finderContact);
        }
        t4 t4Var2 = (t4) vVar.f310243b.a(t4.class);
        t4Var2.f444085f.add(new j8(xa1VarA2));
        return true;
    }
}
